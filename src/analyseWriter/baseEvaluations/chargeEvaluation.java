package analyseWriter.baseEvaluations;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Date;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import analyseWriter.MEPTL.meptl;
import analyseWriter.MEPTL.verificationFichierAnalyse_node_commandesSujet;
import analyseWriter.baseListesEtudiants.chargeListeEtudiants;
import analyseWriter.fenetres.ChargeFichierXML;
import cXML.node;

/**
 * Charge le node évaluation avec le node sujet.
 * @author pabr6
 *
 */
public class chargeEvaluation {

	/**
	 * Charge en mémoire le node évaluation et le node sujet.<br>
	 * Le node commandes.evaluationChargeEnMemoire en mémoire.<br>
	 * Le node commandes.nameSujet en mémoire.<br>
	 * @param index
	 */
	public static boolean chargeEnMémoireEvaluationSelected(Integer index) {
		node evaluation = retourneEvaluationSelected(index);
		if (evaluation == null) {
			return false;
		}

		//* Charge le node sujet provisoirement
		commandes.evaluationChargeEnMemoire = evaluation;
		commandes.hashCodeEvaluationSave = evaluation.hashCode();
		commandes.NameEvaluationCharger= evaluation.getAttributs().get("name");
		commandes.path = evaluation.getAttributs().get("path"); //Dossier des fichiers des étudiants
		
		// Chargement du node sujet depuis la base
		commandes.sujet = evaluation.retourneFirstEnfantsByName("fichier");
		commandes.nameSujet = commandes.sujet.getAttributs().get("analysis_filename");
		commandes.PathFilenameAnalysis = evaluation.getAttributs().get("PathFilenameAnalysis");
		
		//** Les paramètres de l'évaluation
		commandes.versionEvaluation = evaluation.getAttributs().get("version");
		commandes.fichierStudentMoodle = Boolean.valueOf(evaluation.getAttributs().get("fichierStudentMoodle"));
		commandes.sansFeeback = Boolean.valueOf(evaluation.getAttributs().get("sansFeeback"));
		commandes.noDetail = Boolean.valueOf(evaluation.getAttributs().get("noDetail"));
		commandes.noNote = Boolean.valueOf(evaluation.getAttributs().get("noNote"));
		commandes.noAfficheProgression = Boolean.valueOf(evaluation.getAttributs().get("noAfficheProgression"));
		commandes.zipfeedback = Boolean.valueOf(evaluation.getAttributs().get("zipfeedback"));
		commandes.verifHisto2 = Boolean.valueOf(evaluation.getAttributs().get("verifHisto2"));
		commandes.ecritNoteCSV = Boolean.valueOf(evaluation.getAttributs().get("ecritNoteCSV"));
		commandes.newLogo = Boolean.valueOf(evaluation.getAttributs().get("newLogo"));
		commandes.noLogo = Boolean.valueOf(evaluation.getAttributs().get("noLogo"));
		commandes.fourniCSV = Boolean.valueOf(evaluation.getAttributs().get("fourniCSV"));
		commandes.nameCSV  = evaluation.getAttributs().get("nameCSV");
		
		//** Les paramètres de l'évaluation
		if(evaluation.getAttributs().get("analyse_nombres_modifications_simultané_maxi")!=null) {
			commandes.analyse_nombres_modifications_simultané_maxi = Integer.valueOf(evaluation.getAttributs().get("analyse_nombres_modifications_simultané_maxi"));
		}
		
		

		commandes.fourniCSV = Boolean.valueOf(evaluation.getAttributs().get("fourniCSV"));
		commandes.nameSVG  = evaluation.getAttributs().get("nameSVG");
		
		
		commandes.nodeCSV =  evaluation.retourneFirstEnfantsByName("fileCSV");
		if(!commandes.nodeCSV.isVide()) {
			if(commandes.nodeCSV.getAttributs().get("nameListStudent")!=null) {
				String nameListeStudent = commandes.nodeCSV.getAttributs().get("nameListStudent");
				chargeListeEtudiants.chargeDansLeNodeCSVListeEtudiants(nameListeStudent);
			}
		}
		
//		commandes.contenuFichierSVG = evaluation.retourneFirstEnfantsByName("nodSVG").retourneLesContenusEnfants("");
		
		commandes.fichierAnalyseValide = true;
		
		
		try {
			commandes.sujetSauvegarde = commandes.sujet.clone();
		} catch (CloneNotSupportedException e) {
			e.printStackTrace();
		}
		
		//Chargement des paramètres du fichier d'analyse
		meptl.chargementParametresFichierAnalyse();
		
		//** Remise à zéro de la base dans la mémoire de l'application
		commandes.evaluationsBase = null;
		return true;
	}

