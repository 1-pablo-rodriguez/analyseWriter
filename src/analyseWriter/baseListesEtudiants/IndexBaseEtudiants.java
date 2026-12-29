package analyseWriter.baseListesEtudiants;

import java.io.IOException;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.xml.sax.SAXException;

import cXML.Run;
import cXML.node;

/** Catalogue des listes d'étudiants et accès à leurs fichiers individuels. */
public final class IndexBaseEtudiants {
	public static final String NOM_FICHIER = "indexBaseEtudiants.xml";
	public static final String DOSSIER_LISTES = "BaseEtdudiant";
	public static final String BASE_HISTORIQUE = "base_listes_etudiants.xml";
	public static final String ID_CHARGEMENT = "idIndexListeEtudiants";
	private static final String RACINE = "indexBaseEtudiants";
	private static final String ENTREE = "liste";
	private static final Pattern ENTITES = Pattern.compile("&(amp|lt|gt|quot|apos|#(?:9|10|13));");
	private static final DateTimeFormatter SUFFIXE_SUPPRESSION =
			DateTimeFormatter.ofPattern("'DEL'uuuuMMddHHmmss", Locale.ROOT);

	private IndexBaseEtudiants() {}

	public static Path fichierParDefaut() {
		return Path.of("").toAbsolutePath().resolve(NOM_FICHIER);
	}

	/** Initialise la base ou migre automatiquement l'ancienne base, une seule fois. */
	public static synchronized void initialiser(Path fichier) throws IOException {
		if (Files.exists(fichier)) return;
		Path dossierBase = fichier.toAbsolutePath().normalize().getParent();
		Path historique = dossierBase.resolve(BASE_HISTORIQUE);
		node index = noeud(RACINE);
		index.getAttributs().put("version", "1");
		List<node> anciennesListes = List.of();
		if (Files.exists(historique)) {
			node ancienneBase = lireXml(historique);
			if (!"ListesEtudiants".equals(ancienneBase.getNomElt())
					&& !"fichier".equals(ancienneBase.getNomElt())) {
				throw new IOException("La base historique des étudiants est invalide.");
			}
			anciennesListes = ancienneBase.getNodes();
			Set<String> noms = new HashSet<>();
			for (node liste : anciennesListes) {
				verifierListe(liste);
				if (!noms.add(nomListe(liste))) throw new IOException("Deux listes de même nom dans la base historique.");
			}
		}

		Path dossierListes = dossierListes(fichier);
		List<Path> fichiersCrees = new ArrayList<>();
		try {
			for (node liste : anciennesListes) {
				String id = UUID.randomUUID().toString();
				Path destination = dossierListes.resolve("liste-" + id + ".xml");
				Files.createFile(destination);
				fichiersCrees.add(destination);
				Files.writeString(destination, contenuListe(liste));
				index.addNode(resume(liste, id, destination.getFileName().toString()));
			}
			ecrireIndex(fichier, index);
		} catch (IOException | RuntimeException e) {
			for (Path cree : fichiersCrees) nettoyerFichier(cree);
			throw e;
		}
	}

	/** Charge uniquement le catalogue, sans ouvrir les fichiers des étudiants. */
	public static synchronized node lire(Path fichier) throws IOException {
		initialiser(fichier);
		node index = lireXml(fichier);
		if (!RACINE.equals(index.getNomElt()) || !"1".equals(index.getAttributs().get("version"))) {
			throw new IOException("L’index des étudiants est invalide ou sa version est inconnue.");
		}
		Set<String> ids = new HashSet<>();
		Set<String> noms = new HashSet<>();
		Set<Path> chemins = new HashSet<>();
		for (node entree : index.getNodes()) {
			String id = valeurAttribut(entree, "id", "");
			String nom = nomListe(entree);
			if (!ENTREE.equals(entree.getNomElt()) || id.isBlank() || nom.isBlank()
					|| !ids.add(id) || !noms.add(nom) || !chemins.add(cheminListe(fichier, entree))
					|| !valeurAttribut(entree, "nombreEtudiants", "").matches("\\d+")) {
				throw new IOException("L’index contient une liste invalide ou en double.");
			}
		}
		return index;
	}

