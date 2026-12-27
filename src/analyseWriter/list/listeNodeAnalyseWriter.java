package analyseWriter.list;

public class listeNodeAnalyseWriter {

	/**
	 * Liste des nodes de l'application analyseWriter.</br>
	 * @param nameNode
	 * @return
	 */
	public static boolean isNodeAnalyseWriter(String nameNode) {
	
	if(nameNode.equals("fichier")) return true;
	if(nameNode.equals("style:paragraph")) return true;
	if(nameNode.equals("section")) return true;
	if(nameNode.equals("page")) return true;
	if(nameNode.equals("structurepage")) return true;
	if(nameNode.equals("setting")) return true;
	if(nameNode.equals("office:meta")) return true;
	if(nameNode.equals("style:page")) return true;
	if(nameNode.equals("sequences")) return true;
	if(nameNode.equals("numerotationchapitre")) return true;
	if(nameNode.equals("frames")) return true;
	if(nameNode.equals("sections")) return true;
	if(nameNode.equals("tableaux")) return true;
	if(nameNode.equals("biblio")) return true;
	if(nameNode.equals("tablematieres")) return true;
	if(nameNode.equals("tableillustrations")) return true;
	if(nameNode.equals("structurepage")) return true;
	if(nameNode.equals("csv")) return true;
	if(nameNode.equals("zip")) return true;
	if(nameNode.equals("plagiarism")) return true;
	if(nameNode.equals("text:similarity")) return true;
	if(nameNode.equals("color")) return true;
	if(nameNode.equals("translation")) return true;
	if(nameNode.equals("import_moodle")) return true;
	
	if(nameNode.equals("import_moodle")) return true;
	if(nameNode.equals("OU")) return true;
	
	return false;
}
	
}
