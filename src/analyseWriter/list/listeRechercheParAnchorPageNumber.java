package analyseWriter.list;

import cXML.node;

public class listeRechercheParAnchorPageNumber {

	/**
	 * Retourne TRUE si l'objet peut être encré à une page.
	 * @param nod
	 * @return
	 */
	public static boolean isRechercheParAnchorPageNumber(node nod) {
		if(nod.getNomElt().equals("draw:frame")) return true;
		return false;
	}
	
}