	public static node chercherParNom(node index, String nom) {
		if (index == null || nom == null) return null;
		for (node entree : index.getNodes()) {
			if (nom.equals(nomListe(entree))) return entree;
		}
		String nomDecode = decoderAttribut(nom);
		for (node entree : index.getNodes()) {
			if (nomDecode.equals(nomListe(entree))) return entree;
		}
		return null;
	}

	public static synchronized node charger(Path fichier, node selection) throws IOException {
		if (selection == null) throw new IOException("Aucune liste sélectionnée.");
		node entree = chercherParId(lire(fichier), selection.getAttributs().get("id"));
		if (entree == null) throw new IOException("La liste sélectionnée n’est plus dans l’index.");
		node liste = lireXml(fichierListe(fichier, entree));
		verifierListe(liste);
		liste.getAttributs().put(ID_CHARGEMENT, entree.getAttributs().get("id"));
		return liste;
	}

	public static synchronized node chargerParNom(Path fichier, String nom) throws IOException {
		node entree = chercherParNom(lire(fichier), nom);
		return entree == null ? null : charger(fichier, entree);
	}

	public static synchronized void enregistrer(Path fichier, node liste) throws IOException {
		verifierListe(liste);
		node index = lire(fichier);
		String id = liste.getAttributs().get(ID_CHARGEMENT);
		node ancienne = id == null ? chercherParNom(index, liste.getAttributs().get("nameListStudent"))
				: chercherParId(index, id);
		if (id != null && ancienne == null) throw new IOException("La liste chargée n’est plus dans l’index.");
		node autre = chercherParNom(index, liste.getAttributs().get("nameListStudent"));
		if (autre != null && autre != ancienne) throw new IOException("Une autre liste porte déjà ce nom.");

		if (ancienne == null) {
			id = UUID.randomUUID().toString();
			Path destination = dossierListes(fichier).resolve("liste-" + id + ".xml");
			Files.createFile(destination);
			try {
				Files.writeString(destination, contenuListe(liste));
				index.getNodes().add(0, resume(liste, id, destination.getFileName().toString()));
				ecrireIndex(fichier, index);
			} catch (IOException | RuntimeException e) {
				nettoyerFichier(destination);
				throw e;
			}
		} else {
			id = ancienne.getAttributs().get("id");
			Path destination = fichierListe(fichier, ancienne);
			int position = index.getNodes().indexOf(ancienne);
			index.getNodes().set(position, resume(liste, id, destination.getFileName().toString()));
			mettreAJourListe(fichier, index, destination, contenuListe(liste));
		}
		liste.getAttributs().put(ID_CHARGEMENT, id);
	}

	/** Archive la liste de la même façon que les évaluations supprimées. */
	public static synchronized Path supprimer(Path fichier, node selection) throws IOException {
		node index = lire(fichier);
		node entree = chercherParId(index, selection.getAttributs().get("id"));
		if (entree == null) throw new IOException("La liste sélectionnée n’est plus dans l’index.");
		Path source = fichierListe(fichier, entree);
		String nom = source.getFileName().toString();
		String suffixe = SUFFIXE_SUPPRESSION.format(LocalDateTime.now());
		Path archive = source.resolveSibling(nom.substring(0, nom.length() - 4) + suffixe + ".xml");
		Files.move(source, archive);
		index.getNodes().remove(entree);
		try {
			ecrireIndex(fichier, index);
		} catch (IOException | RuntimeException e) {
			try {
				Files.move(archive, source);
			} catch (IOException restauration) {
				e.addSuppressed(restauration);
				throw new IOException("La liste est conservée dans " + archive, e);
			}
			throw e;
		}
		return archive;
	}

