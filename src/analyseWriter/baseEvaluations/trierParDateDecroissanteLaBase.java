package analyseWriter.baseEvaluations;

import java.util.Comparator;
import java.util.Date;
import java.util.Objects;

import analyseWriter.MEPTL.commandes;
import analyseWriter.calcul.formatDateWriter;
import cXML.node;

public class trierParDateDecroissanteLaBase {
    public trierParDateDecroissanteLaBase() {
        if (commandes.evaluationsBase == null) {
            return;
        }
        var lignes = commandes.evaluationsBase.getNodes();
        lignes.sort(Comparator.comparing(trierParDateDecroissanteLaBase::date,
                Comparator.nullsLast(Comparator.reverseOrder())));
        node chargee = commandes.evaluationChargeEnMemoire;
        if (chargee == null) {
            return;
        }
        String id = chargee.getAttributs().get(IndexBaseEvaluation.ID_CHARGE);
        for (int i = 0; i < lignes.size(); i++) {
            node ligne = lignes.get(i);
            boolean correspond = id == null
                    ? Objects.equals(date(ligne), date(chargee))
                        && Objects.equals(ligne.getAttributs().get("name"), commandes.NameEvaluationCharger)
                    : id.equals(IndexBaseEvaluation.identifiant(ligne));
            if (correspond) {
                commandes.IndexEvaluationCharger = i;
                return;
            }
        }
    }

    private static Date date(node evaluation) {
        String valeur = evaluation.getAttributs().get("date");
        return valeur == null ? null : formatDateWriter.DateLibreOffice(valeur);
    }
}
