package analyseWriter.MEPTL;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.Date;

import javax.swing.JTree;

import cXML.node;


/**
 * 
 * @author pablo rodriguez
 *
 */
public class commandes {

	//** Si la valeur est false alors c'est une application avec inteface graphique.
	public static boolean console = true;
	
	//** Le node du fichier d'analyse
	/**
	 * Le node fichier (correspond au fichier de l'analyse)
	 */
	public static node sujet = new node();
	public static node sujetSauvegarde = new node();
	
	//*********************************************
	//** Le node base de données des évaluations **
	//*********************************************
	/** node des évalations (contient toutes les évaluations) */
	public static node evaluationsBase = null;
	/** node de l'évaluation chargée en mémoire */
	public static node evaluationChargeEnMemoire = null;
	/** Hash code de l'évaluation enregistrée */
	public static int hashCodeEvaluationSave = 0;
	/** Chemin vers le dossier de la base de données */
	public static String PathBaseEvaluations = Paths.get("").toAbsolutePath().toString();
	/** Base de données par défaut qui se trouve dans le même dossier que l'application */
	public static boolean PathBaseEvaluationDefaut = true; //Flag si ce n'est pas le chemin par défaut vers la base de données
	/** Nom du fichier de la base de données des évaluation*/
	public static String NameBaseEvaluations=analyseWriter.baseEvaluations.IndexBaseEvaluation.NOM; //Nom par défaut de la base de données
	/** Nom de l'évaluation chargée en mémoire */
	public static String NameEvaluationCharger = "";
	/** Index dans la table de l'évaluation chargée en mémoire */
	public static int IndexEvaluationCharger = -1;
	
	//*******************************************
	//**         La liste des étudiant         **
	//*******************************************
	/** Le node contenant la liste des étudiants **/
	public static node listesEtudiants = null;
	//** Le node CSV - liste des étudiants **/
	public static node nodeCSV = new node();
	//** Imporatation par défaut d'un CSV liste d'étudiant
	public static String defaut_separator = ";";
    public static String defaut_encoding = "UTF-8";
    public static String defaut_nameid = "identification";
    public static String defaut_nameemail = "adresse";
    public static String defaut_nameStudent = "nom";
    public static String defaut_firstnameStudent = "prenom";
	
	//** L'arbre
	public static JTree tree = new JTree();
	
	
	//*****************************************
	//**               Version               **
	//*****************************************
	public static String version ="V5.0.0"; // La version actuelle
	public static String versionEvaluation = "";
	public static String branch = "Origin";
	public static String Annee ="2026";
	public static boolean newVersion = false;
	public static String nameNewVersion = "V5.0.0"; //Le nom de la nouvelle version qui s'affiche dans le bouton de la version disponible.

	
	//***************************************************
	//** Les commandes par défaut à travers la console **
	//***************************************************
	public static String nameSujet = "";  //sujet par défaut
	public static boolean analyse = false; //analyse des fichiers étudiants
	public static boolean ecritCode = false; // -write : ecriture du code du sujet
	public static boolean ecritSujet = false; // -sujet : ecriture 2 du code du sujet, uniquement les nodes évalués
	public static boolean ecritNodeAnalyse = false;
	public static boolean ecritNoteCSV = false; // ecriture note.csv
	public static boolean writefiles = false; // -writefiles permet d'écrire tous les fichiers XML après la lecture en node
	public static boolean calculLeHashDuFichier = false; //  -hash retourne le hash du fichier d'analyse
	public static boolean sansFeeback = false; // pas de feedback étudiant
	public static boolean verifHisto = false; // vérification des historiques correspond à la commande -verif
	public static boolean verifHisto2 = false; // vérification des historiques lorsqu'il y a aussi analyse
	public static boolean fourniCSV = false; // fourni le fichier CSV contenant la liste des étudiants
	public static boolean badCommand = false ; //erreur dans les commandes
	public static boolean noNote =false; // pas de note dans les feedbacks
	public static boolean noDetail = false; // pas de détail dans les feedbacks
	public static boolean noAfficheProgression = false; // pas d'affichage dans le feedback du coef. de progression
	public static boolean noLogo =false; // pas de logo dans les feedbacks
	public static boolean newLogo=false; // un nouveau logo dans le feedback
	public static boolean licence = false; // affiche la licence
	public static boolean zipfeedback = false;  // Les feedback dans une archive ZIP
	public static boolean fichierStudentMoodle = false;  // Les fichiers étudiants sont directement dans le dossier courant de l'application.
	public static cXML.Run.UserStatus Profil = cXML.Run.UserStatus.TEACHER ; //Le profil TEACHER permet de lire dans les dossiers contenus dans le répertoire courant de l'application. Le profil STUDENT permet de lire au niveau du répertoire courant de l'application. 
	public static boolean fourniDossierDestination = false; //répertoire de destination des feedbacks et CSV;
	public static String nameCSV = ""; //le nom du fichier contenant la liste des étudiants
	public static String nameSVG =""; //le nom du nouveau logo
	public static String contenuFichierSVG =""; // Le nouveau logo
	public static String path ="";
	public static String pathDestination =""; //Pour le mode console uniquement
	public static String Command =""; //récupère le texte de la commande dans la console
	public static String os = System.getProperty("os.name");
	