	private static void mettreAJourListe(Path fichierIndex, node index, Path destination,
			String contenu) throws IOException {
		Path sauvegarde = Files.createTempFile(destination.getParent(), "liste-sauvegarde-", ".tmp");
		boolean conserver = false;
		try {
			Files.copy(destination, sauvegarde, StandardCopyOption.REPLACE_EXISTING);
			ecrireAtomiquement(destination, contenu);
			try {
				ecrireIndex(fichierIndex, index);
			} catch (IOException | RuntimeException e) {
				try {
					remplacer(sauvegarde, destination);
				} catch (IOException restauration) {
					conserver = true;
					e.addSuppressed(restauration);
					throw new IOException("La version précédente est conservée dans " + sauvegarde, e);
				}
				throw e;
			}
		} finally {
			if (!conserver) nettoyerFichier(sauvegarde);
		}
	}

	private static node resume(node liste, String id, String nomFichier) {
		node entree = noeud(ENTREE);
		entree.getAttributs().put("id", id);
		entree.getAttributs().put("nameListStudent", liste.getAttributs().get("nameListStudent"));
		entree.getAttributs().put("Year", valeurAttribut(liste, "Year", valeurAttribut(liste, "year", "")));
		entree.getAttributs().put("nombreEtudiants", Integer.toString(liste.getNodes().size()));
		entree.getAttributs().put("dateModification", LocalDateTime.now().toString());
		entree.getAttributs().put("fichier", DOSSIER_LISTES + "/" + nomFichier);
		return entree;
	}

	private static String nomListe(node liste) {
		return decoderAttribut(valeurAttribut(liste, "nameListStudent", ""));
	}

	private static node chercherParId(node index, String id) {
		if (id == null) return null;
		for (node entree : index.getNodes()) {
			if (id.equals(entree.getAttributs().get("id"))) return entree;
		}
		return null;
	}

	private static void verifierListe(node liste) throws IOException {
		if (liste == null || !"fileCSV".equals(liste.getNomElt()) || nomListe(liste).isBlank()) {
			throw new IOException("La liste d’étudiants doit avoir un nom et un nœud fileCSV.");
		}
		for (node etudiant : liste.getNodes()) {
			if (!"student".equals(etudiant.getNomElt())) throw new IOException("La liste contient un élément invalide.");
		}
	}

	private static String contenuListe(node liste) {
		// L'identifiant de catalogue est une information de chargement, pas un champ CSV.
		node copie = noeud("fileCSV");
		var cles = liste.getAttributs().keys();
		while (cles.hasMoreElements()) {
			String cle = cles.nextElement();
			if (!ID_CHARGEMENT.equals(cle)) copie.getAttributs().put(cle, liste.getAttributs().get(cle));
		}
		copie.getNodes().addAll(liste.getNodes());
		copie.getContenu().addAll(liste.getContenu());
		return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
				+ serialiser(copie) + "\n";
	}

	private static Path dossierListes(Path fichier) throws IOException {
		Path racine = fichier.toAbsolutePath().getParent().toRealPath();
		Path dossier = Files.createDirectories(racine.resolve(DOSSIER_LISTES)).toRealPath();
		if (!dossier.equals(racine.resolve(DOSSIER_LISTES))) {
			throw new IOException("Le dossier des listes est hors de la base.");
		}
		return dossier;
	}

