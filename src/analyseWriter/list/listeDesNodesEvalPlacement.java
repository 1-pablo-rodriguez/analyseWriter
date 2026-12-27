package analyseWriter.list;

import cXML.node;

public class listeDesNodesEvalPlacement {

	public static boolean isPlacement(node nod) {
		
		
		String chemin = nod.chemin();
		if(chemin.contains("text:p")||chemin.contains("structurepage")) {
			String nameNode = nod.getNomElt();
			
			switch (nameNode) {
			case "text:p": return true;
			case "text:h": return true;
			case "text:list": return true;
			case "text:title": return true;
			case "text:chapter": return true;
			case "text:span": return true;
			case "text:list-item": return true;
			case "text:subject": return true;
			case "text:initial-creator": return true;
			case "text:creator": return true;
			case "text:editing-cycles": return true;
			case "text:tab":return true;
			case "text:page-number":return true;
			case "draw:frame": return true;
			case "text:date": return true;
			case "text:time": return true;
			case "text:editing-duration": return true;
			case "text:conditional-text": return true;
			case "text:database-display": return true;
			case "text:s": return true;
			case "text:sender-company": return true;
			case "text:sender-street": return true;
			case "text:sender-postal-code": return true;
			case "text:sender-city": return true;
			case "text:sender-phone-work": return true;
			case "text:sender-email": return true;
			case "text:hidden-text": return true;
			case "text:hidden-paragraph": return true;
			case "text:index-title": return true;
			
			default:
				return false;
			}
		}

		return false;

	}
	
}
