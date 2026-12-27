package analyseWriter.list;

import cXML.node;

public class listeDesNodesTabStop {

	/**
	 * Retourne TRUE si on peut utiliser la procédure analyseStyle.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean AlignementDefaut(node nod) {
		if(nod.getNomElt().equals("style:tab-stop")) {
			if(nod.getAttributs().get("style:type")==null) return true;
		}
		return false;
	}
	
	public static Boolean RemplissageDefaut(node nod) {
		if(nod.getNomElt().equals("style:tab-stop")) {
			if(nod.getAttributs().get("style:leader-text")==null) return true;
		}
		return false;
	}
	
}
