package analyseWriter.list;

import cXML.node;

public class listeDesNodesAvecOU {

	/**
	 * Retourne TRUE si les nodes peuvent contenir le node OU.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean isOU(node nod) {
		if(nod.getNomElt().equals("text:p")) return true;
		if(nod.getNomElt().equals("text:h")) return true;
		if(nod.getNomElt().equals("text:list")) return true;
		if(nod.getNomElt().equals("draw:frame")) return true;
		return false;
	}
	
}
