package analyseWriter.list;

import cXML.node;

public class listeDesNodesContientEnfant {

public static boolean isContientEnfant(node nod) {
		
		String nameNode = nod.getNomElt();
		
		switch (nameNode) {	
		case "page": return true;
		case "text:p": return true;
		case "text:h": return true;
		case "text:list": return true;
		case "text:list-item": return true;
		case "text:note":return true;
		case "text:index-body":return true;

		default:
			return false;
		}
		
	}
	
	
}
