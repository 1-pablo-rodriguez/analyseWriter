package analyseWriter.baseEvaluations;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamWriter;

import analyseWriter.MEPTL.commandes;
import cXML.Run;
import cXML.node;

/** Catalogue des évaluations et accès à leur contenu individuel. */
public final class IndexBaseEvaluation {
    public static final String NOM = "indexBaseEvaluation.xml";
    private static final String ANCIEN_NOM = "base_evaluations_analyseWriter.xml";
    private static final String DOSSIER = "base";
    private static final String RACINE = "indexBaseEvaluation";
    private static final String ID = "id";
    private static final String CHEMIN = "fichier";
    static final String ID_CHARGE = "idIndexEvaluation";
    private static final String INDEX_CHARGE = "sourceIndexEvaluation";
    private static final List<String> ATTRIBUTS = List.of("name", "date", "dateModification", "niveau");
    private static final List<String> ATTRIBUTS_ANALYSE = List.of("titre", "metaSujet", "analysis_filename");
    private static final Pattern ANCIENNE_BASE = Pattern.compile("(?s)<evaluations(?=\\s|>)[^>]*>(.*)</evaluations>\\s*$");
    private static final Pattern EVALUATION = Pattern.compile("(?s)<evaluation(?=\\s|>)[^>]*>.*?</evaluation>");
    private static final DateTimeFormatter SUFFIXE_SUPPRESSION = DateTimeFormatter.ofPattern("'DEL'yyyyMMddHHmmss");

    private IndexBaseEvaluation() {
    }

    public static Path fichierParDefaut() {
        return Path.of(NOM).toAbsolutePath().normalize();
    }

    public static Path fichierActif() {
        if (commandes.PathBaseEvaluationDefaut) {
            return fichierParDefaut();
        }
        return Path.of(commandes.PathBaseEvaluations, commandes.NameBaseEvaluations).toAbsolutePath().normalize();
    }

    public static boolean estIndex(Path fichier) {
        return NOM.equalsIgnoreCase(fichier.getFileName().toString());
    }

    public static synchronized void initialiser(Path index) throws IOException {
        if (Files.exists(index)) {
            lireIndex(index);
            return;
        }

        Path dossier = dossierBase(index);
        Path ancienneBase = index.resolveSibling(ANCIEN_NOM);
        List<String> contenus = Files.exists(ancienneBase) ? lireAncienneBase(ancienneBase) : List.of();
        node catalogue = noeud("evaluations");
        List<Path> fichiersCrees = new ArrayList<>();
        try {
            for (String contenu : contenus) {
                String id = UUID.randomUUID().toString();
                String chemin = cheminRelatif(id);
                node ligne = entree(lireEvaluation(contenu), id, chemin);
                Path destination = dossier.resolve(Path.of(chemin).getFileName());
                ecrireAtomiquement(destination, contenu);
                fichiersCrees.add(destination);
                catalogue.addNode(ligne);
            }
            ecrireIndex(index, catalogue);
        } catch (IOException e) {
            for (Path fichier : fichiersCrees) {
                try {
                    Files.deleteIfExists(fichier);
                } catch (IOException erreurNettoyage) {
                    e.addSuppressed(erreurNettoyage);
                }
            }
            throw e;
        }
    }

    public static synchronized node catalogue(Path fichier) throws IOException {
        if (estIndex(fichier)) {
            return lireIndex(fichier);
        }
        return catalogueAncien(Files.readString(fichier));
    }

    private static node catalogueAncien(String texte) throws IOException {
        if (!ANCIENNE_BASE.matcher(texte).find()) {
            throw new IOException("Le fichier n’est pas une base d’évaluations d’AnalyseWriter.");
        }
        String contenu = texte.replace("\t", "").replace("\r", "").replace("\n", "");
        node catalogue = new node().allFirstNodesEvaluationFichierOnly(contenu);
        if (catalogue == null || !"evaluations".equals(catalogue.getNomElt())) {
            throw new IOException("Base d’évaluations illisible.");
        }
        return catalogue;
    }

