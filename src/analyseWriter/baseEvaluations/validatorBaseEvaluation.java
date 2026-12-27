package analyseWriter.baseEvaluations;

import analyseWriter.MEPTL.commandes;

public class validatorBaseEvaluation {

	public static Boolean isVide() {
		if(commandes.evaluationsBase==null) return true;
		if(commandes.evaluationsBase.isVide()) return true;
		if(commandes.evaluationsBase.getNodes().size()==0) return true;
		if(!commandes.evaluationsBase.getNodes().get(0).getNomElt().equals("evaluation")) return true;
		return false;
	}
	
}
