package analyseWriter.list;

import cXML.node;

public class listeDesNodesPourEvaluationEntetePage {

	
	public static Boolean isEntete(node nod) {
		
		if(nod.getNomElt().equals("style:header-style")) return true;
		return false;
	}
	
}