    public static synchronized void echanger(Path fichier, int ligne, int destination, int nombreAffiche,
            node selection, node voisine) throws IOException {
        if (ligne < 0 || ligne >= nombreAffiche || destination < 0 || destination >= nombreAffiche
                || Math.abs(ligne - destination) != 1) {
            throw new IOException("Les deux lignes à échanger doivent être voisines.");
        }
        String original = Files.readString(fichier);
        boolean indexe = estIndex(fichier);
        node catalogue = indexe ? lireIndex(original) : catalogueAncien(original);
        var entrees = catalogue.getNodes();
        if (entrees.size() != nombreAffiche || !memeEntree(entrees.get(ligne), selection)
                || !memeEntree(entrees.get(destination), voisine)) {
            throw new IOException("La base a changé depuis son affichage. Rechargez-la avant de déplacer une évaluation.");
        }
        if (indexe) {
            Collections.swap(entrees, ligne, destination);
            ecrireIndex(fichier, catalogue);
        } else {
            echangerBlocs(fichier, original, ligne, destination, nombreAffiche);
        }
    }

    private static boolean memeEntree(node premiere, node seconde) {
        String id = identifiant(premiere);
        if (id != null) {
            return id.equals(identifiant(seconde));
        }
        return Objects.equals(premiere.getAttributs().get("name"), seconde.getAttributs().get("name"))
                && Objects.equals(premiere.getAttributs().get("date"), seconde.getAttributs().get("date"));
    }

    private static void echangerBlocs(Path fichier, String original, int ligne, int destination, int nombre)
            throws IOException {
        Matcher racine = ANCIENNE_BASE.matcher(original);
        if (!racine.find()) {
            throw new IOException("Le fichier n’est pas une base d’évaluations d’AnalyseWriter.");
        }
        var blocs = EVALUATION.matcher(original).region(racine.start(1), racine.end(1)).results().toList();
        if (blocs.size() != nombre) {
            throw new IOException("Impossible d’identifier les évaluations à déplacer.");
        }
        var haute = blocs.get(Math.min(ligne, destination));
        var basse = blocs.get(Math.max(ligne, destination));
        String modifie = new StringBuilder(original.length())
                .append(original, 0, haute.start()).append(basse.group())
                .append(original, haute.end(), basse.start()).append(haute.group())
                .append(original, basse.end(), original.length()).toString();
        ecrireAtomiquement(fichier, modifie);
    }

    public static boolean correspondEvaluationChargee(node entree, node chargee) {
        String id = chargee.getAttributs().get(ID_CHARGE);
        return id == null ? identifiant(entree) == null && memeEntree(entree, chargee) : id.equals(identifiant(entree));
    }

    static synchronized node charger(Path index, String id) throws IOException {
        node ligne = ligneParId(lireIndex(index), id);
        if (ligne == null) {
            throw new IOException("L’évaluation ne figure plus dans l’index.");
        }
        node evaluation = lireEvaluation(Files.readString(fichierEvaluation(index, ligne)));
        memoriserOrigine(index, id, evaluation);
        return evaluation;
    }

    static synchronized node chargerAncienneBase(Path fichier, int numero) throws IOException {
        return lireEvaluation(lireAncienneBase(fichier).get(numero));
    }

    public static synchronized int dupliquer(Path index, node selection, String nom) throws IOException {
        if (!estIndex(index)) {
            throw new IOException("Sélectionnez une base indexée pour enregistrer la copie dans son propre fichier XML.");
        }
        if (nom == null || nom.isBlank()) {
            throw new IOException("Saisissez un nom pour la copie.");
        }
        node copie = charger(index, identifiant(selection));
        copie.getAttributs().remove(ID_CHARGE);
        copie.getAttributs().remove(INDEX_CHARGE);
        copie.getAttributs().put("name", nom.strip());
        enregistrer(index, copie);
        return 0;
    }

