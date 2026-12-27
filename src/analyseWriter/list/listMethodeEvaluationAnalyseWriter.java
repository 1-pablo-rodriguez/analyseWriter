package analyseWriter.list;

/**
 * les méthodes d'analyseWriter qui peuvent être évaluées</br>
 * dans les styles au travers de l'attribut analyseStyle.
 * @author pabr6
 *
 */
public class listMethodeEvaluationAnalyseWriter {

	public static boolean isMethodeEvaluationAnalyseWriterAvecPoint(String attribut) {
		if(attribut == null) return false;
		
		switch (attribut) {
			case "evalNameNode": return true;
			case "evalLegacyStyleParentPresent": return true;
			
			case "evalTABAlignementAGauche": return true;
			case "evalTABStyleLeaderDefault":return true;
			
			default:
				return false;
			
		}
		
	}
	
}


