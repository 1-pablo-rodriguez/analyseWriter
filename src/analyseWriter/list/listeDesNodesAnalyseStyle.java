package analyseWriter.list;

import cXML.node;

public class listeDesNodesAnalyseStyle {

	/**
	 * Retourne TRUE si on peut utiliser la procédure analyseStyle.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean isAnalyseStyle(node nod) {
		if(nod.getAttributs().get("text:style-name")!=null) return true;
		return false;
	}
}
