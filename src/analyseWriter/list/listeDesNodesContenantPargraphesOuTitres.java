package analyseWriter.list;

import cXML.node;
/**
 * Liste des nodes contenant un node paragraphe ou titre.<br> 
 * 
 * @author pabr6
 *
 */
public class listeDesNodesContenantPargraphesOuTitres {

	/**
	 * Liste des nodes contenant un node paragraphe ou titre.<br> 
	 * @param nod
	 * @return
	 */
	public static boolean isNodesContenantPargraphesOuTitres(node nod) {
		
		String nameNode = nod.getNomElt();
		
		switch (nameNode) {	
		case "page":{
			return true;
		}
		case "style:footer":{
			return true;
		}
		case "style:header":{
			return true;
		}
		case "table:table-cell":{
			return true;
		}
		case "draw:text-box":{
			return true;
		}
		case "text:index-body":{
			return true;
		}
		default:
			return false;
		}
	}
	
}
