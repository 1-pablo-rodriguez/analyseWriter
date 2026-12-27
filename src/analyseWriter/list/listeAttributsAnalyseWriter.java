package analyseWriter.list;

public class listeAttributsAnalyseWriter {
	
	public listeAttributsAnalyseWriter() {
		
	}
	
	/**
	 * Retourne VRAI si c'est un attribut utilisé par analyseWriter.<br>
	 * @param attribut
	 * @return
	 */
	public static boolean isAttributAnalyseWriter(String attribut) {
		
		
		switch (attribut) {
		case "evaluer": return true;
		case "addmenu": return true;
		case "saut": return true;
		case "titre": return true;
		case "titre1": return true;
		case "titre2": return true;
		case "titre3": return true;
		case "marquenode": return true;
		case "information": return true;
		case "poids": return true;
		case "analyseStyle": return true;
		case "index": return true;
		case "recherche_index": return true;
		case "recherche_contenu_exact": return true;
		case "recherche_anchor-page-number": return true;
		case "recherche_contenu_plus_proche_voisin": return true;
		case "numero": return true;
		case "numeroabsolue": return true;
		case "isDoublon": return true;
		case "addTitreToutesLesPages":return true;
		
		// attention, il existe aussi listMethodeEvaluationAnalyseWriter
		case "EvaluerATraversAnalyseStyle": return true;
		case "evalNameCreator": return true;
		case "evalNameInitialCreator": return true;
		case "evalNameLegacyStyle": return true;
		case "allContent": return true;
		case "evalNameNode": return true;
		case "evalEntetePasActive": return true;
		case "evalEnteteActive": return true;
		case "evalPiedPagePasActive": return true;
		case "evalPiedPageActive": return true;
		case "evalNameSequence": return true;
		case "evalNamePage": return true;
		case "evalTextUserDefined": return true;
		case "evalNumeroAbsoluePage": return true;
		case "evalNumeroPage": return true;
		case "evalPlacement": return true;
		case "evalLastChild": return true;
		case "evalFirstChild": return true;
		case "evalAncrageNumeroAbsoluePage": return true;
		case "evalFormatageDirect": return true;
		case "evalSautPageColonne": return true;
		case "evalPasParagrapheVide": return true;
		case "evalNombreDePageMaxi": return true;
		case "evalNombreDePageMini": return true;
		case "evalLegacyStyleParentPresent": return true;
		case "evalTABAlignementAGauche": return true;
		case "evalTABStyleLeaderDefault": return true;
		case "evalnombreparagraphe": return true;
		
		case "analysis_filename": return true;
		case "auteur": return true;
		case "baremeABC": return true;
		case "controleDateCreation": return true;
		case "controle_Initial_Creator": return true;
		case "creationDate": return true;
		case "date": return true;
		case "dateModification": return true;
		case "dureeEdition": return true;
		case "filename": return true;
		case "hash": return true;
		case "historiquePresent": return true;
		case "link_help": return true;
		case "link_sujet": return true;
		case "metaSujet": return true;
		case "notefrom": return true;
		case "presenceMetaSujet": return true;
		case "interdireModele": return true;
		case "nombreAuteurMaximum" : return true;
		case "verifAuteurMaximum" : return true;
		case "premierAuteurIdentiqueMoodle": return true;
		case "producteur": return true;
		case "progression": return true;
		case "version": return true;
		case "patch":return true;
		case "modificationDateMini":return true;
		case "dossier":return true;
		case "tolerance_text":return true;
		case "Initial_Creator":return true;
		case "filenameAnalyse":return true;
		case "controleDateModificationMini":return true;
		
		case "OU": return true;

		
		default:
			return false;
		}
	}

}
