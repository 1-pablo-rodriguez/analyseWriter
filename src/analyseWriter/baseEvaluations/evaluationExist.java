package analyseWriter.baseEvaluations;

import analyseWriter.MEPTL.commandes;

/**
 * Classe permettant de savoir si une évaluation est déjà présente dans la base.
 * @author pabr6
 *
 */
public class evaluationExist {
	public static Boolean isEvaluationExist(String date) {
		if(commandes.evaluationsBase.retourneFirstNodeByNameAndAttributValueExactStrict("evaluation", "date", date)!=null) {
			return true;
		}
		return false;
	}	
}