	public static node retourneLeNodeEvaluation(String date) {
		try {
			Path fichier = IndexBaseEvaluation.fichierActif();
			var lignes = IndexBaseEvaluation.catalogue(fichier).getNodes();
			for (int i = 0; i < lignes.size(); i++) {
				if (Objects.equals(date, lignes.get(i).getAttributs().get("date"))) {
					return charger(fichier, lignes.get(i), i);
				}
			}
		} catch (IOException e) {
			avertir(e);
		}
		return null;
	}

	public static node retourneEvaluationSelected(Integer index) {
		try {
			Path fichier = IndexBaseEvaluation.fichierActif();
			var lignes = commandes.evaluationsBase == null ? IndexBaseEvaluation.catalogue(fichier).getNodes()
					: commandes.evaluationsBase.getNodes();
			if (index == null || index < 0 || index >= lignes.size()) {
				throw new IOException("Sélection d’évaluation invalide.");
			}
			return charger(fichier, lignes.get(index), index);
		} catch (IOException e) {
			avertir(e);
			return null;
		}
	}

	private static node charger(Path fichier, node ligne, int numero) throws IOException {
		if (IndexBaseEvaluation.estIndex(fichier)) {
			return IndexBaseEvaluation.charger(fichier, IndexBaseEvaluation.identifiant(ligne));
		}
		return IndexBaseEvaluation.chargerAncienneBase(fichier, numero);
	}

	private static void avertir(IOException e) {
		JOptionPane.showMessageDialog(null, "Impossible de charger l’évaluation.\n" + e.getMessage(),
				"Base des évaluations", JOptionPane.ERROR_MESSAGE);
	}

	/**
	 * Charge le fichier d'analyse de l'évaluation.<br>
	 * @param file
	 */
	@SuppressWarnings("unused")
	private void chargeLeNodeSujet(File file) {
			
			BufferedReader br;
			try {
				br = new BufferedReader(
				        new InputStreamReader(
				            new FileInputStream(file.getAbsoluteFile()), "UTF-8"));
				String line;
				StringBuilder targetString = new StringBuilder();
				while ((line = br.readLine()) != null) {
					targetString.append(line);
				}
				
				//node.node2(targetString);
				node sujetLoad = new node(targetString.toString().replace("\t","").replace("\r", "").replace("\n", ""));
						
				// Vérification de la conformité du fichier d'analyse
				if(!ChargeFichierXML.fichierSujetValide(sujetLoad)) {
					JOptionPane.showMessageDialog(null, "Le fichier d'analyse n'est pas valide.");
				}else {
					commandes.initialiseParametresSettingProprietes();
					commandes.sujet = sujetLoad;
					commandes.sujetSauvegarde = commandes.sujet.clone();
					
					//Chargement des paramètres du fichier d'analyse
					System.out.println( "Chargement des paramètres du fichier d'analyse");
					meptl.chargementParametresFichierAnalyse();
					
					// Rechercher des erreurs dans le fichier d'analyse
					System.out.println( "Vérification du fichier d'analyse" );
					new verificationFichierAnalyse_node_commandesSujet();
				}
				
			} catch (UnsupportedEncodingException e1) {
				e1.printStackTrace();
			} catch (FileNotFoundException e1) {
				e1.printStackTrace();
			} catch (Exception e) {
			}
			
		}
	
	
	/**
	 * Récupère la date de modification du fichier d'analyse.
	 * @param file
	 * @return
	 */
	@SuppressWarnings("unused")
	private Date recupereDateFichierAnalyseSource(File file) {
		BufferedReader br;
		try {
			br = new BufferedReader(
			        new InputStreamReader(
			            new FileInputStream(file.getAbsoluteFile()), "UTF-8"));
			String line;
			StringBuilder targetString = new StringBuilder();
			while ((line = br.readLine()) != null) {
				targetString.append(line);
			}
			
			//node.node2(targetString);
			node sujetLoad = new node(targetString.toString().replace("\t","").replace("\r", "").replace("\n", ""));
					
			// Vérification de la conformité du fichier d'analyse
			if(!ChargeFichierXML.fichierSujetValide(sujetLoad)) {
				JOptionPane.showMessageDialog(null, "Le fichier d'analyse n'est pas valide.");
			}else {
				if(sujetLoad.getAttributs().get("date")!=null) {
					String dateString = sujetLoad.getAttributs().get("date");
					return analyseWriter.calcul.formatDateWriter.DateLibreOffice(dateString);
				}
				
			}
			
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		} catch (FileNotFoundException e1) {
			e1.printStackTrace();
		} catch (Exception e) {
		}
		 return null;
		
	}
	
	
}

