package analyseWriter.baseEvaluations;

import java.io.IOException;

public class CreerBaseParDefautEvaluation {
    public Boolean isExist() throws IOException {
        var index = IndexBaseEvaluation.fichierParDefaut();
        IndexBaseEvaluation.initialiser(index);
        return new recupeNodeBaseEvaluations().isHasEvaluation();
    }
}
