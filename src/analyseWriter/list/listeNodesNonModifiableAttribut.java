package analyseWriter.list;


public class listeNodesNonModifiableAttribut {
	
 public static boolean isModifiableAttribut(String nameNode){
	 switch (nameNode) {
		case "setting": return false;
		case "style:default-style": return false;
		case "structurepage": return false;
		case "office:meta":return false;
		case "style:page":return false;
		case "style:paragraph":return false;
		case "sequences":return false;
		case "numerotationchapitre":return false;
		case "frames":return false;
		case "sections":return false;
		case "tableaux":return false;
		case "biblio":return false;
		case "tablematieres":return false;
		case "tableillustrations":return false;
		case "page":return false;
		default: return true;
	}
	}
 }
 
 

