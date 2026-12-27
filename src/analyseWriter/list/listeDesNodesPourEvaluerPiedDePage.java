package analyseWriter.list;

import cXML.node;

public class listeDesNodesPourEvaluerPiedDePage {

	public static Boolean isPiedDePage(node nod) {
		String nameNode = nod.getNomElt();
		switch (nameNode) {
		case "style:footer-style": return true;
		default:
			return false;
		}

	}
	
}
