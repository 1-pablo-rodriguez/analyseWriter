package analyseWriter.list;

import cXML.node;

public class listeEvalNameNode {

	/**
	 * Les nodes ci-dessous peuvent avoir l'attribut evalNameNode.</br>
	 * @param nod
	 * @return
	 */
	public static boolean isNodeEvalNameNode(node nod) {
		if(nod.getNomElt().contains("meta:")) return true;
		if(nod.getNomElt().contains("dc:")) return true;
		if(nod.getNomElt().contains("text:")) return true;
		if(nod.getNomElt().contains("draw:")) return true;
		if(nod.getNomElt().contains("style:tab-stop")) return true;
		return false;
	}
	
}
