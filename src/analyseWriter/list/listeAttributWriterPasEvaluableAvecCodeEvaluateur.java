package analyseWriter.list;

public class listeAttributWriterPasEvaluableAvecCodeEvaluateur {

	public listeAttributWriterPasEvaluableAvecCodeEvaluateur(){
		
	}
	
	/**
	 * Liste des attributs Writer qui ne peuvent pas être évaluer par un code évaluateurs.</br>
	 * 
	 * @param nameAttribut
	 * @return
	 */
	public static boolean isNotEvaluable(String nameAttribut) {
		
		
		switch (nameAttribut) {
		case "style:name":return true;
		case "style:page-layout-name":return true;
		case "style:family":return true;
		case "text:name":return true;
		case "text:style-name":return true;
		
		default:
			return false;
		}
	}
	
}
