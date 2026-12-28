package analyseWriter.baseEvaluations;

import java.io.IOException;
import java.nio.file.Path;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import cXML.node;

/** Charge les informations affichées dans la liste des évaluations. */
public class recupeNodeBaseEvaluations {
    private boolean hasEvaluation;
    private boolean chargee;

    public recupeNodeBaseEvaluations() {
        Path fichier = IndexBaseEvaluation.fichierActif();
        try {
            if (commandes.PathBaseEvaluationDefaut && !java.nio.file.Files.exists(fichier)) {
                IndexBaseEvaluation.initialiser(fichier);
            }
            charger(fichier);
        } catch (IOException e) {
            avertir(fichier, e);
        }
    }

    public recupeNodeBaseEvaluations(String dossier, String nom) {
        Path fichier = Path.of(dossier, nom).toAbsolutePath().normalize();
        try {
            charger(fichier);
            commandes.PathBaseEvaluations = fichier.getParent().toString();
            commandes.NameBaseEvaluations = fichier.getFileName().toString();
            commandes.PathBaseEvaluationDefaut = fichier.equals(IndexBaseEvaluation.fichierParDefaut());
        } catch (IOException e) {
            avertir(fichier, e);
        }
    }

    private void charger(Path fichier) throws IOException {
        node catalogue = IndexBaseEvaluation.catalogue(fichier);
        commandes.evaluationsBase = catalogue;
        hasEvaluation = !catalogue.getNodes().isEmpty();
        chargee = true;
    }

    private void avertir(Path fichier, IOException e) {
        JOptionPane.showMessageDialog(null, "La base des évaluations ne peut pas être ouverte.\n"
                + fichier + "\n" + e.getMessage(), "Base des évaluations", JOptionPane.ERROR_MESSAGE);
    }

    public boolean isHasEvaluation() {
        return hasEvaluation;
    }

    public boolean isChargee() {
        return chargee;
    }
}
