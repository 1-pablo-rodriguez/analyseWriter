package analyseWriter.list;

import cXML.node;

public class listeDesNodesAnalyseSpan {

	/**
	 * Retourne TRUE si on peut utiliser la procédure analyseStyle.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean isAnalyseSpan(node nod) {
		if(nod.getNomElt().equals("text:span")) return true;
		return false;
	}
}
