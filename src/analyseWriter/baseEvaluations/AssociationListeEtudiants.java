package analyseWriter.baseEvaluations;

import java.util.ArrayList;
import java.util.List;

import analyseWriter.MEPTL.commandes;
import analyseWriter.baseListesEtudiants.IndexBaseEtudiants;
import analyseWriter.baseListesEtudiants.chargeListeEtudiants;
import cXML.node;

/** Lien entre une évaluation et une liste conservée dans la base des étudiants. */
public final class AssociationListeEtudiants {
    private static final String ELEMENT = "fileCSV";
    private static final String NOM = "nameListStudent";
    private static final String ACTIVE = "fourniCSV";

    private AssociationListeEtudiants() {}

    /**
     * Rétablit la liste en mémoire. Renvoie le nom attendu si la liste a disparu de la base.
     */
    static String charger(node evaluation) {
        commandes.nodeCSV = null;
        commandes.fourniCSV = false;
        node reference = reference(evaluation);
        if (reference == null) return null;

        String nom = nomListe(reference);
        chargeListeEtudiants.chargeDansLeNodeCSVListeEtudiants(nom);
        return commandes.fourniCSV ? null : nom;
    }

    static void enregistrer(node evaluation, node liste) {
        node precedente = reference(evaluation);
        node selection = nomListe(liste) != null ? liste : precedente;
        node lien = selection == null ? null : copierAttributs(selection);
        retirerReferences(evaluation);
        if (lien != null) evaluation.addNode(lien);
        evaluation.getAttributs().put(ACTIVE, String.valueOf(lien != null));
    }

    public static void deselectionner() {
        commandes.nodeCSV = null;
        commandes.fourniCSV = false;
        node evaluation = commandes.evaluationChargeEnMemoire;
        if (evaluation != null) {
            retirerReferences(evaluation);
            evaluation.getAttributs().put(ACTIVE, "false");
        }
    }

    private static node copierAttributs(node liste) {
        node reference = new node();
        reference.setNomElt(ELEMENT);
        reference.setClose(true);
        var cles = liste.getAttributs().keys();
        while (cles.hasMoreElements()) {
            String cle = cles.nextElement();
            if (!IndexBaseEtudiants.ID_CHARGEMENT.equals(cle)) {
                reference.getAttributs().put(cle, liste.getAttributs().get(cle));
            }
        }
        return reference;
    }

    private static String nomListe(node liste) {
        String nom = liste == null ? null : liste.getAttributs().get(NOM);
        return nom == null || nom.isBlank() || "?".equals(nom) ? null : nom;
    }

    private static node reference(node evaluation) {
        for (node parent : emplacements(evaluation)) {
            for (node enfant : parent.getNodes()) {
                if (estReference(enfant)) return enfant;
            }
        }
        return null;
    }

    private static void retirerReferences(node evaluation) {
        for (node parent : emplacements(evaluation)) {
            parent.getNodes().removeIf(AssociationListeEtudiants::estReference);
        }
    }

    private static boolean estReference(node candidat) {
        return candidat != null && ELEMENT.equals(candidat.getNomElt()) && nomListe(candidat) != null;
    }

    private static List<node> emplacements(node evaluation) {
        // Les anciens fichiers pouvaient ranger le lien sous setting ou avec le fichier d’analyse.
        List<node> parents = new ArrayList<>();
        parents.add(evaluation);
        for (node enfant : evaluation.getNodes()) {
            if (enfant == null) continue;
            if ("setting".equals(enfant.getNomElt()) || "fichier".equals(enfant.getNomElt())) {
                parents.add(enfant);
            }
            if ("fichier".equals(enfant.getNomElt())) {
                for (node parametres : enfant.getNodes()) {
                    if (parametres != null && "setting".equals(parametres.getNomElt())) parents.add(parametres);
                }
            }
        }
        return parents;
    }
}