	private static Path cheminListe(Path fichier, node entree) throws IOException {
		try {
			Path relatif = Path.of(decoderAttribut(valeurAttribut(entree, "fichier", "")));
			if (relatif.isAbsolute() || relatif.getNameCount() != 2
					|| !DOSSIER_LISTES.equals(relatif.getName(0).toString())
					|| !relatif.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".xml")) {
				throw new IOException("Chemin de liste invalide dans l’index.");
			}
			return fichier.toAbsolutePath().getParent().resolve(relatif).normalize();
		} catch (InvalidPathException e) {
			throw new IOException("Chemin de liste invalide dans l’index.", e);
		}
	}

	private static Path fichierListe(Path fichier, node entree) throws IOException {
		Path dossier = dossierListes(fichier);
		Path chemin = cheminListe(fichier, entree);
		Path cible = chemin.toRealPath();
		if (!cible.equals(dossier.resolve(chemin.getFileName())) || !Files.isRegularFile(cible)) {
			throw new IOException("Fichier de liste invalide.");
		}
		return cible;
	}

	private static node lireXml(Path fichier) throws IOException {
		try {
			DocumentBuilderFactory fabrique = DocumentBuilderFactory.newInstance();
			fabrique.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
			fabrique.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
			fabrique.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
			fabrique.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
			return convertir(fabrique.newDocumentBuilder().parse(fichier.toFile()).getDocumentElement());
		} catch (ParserConfigurationException | SAXException e) {
			throw new IOException("XML invalide : " + fichier.getFileName(), e);
		}
	}

	private static node convertir(Element element) {
		node resultat = noeud(element.getTagName());
		NamedNodeMap attributs = element.getAttributes();
		for (int i = 0; i < attributs.getLength(); i++) {
			org.w3c.dom.Node attribut = attributs.item(i);
			resultat.getAttributs().put(attribut.getNodeName(), echapperAttribut(attribut.getNodeValue()));
		}
		for (org.w3c.dom.Node enfant = element.getFirstChild(); enfant != null; enfant = enfant.getNextSibling()) {
			if (enfant instanceof Element sousElement) resultat.addNode(convertir(sousElement));
			else if (enfant.getNodeValue() != null && !enfant.getNodeValue().isBlank()
					&& (enfant.getNodeType() == org.w3c.dom.Node.TEXT_NODE
					|| enfant.getNodeType() == org.w3c.dom.Node.CDATA_SECTION_NODE)) {
				resultat.addContenu(echapperAttribut(enfant.getNodeValue()));
			}
		}
		return resultat;
	}

	public static node noeud(String nom) {
		node resultat = new node();
		resultat.setNomElt(nom);
		resultat.setClose(true);
		return resultat;
	}

	public static String valeurAttribut(node element, String cle, String defaut) {
		String valeur = element == null ? null : element.getAttributs().get(cle);
		return valeur == null ? defaut : valeur;
	}

	// cXML attend des attributs déjà échappés pour sérialiser les évaluations.
	public static String echapperAttribut(String valeur) {
		return valeur.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
				.replace("\"", "&quot;").replace("\r", "&#13;").replace("\n", "&#10;").replace("\t", "&#9;");
	}

	public static String decoderAttribut(String valeur) {
		if (valeur == null) return null;
		return ENTITES.matcher(valeur).replaceAll(entite -> Matcher.quoteReplacement(switch (entite.group(1)) {
			case "amp" -> "&";
			case "lt" -> "<";
			case "gt" -> ">";
			case "quot" -> "\"";
			case "apos" -> "'";
			case "#9" -> "\t";
			case "#10" -> "\n";
			default -> "\r";
		}));
	}

	private static String serialiser(node element) {
		return Run.ecritureNode(element, 0).toString().replace("\r\r", "\n").strip();
	}

	private static void ecrireAtomiquement(Path destination, CharSequence contenu) throws IOException {
		Path temporaire = Files.createTempFile(destination.toAbsolutePath().getParent(), "etudiants-", ".tmp");
		try {
			Files.writeString(temporaire, contenu);
			remplacer(temporaire, destination);
		} finally {
			nettoyerFichier(temporaire);
		}
	}

	private static void ecrireIndex(Path fichier, node index) throws IOException {
		StringBuilder texte = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
		texte.append("<indexBaseEtudiants version=\"1\">\n");
		for (node entree : index.getNodes()) texte.append("    ").append(serialiser(entree)).append('\n');
		texte.append("</indexBaseEtudiants>\n");
		ecrireAtomiquement(fichier, texte);
	}

	private static void remplacer(Path source, Path destination) throws IOException {
		try {
			Files.move(source, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
		} catch (AtomicMoveNotSupportedException e) {
			Files.move(source, destination, StandardCopyOption.REPLACE_EXISTING);
		}
	}

	private static void nettoyerFichier(Path fichier) {
		try {
			Files.deleteIfExists(fichier);
		} catch (IOException e) {
			System.err.println("Fichier conservé : " + fichier.getFileName());
		}
	}
}
