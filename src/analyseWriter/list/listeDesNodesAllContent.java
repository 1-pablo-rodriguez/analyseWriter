package analyseWriter.list;

import cXML.node;

public class listeDesNodesAllContent {

	/**
	 * Retourne TRUE si on peut évaluer le contenu du node.</br>
	 * @param nod
	 * @return
	 */
	public static boolean isAllContent(node nod) {
		
		String nameNode = nod.getNomElt();
		
		if(nameNode.contains("style:")) return false;

		switch (nameNode) {		
		case "fichier":return false;
		case "number:text":return false;
		case "text:page-count":return false;
		case "OU":return false;
		case "text:conditional-text":return false;
		case "text:bookmark":return false;
		case "style:tab-stop":return false;
		case "style:text-properties":return false;
		case "style:paragraph-properties":return false;
		case "style:style":return false;
		case "style:default-style\"":return false;
		case "saut:automatique":return false;
		case "style:tab-stops":return false;
		case "sequences":return false;
		case "text:sequence-dec":return false;
		case "numerotationchapitre":return false;
		case "text:outline-level-style":return false;
		case "style:list-level-properties":return false;
		case "style:list-level-label-alignment":return false;
		case "frames":return false;
		case "style:graphic-properties":return false;
		case "office:meta":return false;
		case "meta:document-statistic":return false;
		case "draw:contour-polygon":return false;
		case "text:s":return false;
		case "text:database-display":return false;
		case "sections":return false;
		case "tableaux":return false;
		case "biblio":return false;
		case "tablematieres":return false;
		case "tableillustrations":return false;
		
		default: return true;
		}
		
		

	}
	
	
	
	
}
