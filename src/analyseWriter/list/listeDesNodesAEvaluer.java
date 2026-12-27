package analyseWriter.list;

import cXML.node;

public class listeDesNodesAEvaluer {

	/**
	 * Retourn TRUE si on peut évaluer ces nodes.</br>
	 * @param nod
	 * @return
	 */
	public static Boolean isAEvaluer(node nod) {
		
String nameNode = nod.getNomElt();
		
		switch (nameNode) {
		case "meta:initial-creator": return true;
		case "dc:creator": return true;
		case "text:sequence-decl": return true;
		case "text:user-defined": return true;
		case "style:style": return true;
		case "draw:frame": return true;


		default:
			return false;
		}
		

	}
	
}