    static synchronized Path enregistrer(Path index, node evaluation) throws IOException {
        node catalogue = lireIndex(index);
        String id = evaluation.getAttributs().get(ID_CHARGE);
        node ancienneLigne = null;
        if (id != null) {
            if (!index.toRealPath().toString().equals(evaluation.getAttributs().get(INDEX_CHARGE))) {
                throw new IOException("Cette évaluation a été chargée depuis une autre base.");
            }
            ancienneLigne = ligneParId(catalogue, id);
            if (ancienneLigne == null) {
                throw new IOException("Cette évaluation a été retirée de l’index.");
            }
        } else {
            id = UUID.randomUUID().toString();
        }

        String chemin = ancienneLigne == null ? cheminRelatif(id) : ancienneLigne.getAttributs().get(CHEMIN);
        node ligne = entree(evaluation, id, chemin);
        Path destination = ancienneLigne == null
                ? dossierBase(index).resolve(Path.of(chemin).getFileName())
                : fichierEvaluation(index, ancienneLigne);
        String ancienContenu = ancienneLigne == null ? null : Files.readString(destination);
        String contenu = serialiser(evaluation);
        if (ancienneLigne == null) {
            catalogue.getNodes().add(0, ligne);
        } else {
            catalogue.getNodes().set(catalogue.getNodes().indexOf(ancienneLigne), ligne);
        }

        ecrireAtomiquement(destination, contenu);
        try {
            ecrireIndex(index, catalogue);
        } catch (IOException e) {
            try {
                if (ancienContenu == null) {
                    Files.deleteIfExists(destination);
                } else {
                    ecrireAtomiquement(destination, ancienContenu);
                }
            } catch (IOException erreurAnnulation) {
                e.addSuppressed(erreurAnnulation);
            }
            throw e;
        }
        memoriserOrigine(index, id, evaluation);
        return destination;
    }

    static synchronized Path retirer(Path index, node evaluation) throws IOException {
        String id = evaluation.getAttributs().get(ID_CHARGE);
        if (!index.toRealPath().toString().equals(evaluation.getAttributs().get(INDEX_CHARGE))) {
            throw new IOException("Cette évaluation a été chargée depuis une autre base.");
        }
        node catalogue = lireIndex(index);
        node ligne = ligneParId(catalogue, id);
        if (ligne == null) {
            throw new IOException("L’évaluation ne figure plus dans l’index.");
        }
        Path fichier = fichierEvaluation(index, ligne);
        String nom = fichier.getFileName().toString();
        Path archive = fichier.resolveSibling(nom.substring(0, nom.length() - 4)
                + LocalDateTime.now().format(SUFFIXE_SUPPRESSION) + ".xml");
        Files.move(fichier, archive);
        catalogue.getNodes().remove(ligne);
        try {
            ecrireIndex(index, catalogue);
        } catch (IOException e) {
            try {
                Files.move(archive, fichier);
            } catch (IOException erreurAnnulation) {
                e.addSuppressed(erreurAnnulation);
            }
            throw e;
        }
        return archive;
    }

    public static synchronized StringBuilder contenuPourArchive(Path fichier) throws IOException {
        if (!estIndex(fichier)) {
            return new StringBuilder(texteAncienneBase(fichier));
        }
        StringBuilder contenu = new StringBuilder("<evaluations version=\"").append(commandes.version).append("\">");
        for (node ligne : lireIndex(fichier).getNodes()) {
            contenu.append(Files.readString(fichierEvaluation(fichier, ligne)));
        }
        return contenu.append("</evaluations>");
    }

