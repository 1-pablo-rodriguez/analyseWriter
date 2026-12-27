package analyseWriter.list;

import cXML.node;
/**
 * Liste des nodes contenant un saut de page ou de colonne.<br>
 * 
 * @author pabr6
 *
 */
public class listeDesNodesContenantSaut {

	/**
	 * Liste des nodes contenant un saut de page ou de colonne.<br> 
	 * Les nodes doivent avoir comme parent le node structurepage.<br>
	 * @param nod
	 * @return
	 */
	public static boolean isNodesContenantSaut(node nod) {
		
		String nameNode = nod.getNomElt();
		
		switch (nameNode) {	
		case "text:p":{
			if(nod.chemin().contains("structurepage")) return true;
			return false;
		}
		case "text:h":{
			if(nod.chemin().contains("structurepage")) return true;
			return false;
		}
		default:
			return false;
		}
	}
	
}