	//** setting valeur par défaut
	public static String culture = "FR";
	public static int tolerance_characters = 5;
	public static double tolerance_text = 0.8;
	public static int number_match = 2;
	public static int mini_number_modification = 0;
	public static int nombres_modifications_simultané_maxi = 5;
	public static int tolerance_rouge = 30;
	public static int tolerance_vert = 30;
	public static int tolerance_bleu = 30;
	
	//** Variables de mise à jour du fichier d'analyse
	public static boolean MAJnameAnalysisFile =false;
	public static boolean MAJFichierAnalyse = false;
	public static String hash ="0";
	
	//** Variables du fichier d'analyse
	public static String analyse_culture = "FR";
	public static String analyse_metaSujet="";
	public static String analyse_auteur="";
	public static String analyse_Initial_Creator="";
	public static String analyse_version="";
	public static String analyse_creationDate="";
	public static Date analyse_modificationDateMini = null;
	public static String analyse_titre="";
	public static String analyse_link_sujet="";
	public static String analyse_link_help="";
	public static String analyse_date="";
	public static boolean analyse_exclure_name_creator = false;
	public static String analyse_auteur_exclure_historique ="";
	public static boolean analyse_historiquePresent=false;
	public static boolean analyse_presenceMetaSujet=false;
	public static boolean analyse_controleDateCreation=false;
	public static boolean analyse_controleDateModificationMini=false;
	public static boolean analyse_interdireModele=true;
	public static boolean analyse_controle_Initial_Creator=false;
	public static boolean analyse_premierAuteurIdentiqueMoodle=false;
	public static boolean analyse_baremeABC=false;
	public static boolean analyse_verifAuteurMaximum=false;
	public static double analyse_progression=1;
	public static double analyse_notefrom=20;
	public static int analyse_tolerance_characters = 5;
	public static double analyse_tolerance_text = 0.8;
	public static int analyse_number_match = 2;
	public static int analyse_mini_number_modification = 0;
	public static int analyse_nombres_modifications_simultané_maxi = 100;
	public static int analyse_tolerance_rouge = 30;
	public static int analyse_tolerance_vert = 30;
	public static int analyse_tolerance_bleu = 30;
	public static long analyse_size = 98000000;
	public static int analyse_nombreAuteurMaximum = 1;
	public static String analyse_nameZip = "feedbackMoodle"; 
	public static String analyse_hash = "";
	public static String analysis_filename = "";
	
	//********************************************
	//** Variables pour l'interface du logiciel **
	//********************************************
	/**
	 * Titre de l'application<br>
	 * Affiché dans les fenêtre de l'application.
	 */
	public static String Titre = "analyseWriter";
	/**
	 * Chemin absolu vers le fichier d'analyse<br>
	 * Le chemin contient le nom du fichier.
	 */
	public static String PathFilenameAnalysis="";
	/**
	 * Flag de mise à jour de la valeur pour la méthode<br>
	 * MEPTL.verificationFichierAnalyse.
	 */
	public static boolean fichierAnalyseValide = false;
	public static int analyse_Nbre_Fichier_Student = 0;
	public static int analyse_index_Fichier_Student = 0;
	public static StringBuilder message = new StringBuilder();
		
	
	/**
	 * Initialisation des paramètres du node setting d'un fichier d'analyse
	 */
	public static void initialiseParametresSettingProprietes() {
		//** setting valeur par défaut
		 culture = "FR";
		 tolerance_characters = 5;
		 tolerance_text = 0.8;
		 number_match = 2;
		 mini_number_modification = 0;
		 nombres_modifications_simultané_maxi = 100;
		 tolerance_rouge = 30;
		 tolerance_vert = 30;
		 tolerance_bleu = 30;

		
		//** Variables du fichier d'analyse
		 analyse_culture = "FR";
		 analyse_metaSujet="";
		 analyse_auteur="";
		 analyse_Initial_Creator="";
		 analyse_version="";
		 analyse_creationDate="";
		 analyse_titre="";
		 analyse_link_sujet="";
		 analyse_link_help="";
		 analyse_date="";
		 analyse_historiquePresent=false;
		 analyse_interdireModele=true;
		 analyse_premierAuteurIdentiqueMoodle=false;
		 analyse_exclure_name_creator = false;
		 analyse_auteur_exclure_historique = "";
		 analyse_presenceMetaSujet=false;
		 analyse_controleDateCreation=false;
		 analyse_controleDateModificationMini=false;
		 analyse_controle_Initial_Creator=false;
		 analyse_baremeABC=false;
		 analyse_verifAuteurMaximum=false;
		 analyse_progression=1;
		 analyse_notefrom=20;
		 analyse_tolerance_characters = 5;
		 analyse_tolerance_text = 0.8;
		 analyse_number_match = 2;
		 analyse_nombreAuteurMaximum=1;
		 analyse_mini_number_modification = 0;
		 analyse_nombres_modifications_simultané_maxi = 100;
		 analyse_tolerance_rouge = 30;
		 analyse_tolerance_vert = 30;
		 analyse_tolerance_bleu = 30;
		 analyse_size = 98000000;
		 analyse_nameZip = "feedbackMoodle"; 
		
		//** Variables pour l'interface du logiciel
		 analyse_Nbre_Fichier_Student = 0;
		 analyse_index_Fichier_Student = 0;
		message = new StringBuilder();
	}
	