    public static synchronized int importer(Path source, Path destination) throws IOException {
        if (Files.isSameFile(source, destination)) {
            return 0;
        }

        // Les sauvegardes historiques utilisent la date de création pour repérer les doublons.
        // On vérifie aussi le nom pour les évaluations créées durant la même seconde.
        record Cle(String date, String nom) {}
        Set<Cle> presentes = new HashSet<>();
        for (node ligne : lireIndex(destination).getNodes()) {
            presentes.add(new Cle(ligne.getAttributs().get("date"), ligne.getAttributs().get("name")));
        }

        List<String> contenus = new ArrayList<>();
        if (estIndex(source)) {
            for (node ligne : lireIndex(source).getNodes()) {
                contenus.add(Files.readString(fichierEvaluation(source, ligne)));
            }
        } else {
            contenus = lireAncienneBase(source);
        }
        List<node> evaluations = new ArrayList<>();
        for (String contenu : contenus) {
            node evaluation = lireEvaluation(contenu);
            Cle cle = new Cle(evaluation.getAttributs().get("date"), evaluation.getAttributs().get("name"));
            if (presentes.add(cle)) {
                evaluations.add(evaluation);
            }
        }
        for (int i = evaluations.size() - 1; i >= 0; i--) {
            enregistrer(destination, evaluations.get(i));
        }
        return evaluations.size();
    }

    private static node lireIndex(Path index) throws IOException {
        return lireIndex(Files.readString(index));
    }

    private static node lireIndex(String contenu) throws IOException {
        XMLInputFactory fabrique = XMLInputFactory.newFactory();
        fabrique.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        fabrique.setProperty(XMLInputFactory.IS_SUPPORTING_EXTERNAL_ENTITIES, false);
        node catalogue = noeud("evaluations");
        Set<String> ids = new HashSet<>();
        Set<String> chemins = new HashSet<>();

        try {
            XMLStreamReader xml = fabrique.createXMLStreamReader(new StringReader(contenu));
            try {
                if (xml.nextTag() != XMLStreamConstants.START_ELEMENT || !RACINE.equals(xml.getLocalName())
                        || !"1".equals(xml.getAttributeValue(null, "version"))) {
                    throw new XMLStreamException("Format d’index inconnu.");
                }
                while (xml.nextTag() == XMLStreamConstants.START_ELEMENT) {
                    String id = xml.getAttributeValue(null, ID);
                    String chemin = xml.getAttributeValue(null, CHEMIN);
                    if (!"evaluation".equals(xml.getLocalName()) || id == null || id.isBlank()
                            || chemin == null || !ids.add(id) || !chemins.add(chemin)) {
                        throw new XMLStreamException("Entrée d’index manquante ou en double.");
                    }
                    verifierChemin(chemin);
                    node ligne = noeud("evaluation");
                    ligne.getAttributs().put(ID, id);
                    ligne.getAttributs().put(CHEMIN, chemin);
                    lireAttributs(xml, ligne, ATTRIBUTS);
                    if (xml.nextTag() != XMLStreamConstants.START_ELEMENT || !"fichier".equals(xml.getLocalName())) {
                        throw new XMLStreamException("Informations du fichier d’analyse absentes.");
                    }
                    node analyse = noeud("fichier");
                    lireAttributs(xml, analyse, ATTRIBUTS_ANALYSE);
                    ligne.addNode(analyse);
                    xml.nextTag();
                    xml.require(XMLStreamConstants.END_ELEMENT, null, "fichier");
                    xml.nextTag();
                    xml.require(XMLStreamConstants.END_ELEMENT, null, "evaluation");
                    catalogue.addNode(ligne);
                }
                xml.require(XMLStreamConstants.END_ELEMENT, null, RACINE);
                while (xml.hasNext()) {
                    xml.next();
                }
            } finally {
                xml.close();
            }
        } catch (XMLStreamException e) {
            throw new IOException("Index des évaluations illisible.", e);
        }
        return catalogue;
    }

    private static void lireAttributs(XMLStreamReader xml, node ligne, List<String> attributs) {
        for (String attribut : attributs) {
            String valeur = xml.getAttributeValue(null, attribut);
            if (valeur != null) {
                ligne.getAttributs().put(attribut, valeur);
            }
        }
    }

