package analyseWriter.baseEvaluations;

import java.util.Locale;

import cXML.node;

/** Champs modifiables depuis le gestionnaire d’évaluations. */
public record InformationsEvaluation(String nom, String titre, String fichierXml, String sujet) {
    public static InformationsEvaluation lire(node evaluation) {
        node analyse = evaluation.retourneFirstEnfantsByName("fichier");
        String fichier = attribut(analyse, "analysis_filename");
        if (fichier.isBlank()) fichier = attribut(analyse, "filenameAnalyse");
        if (fichier.isBlank()) fichier = attribut(evaluation, "analysis_filename");
        return new InformationsEvaluation(attribut(evaluation, "name"), attribut(analyse, "titre"),
                fichier, attribut(analyse, "metaSujet"));
    }

    private static String attribut(node source, String nomAttribut) {
        String valeur = source.getAttributs().get(nomAttribut);
        return valeur == null ? "" : valeur;
    }

    public InformationsEvaluation valider() {
        var valeurs = new InformationsEvaluation(nom.strip(), titre.strip(), fichierXml.strip(), sujet.strip());
        if (valeurs.nom.isEmpty()) {
            throw new IllegalArgumentException("Saisissez le nom de l’évaluation.");
        }
        if (!valeurs.fichierXml.toLowerCase(Locale.ROOT).endsWith(".xml")
                || valeurs.fichierXml.substring(0, valeurs.fichierXml.length() - 4).isBlank()
                || valeurs.fichierXml.matches("(?s).*[<>:\"/\\\\|?*\\p{Cntrl}].*")) {
            throw new IllegalArgumentException("Saisissez un nom de fichier se terminant par .xml, sans chemin.");
        }
        for (String valeur : new String[] { valeurs.nom, valeurs.titre, valeurs.sujet }) {
            // Le sérialiseur cXML historique ne protège pas ces caractères dans les attributs.
            if (valeur.matches("(?s).*[<>\"\\p{Cntrl}].*")) {
                throw new IllegalArgumentException("Utilisez des guillemets français (« ») et évitez les signes < et >.");
            }
        }
        return valeurs;
    }

    public void appliquer(node evaluation, String date) {
        var attributs = evaluation.getAttributs();
        attributs.put("name", nom);
        attributs.put("analysis_filename", fichierXml);
        attributs.put("dateModification", date);
        appliquerAnalyse(evaluation.retourneFirstEnfantsByName("fichier"), date);
    }

    public void appliquerAnalyse(node analyse, String date) {
        var attributs = analyse.getAttributs();
        attributs.put("titre", titre);
        attributs.put("analysis_filename", fichierXml);
        attributs.put("filenameAnalyse", fichierXml);
        attributs.put("metaSujet", sujet);
        attributs.put("dateModification", date);
    }
}

