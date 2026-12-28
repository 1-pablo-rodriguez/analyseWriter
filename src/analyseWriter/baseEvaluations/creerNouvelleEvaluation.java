package analyseWriter.baseEvaluations;

import java.text.ParseException;
import java.util.Date;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import cXML.node;

public class creerNouvelleEvaluation {
	
	boolean majBase = false;
	boolean importation = false;
	private boolean enregistree;

	public boolean isEnregistree() {
		return enregistree;
	}

	
	/**
	 * Mise à jour d'une évaluation.
	 * @param evaluation
	 */
	public creerNouvelleEvaluation(node evaluation) {
		this.majBase=true;
		this.importation = false;
		nouvelleEvaluation(evaluation, evaluation.getAttributs().get("name"));
	}

	/**
	 * Pour réaliser une mise à jour, ou une création, ou encore une importation.<br>
	 * majBase = true pour une mise à jour.<br>
	 * majBase = false pour une création.<br>
	 * importation = true = importation d'une évaluation.<br>
	 * @param evaluation
	 * @param name
	 * @param majBase
	 * @param importation
	 */
	public creerNouvelleEvaluation(node evaluation, String nameEvaluation, boolean majBase, boolean importation) {
		this.majBase = majBase;
		this.importation = importation;
		nouvelleEvaluation(evaluation, nameEvaluation);
	}
	
	private node nouvelleEvaluation(node evaluation, String nameEvaluation) {

		if(nameEvaluation==null) {
			JOptionPane.showMessageDialog(null, "L'évaluation ne possède pas de nom");
			return evaluation;
		}
		
		// création du nouveau node evaluation
		evaluation.setNomElt("evaluation");
		
		// La date est modifiée à la création de l'évaluation.
		Date aujourdhui = new Date();
		try {
			if(!majBase && !importation) {
				//nouvelle évaluation
				evaluation.getAttributs().put("date", analyseWriter.calcul.formatDateWriter.DateLibreOffice(aujourdhui));
				evaluation.getAttributs().put("dateModification", analyseWriter.calcul.formatDateWriter.DateLibreOffice(aujourdhui));
				evaluation.addNode(commandes.sujet);
			}else {
				//Mise à jour
				if(!importation) evaluation.getAttributs().put("dateModification", analyseWriter.calcul.formatDateWriter.DateLibreOffice(aujourdhui));
			}
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		// informations de l'évaluation en création ou MAJ
		evaluation.getAttributs().put("version", commandes.version);
		evaluation.getAttributs().put("name", nameEvaluation);
		evaluation.getAttributs().put("PathFilenameAnalysis", commandes.PathFilenameAnalysis == null ? "" : commandes.PathFilenameAnalysis);
		evaluation.getAttributs().put("path", commandes.path == null ? "" : commandes.path);
		evaluation.getAttributs().put("fichierStudentMoodle", String.valueOf(commandes.fichierStudentMoodle));
		evaluation.getAttributs().put("sansFeeback", String.valueOf(commandes.sansFeeback) );
		evaluation.getAttributs().put("noDetail", String.valueOf(commandes.noDetail) );
		evaluation.getAttributs().put("noNote", String.valueOf(commandes.noNote) );
		evaluation.getAttributs().put("noAfficheProgression", String.valueOf(commandes.noAfficheProgression) );
		evaluation.getAttributs().put("zipfeedback", String.valueOf(commandes.zipfeedback) );
		evaluation.getAttributs().put("verifHisto2", String.valueOf(commandes.verifHisto2) );
		evaluation.getAttributs().put("ecritNoteCSV", String.valueOf(commandes.ecritNoteCSV) );
		evaluation.getAttributs().put("newLogo", String.valueOf(commandes.newLogo) );
		evaluation.getAttributs().put("noLogo", String.valueOf(commandes.noLogo) );
		evaluation.getAttributs().put("analyse_nombres_modifications_simultané_maxi", String.valueOf(commandes.analyse_nombres_modifications_simultané_maxi) );

		evaluation.getAttributs().put("fourniCSV", String.valueOf(commandes.fourniCSV) );
		if(commandes.nameCSV!=null) {
			evaluation.getAttributs().put("nameCSV", commandes.nameCSV );
		}else {
			evaluation.getAttributs().put("nameCSV", "");
		}
		
		//Supprime le node CSV s'il existe, pour le remplacer par le node commandes.nodeCSV
		node nodeSetting = evaluation.retourneFirstEnfantsByName("setting");
		if(nodeSetting.retourneEnfantsByNameExist("fileCSV")) {
			nodeSetting.getNodes().remove(nodeSetting.retourneFirstEnfantsByName("fileCSV"));
		}
		
		// Ajoute les informations sur la liste d'étudiant
		// Dans le nodeCSV, il y a toutes les informations sur chaque étudiants
		// Mais dans le node évaluation, on ne garde que les attribut du node fileCSV.
		if(commandes.nodeCSV!=null) {
			nodeSetting.getNodes().add(commandes.nodeCSV);
			nodeSetting.retourneFirstEnfantsByName("fileCSV").getNodes().clear();
		}
		
		enregistree = new ecritureBaseEvaluation(evaluation).isEnregistree();
		if (enregistree) {
			if (!majBase && !importation) {
				commandes.evaluationChargeEnMemoire = evaluation;
				commandes.IndexEvaluationCharger = 0;
			}
			commandes.NameEvaluationCharger = nameEvaluation;
			commandes.hashCodeEvaluationSave = evaluation.hashCode();
		}

		return evaluation;
	}
	
}