    private static void ecrireIndex(Path index, node catalogue) throws IOException {
        StringWriter texte = new StringWriter();
        try {
            XMLStreamWriter xml = XMLOutputFactory.newFactory().createXMLStreamWriter(texte);
            xml.writeStartDocument("UTF-8", "1.0");
            xml.writeCharacters("\n");
            xml.writeStartElement(RACINE);
            xml.writeAttribute("version", "1");
            for (node ligne : catalogue.getNodes()) {
                xml.writeCharacters("\n  ");
                xml.writeStartElement("evaluation");
                xml.writeAttribute(ID, ligne.getAttributs().get(ID));
                xml.writeAttribute(CHEMIN, ligne.getAttributs().get(CHEMIN));
                ecrireAttributs(xml, ligne, ATTRIBUTS);
                xml.writeCharacters("\n    ");
                xml.writeEmptyElement("fichier");
                ecrireAttributs(xml, ligne.retourneFirstEnfantsByName("fichier"), ATTRIBUTS_ANALYSE);
                xml.writeCharacters("\n  ");
                xml.writeEndElement();
            }
            xml.writeCharacters("\n");
            xml.writeEndElement();
            xml.writeCharacters("\n");
            xml.writeEndDocument();
            xml.close();
        } catch (XMLStreamException e) {
            throw new IOException("Écriture de l’index des évaluations impossible.", e);
        }
        ecrireAtomiquement(index, texte.toString());
    }

    private static void ecrireAttributs(XMLStreamWriter xml, node ligne, List<String> attributs)
            throws XMLStreamException {
        for (String attribut : attributs) {
            String valeur = ligne.getAttributs().get(attribut);
            if (valeur != null) {
                xml.writeAttribute(attribut, valeur);
            }
        }
    }

    private static node entree(node evaluation, String id, String chemin) throws IOException {
        if (!"evaluation".equals(evaluation.getNomElt()) || !evaluation.retourneEnfantsByNameExist("fichier")) {
            throw new IOException("L’évaluation ne contient pas de fichier d’analyse.");
        }
        node ligne = noeud("evaluation");
        ligne.getAttributs().put(ID, id);
        ligne.getAttributs().put(CHEMIN, chemin);
        copierAttributs(evaluation, ligne, ATTRIBUTS);
        node analyse = noeud("fichier");
        copierAttributs(evaluation.retourneFirstEnfantsByName("fichier"), analyse, ATTRIBUTS_ANALYSE);
        ligne.addNode(analyse);
        return ligne;
    }

    private static void copierAttributs(node source, node destination, List<String> attributs) {
        for (String attribut : attributs) {
            String valeur = source.getAttributs().get(attribut);
            if (valeur != null) {
                destination.getAttributs().put(attribut, valeur);
            }
        }
    }

    private static node noeud(String nom) {
        node resultat = new node();
        resultat.setNomElt(nom);
        resultat.setClose(true);
        return resultat;
    }

    private static node ligneParId(node catalogue, String id) {
        for (node ligne : catalogue.getNodes()) {
            if (ligne.getAttributs().get(ID).equals(id)) {
                return ligne;
            }
        }
        return null;
    }

    private static void memoriserOrigine(Path index, String id, node evaluation) throws IOException {
        evaluation.getAttributs().put(ID_CHARGE, id);
        evaluation.getAttributs().put(INDEX_CHARGE, index.toRealPath().toString());
    }

    static String identifiant(node ligne) {
        return ligne.getAttributs().get(ID);
    }

    private static String cheminRelatif(String id) {
        return DOSSIER + "/eval-" + id + ".xml";
    }

    private static Path dossierBase(Path index) throws IOException {
        Path parent = index.toAbsolutePath().getParent().toRealPath();
        Path dossier = parent.resolve(DOSSIER);
        Files.createDirectories(dossier);
        if (!dossier.toRealPath().equals(dossier)) {
            throw new IOException("Le dossier base doit se trouver à côté de l’index.");
        }
        return dossier;
    }