	/**
	 * Initialisation des paramètres d'une évaluation
	 */
	public static void initialiseParametresEvaluation() {
		fourniCSV=false;
		ecritCode = false;
		ecritSujet = false;
		ecritNodeAnalyse = false;
		ecritNoteCSV = false;
		writefiles = false;
		calculLeHashDuFichier = false;
		sansFeeback = false;
		verifHisto = false;
		verifHisto2 = false;
		fourniCSV = false;
		badCommand = false;
		noNote =false;
		noDetail = false;
		noLogo =false;
		newLogo=false;
		licence = false;
		zipfeedback = false;
		fichierStudentMoodle = false;
		nameSVG="";
	}
	
	public static void initialiseNodeCSV() {
		nodeCSV = new node();
		nodeCSV.setNomElt("csv");
		nodeCSV.getAttributs().put("separator",defaut_separator);
		nodeCSV.getAttributs().put("encoding",defaut_encoding);
		node import_csv = new node();
		import_csv.setNomElt("import_moodle");
		import_csv.getAttributs().put("id",defaut_nameid);
		import_csv.getAttributs().put("firstname", defaut_firstnameStudent);
		import_csv.getAttributs().put("email", defaut_nameemail);
		import_csv.getAttributs().put("name", defaut_nameStudent);
		nodeCSV.getNodes().add(import_csv);
	}
		
	
	/**
	 * Clôture avec une erreur de commande
	 */
	public static void clotureWithError() {
		System.exit(0);
	}
	
	
	/**
	 * Bye Bye the application
	 */
	public static void clotureApplication() {
		commandes.message.append("\n  (')_(')");
		commandes.message.append("\n  ( `.° )     Bravo, vous avez travaillé très dur!");
		commandes.message.append("\n  (\")__(\") ... Bye Bye analyseWriter.");
		commandes.message.append("\n");
		if(commandes.console) System.exit(0);
	}
	
	/**
	 * 
	 */
	public static void clotureApplicationAvecErreur() {
		System.out.println();
		System.out.println("\t\t┌────────────────────────────────────────────────────┐");
		System.out.println("\t\t│  (')_(')                                           │");
		System.out.println("\t\t│  ( ;.; )     Une erreur c'est produite.            │");
		System.out.println("\t\t│  (\")__(\") ...  Bye Bye analyseWriter.              │");
		System.out.println("\t\t└────────────────────────────────────────────────────┘");
		System.out.println();
		System.exit(0);
	}
	
	
	
	public static void clotureWithHelp() {
		System.exit(0); 
	}
	
	public static void ErrorFile(String filename) {
		int nbespace = 30-filename.length();
		if (nbespace<0) nbespace=1;	
		commandes.message.append("\n");
		commandes.message.append("\n*************************");
		commandes.message.append("\nERREUR Le fichier \""+ filename + "\" n'existe pas.");
		commandes.message.append("\n*************************");
		commandes.message.append("\n");
		
	}
	
	
	
	/**
	 * Nettoyage de la console.<br/>
	 * <br/>
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public static void CLS() throws InterruptedException, IOException {
	   	new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
	}
	
	

	
	
}

