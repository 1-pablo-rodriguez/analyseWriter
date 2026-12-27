package analyseWriter.list;

import cXML.node;

public class listeDesNodesPourEvaluerPage {
	
	/**
	 * Retourne TRUE si c'est une page.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean isPage(node nod) {
		if(nod.getNomElt().equals("page")) return true;
		return false;
	}
}