    private static Path verifierChemin(String chemin) throws IOException {
        if (!chemin.matches("base/[\\p{L}\\p{N}._-]+\\.xml")) {
            throw new IOException("Chemin de fichier d’évaluation invalide dans l’index.");
        }
        return Path.of(chemin);
    }

    private static Path fichierEvaluation(Path index, node ligne) throws IOException {
        Path dossier = index.toAbsolutePath().getParent().toRealPath().resolve(DOSSIER);
        Path fichier = dossier.resolve(verifierChemin(ligne.getAttributs().get(CHEMIN)).getFileName());
        if (!fichier.toRealPath().equals(fichier) || !Files.isRegularFile(fichier)) {
            throw new IOException("Fichier d’évaluation invalide.");
        }
        return fichier;
    }

    private static void ecrireAtomiquement(Path destination, String texte) throws IOException {
        Path temporaire = Files.createTempFile(destination.toAbsolutePath().getParent(), ".evaluation-", ".tmp");
        try {
            Files.writeString(temporaire, texte);
            try {
                Files.move(temporaire, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporaire, destination, StandardCopyOption.REPLACE_EXISTING);
            }
        } finally {
            Files.deleteIfExists(temporaire);
        }
    }

    private static String texteAncienneBase(Path fichier) throws IOException {
        String texte = Files.readString(fichier);
        if (!ANCIENNE_BASE.matcher(texte).find()) {
            throw new IOException("Le fichier n’est pas une base d’évaluations d’AnalyseWriter.");
        }
        return texte.replace("\t", "").replace("\r", "").replace("\n", "");
    }

    private static List<String> lireAncienneBase(Path fichier) throws IOException {
        String texte = Files.readString(fichier);
        Matcher base = ANCIENNE_BASE.matcher(texte);
        if (!base.find()) {
            throw new IOException("Le fichier n’est pas une base d’évaluations d’AnalyseWriter.");
        }
        List<String> resultats = new ArrayList<>();
        String corps = base.group(1);
        Matcher evaluations = EVALUATION.matcher(corps);
        int fin = 0;
        while (evaluations.find()) {
            if (!corps.substring(fin, evaluations.start()).isBlank()) {
                throw new IOException("L’ancienne base contient une entrée d’évaluation incomplète.");
            }
            resultats.add(evaluations.group());
            fin = evaluations.end();
        }
        if (!corps.substring(fin).isBlank()) {
            throw new IOException("L’ancienne base contient une entrée d’évaluation incomplète.");
        }
        return resultats;
    }

    private static node lireEvaluation(String contenu) throws IOException {
        try {
            String texte = contenu.replace("\t", "").replace("\r", "").replace("\n", "");
            node evaluation = new node().chargeNodeEvaluationIndex(0, texte);
            if (!"evaluation".equals(evaluation.getNomElt()) || !evaluation.retourneEnfantsByNameExist("fichier")) {
                throw new IOException("L’évaluation ne contient pas de fichier d’analyse.");
            }
            return evaluation;
        } catch (RuntimeException e) {
            throw new IOException("Le fichier d’évaluation est illisible.", e);
        }
    }

    private static String serialiser(node evaluation) {
        String id = evaluation.getAttributs().remove(ID_CHARGE);
        String source = evaluation.getAttributs().remove(INDEX_CHARGE);
        try {
            return Run.ecritureNode(evaluation, 0).toString().replace("\t", "").replace("\r", "")
                    .replace("\n", "").replaceAll(">/{1,}<", "><");
        } finally {
            if (id != null) {
                evaluation.getAttributs().put(ID_CHARGE, id);
            }
            if (source != null) {
                evaluation.getAttributs().put(INDEX_CHARGE, source);
            }
        }
    }
}
