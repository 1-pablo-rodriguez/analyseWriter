package analyseWriter.list;

public class listeAttributWriterValeurPasModifiable {

	public listeAttributWriterValeurPasModifiable() {
		
	}
	
	/**
	 * Liste des nodes qui ne peuvent pas être modifiable.</br>
	 * @param nameAttribut
	 * @return
	 */
	public static boolean isNotModifiable(String nameAttribut) {
		
		switch (nameAttribut) {
		case "style:name": return true;
		case "style:class": return true;
		case "style:display-name": return true;
		case "style:next-style-name": return true;
		case "style:parent-style-name": return true;
		case "style:family": return true;
		case "style:master-page-name": return true;
		case "style:page_number": return true;
		case "style:page-layout-name": return true;
		case "numeroabsolue": return true;
		case "numero": return true;
		case "draw:style-name": return true;
		case "text:style-name": return true;
		case "text:name": return true;
		
		default:
			return false;
		}
	}
	
}
