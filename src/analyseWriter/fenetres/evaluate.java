package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import analyseWriter.MEPTL.commandes;
import analyseWriter.MEPTL.meptl;
import analyseWriter.MEPTL.verificationFichierAnalyse_node_commandesSujet;
import analyseWriter.action.actAbout;
import analyseWriter.action.actDocumentation;
import analyseWriter.action.actExit;
import analyseWriter.action.actLicence;
import analyseWriter.action.actOpenBaseEvaluation;
import analyseWriter.action.actOpenBaseListesEtudiants;
import analyseWriter.action.actSaveEvaluation;
import analyseWriter.action.actTutoriels;
import analyseWriter.evaluer.evaluerLesFichiersEtudiants;
import cXML.Run;
import net.miginfocom.swing.MigLayout;

/**
 * 
 * @author pablo rodriguez
 *
 */
public class evaluate extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	/**
	 * 
	 */
	private JToolBar toolBar;
	private JPanel contentPane;
	private static JLabel lblPath;
	private static JLabel lblFileAnalyse;
	private static JLabel lblListe;
	private static JLabel lblImageDossierEtudiant;
	private static JLabel lblNoFeedBack;
	private static JLabel lblNoDeatail;
	private static JLabel lblnonote;
	private static JLabel lblnozip;
	private static JLabel lblVerifHistorique;
	private static JLabel lblCsvNote;
	private static JLabel lblNameEvaluation;
	private static  JCheckBox chckbxfichiersEtudiants;
	private  static JCheckBox chckbxZipfeedback;
	private  static JCheckBox chckbxnoFeedback;
	private  static JCheckBox chckbxNoNote;
	private  static JCheckBox chckCSVNotes;
	private  static JCheckBox chckbxVerif;
	private static JCheckBox chckbxNoDetail;
	private static JCheckBox chckPasDeProgression ;
	private static JScrollPane scrollPane = new JScrollPane();
	private static JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar();
	private static  afficheText txtpnmessages;
	private JButton btnChargeEvaluation = new JButton();
	private JButton btnSaveEvaluation = new JButton();
	
	private static evaluate instance;
	public static boolean isDispose = true;
	
	/**
	 * Create the frame.
	 */
	public void initialize() throws UnsupportedLookAndFeelException{
        
		setSize(1600,900);
		
		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		this.setIconImage(img.getImage());
		setTitle(commandes.Titre + " " + commandes.version + " " + commandes.branch);
		
		setLocationRelativeTo( null );
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
		
		createMenu();
		createToolBar();
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelNord = new JPanel();
		contentPane.add(panelNord, BorderLayout.NORTH);
		panelNord.setLayout(new GridLayout(1, 1, 0, 0));
		
		panelNord.add(toolBar);
		
		
		JPanel panelWestBase = new JPanel();
		panelWestBase.setLayout(new BorderLayout(0, 0));
		contentPane.add(panelWestBase, BorderLayout.WEST);
		
		JPanel panelWestBaseNord = new JPanel();
		    
		GridLayout gl_panelWestBaseNord = new GridLayout();
		gl_panelWestBaseNord.setRows(4);
		panelWestBaseNord.setLayout(gl_panelWestBaseNord );
		panelWestBase.add(panelWestBaseNord, BorderLayout.NORTH);
		
		JPanel panelBoutons = new JPanel();
		panelWestBase.add(panelBoutons, BorderLayout.WEST);
		panelBoutons.setLayout(new MigLayout("", "[24px][260px]", "[][][][][][][][][][][][][][][][]"));
		
		
		JLabel lblIconAccueilEvaluation = new JLabel("");
		lblIconAccueilEvaluation.setVerticalAlignment(SwingConstants.TOP);
		lblIconAccueilEvaluation.setIcon(new ImageIcon(evaluate.class.getResource("/resources/accueil evaluation.png")));
		lblIconAccueilEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
		panelWestBaseNord.add(lblIconAccueilEvaluation, BorderLayout.NORTH);
		
		lblNameEvaluation = new JLabel("<html><b><u>Evalution</u> :</b></html>");
		panelWestBaseNord.add(lblNameEvaluation);
		lblNameEvaluation.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		lblFileAnalyse = new JLabel("<HTML><B><U>Fichier de l'analyse</U></B> : </HTML>");
		panelWestBaseNord.add(lblFileAnalyse);
		lblFileAnalyse.setHorizontalAlignment(SwingConstants.LEFT);
		lblFileAnalyse.setFont(new Font("Tahoma", Font.PLAIN, 14));
		
		
		lblPath = new JLabel();
		panelWestBaseNord.add(lblPath);
		lblPath.setHorizontalAlignment(SwingConstants.LEFT);
		lblPath.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblPath.setText("<HTML><B><U>Dossier de l'évaluation</U></B> : </HTML>");
		
		
		chckbxfichiersEtudiants = new JCheckBox("<html>Les fichiers des étudiants<b><br>ne sont pas</b> dans des dossiers nominatifs</html>");
		chckbxfichiersEtudiants.setToolTipText("Cochez si les fichiers ne sont pas dans des dossiers nominatifs.");
		
		JLabel lblListeStudent = new JLabel(new ImageIcon(getClass().getResource("/resources/listestudent.png")));
		panelBoutons.add(lblListeStudent, "cell 0 0");
		
		
		lblListe = new JLabel("<html><b>Liste ???</b></html>");
		lblListe.setToolTipText("Le nom de la liste d'étudiant chargé en memoire.");
		lblListe.setForeground(Color.BLUE);
		lblListe.setHorizontalAlignment(SwingConstants.CENTER);
		lblListe.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblListe.setOpaque(true);
		panelBoutons.add(lblListe, "cell 1 0,alignx left,aligny center");
		
		
		lblImageDossierEtudiant = new JLabel(new ImageIcon(getClass().getResource("/resources/dossieretudiant.png")));
		panelBoutons.add(lblImageDossierEtudiant, "flowx,cell 0 2,alignx left,aligny center");
		chckbxfichiersEtudiants.setFont(new Font("Tahoma", Font.PLAIN, 12));
		chckbxfichiersEtudiants.setToolTipText("Cochez si les fichiers des étudiants ne sont pas dans des dossier nominatifs");
		panelBoutons.add(chckbxfichiersEtudiants, "cell 1 2,growx,aligny center");
		chckbxfichiersEtudiants.setSelected(commandes.fichierStudentMoodle);
		if(commandes.fichierStudentMoodle) {
			chckbxfichiersEtudiants.setToolTipText("Décochez si les fichiers sont dans des dossiers nominatifs.");
			lblImageDossierEtudiant.setIcon(new ImageIcon(getClass().getResource("/resources/fichieretudiant.png")));
			chckbxfichiersEtudiants.setText("<html>Les fichiers des étudiants<b><br>ne sont pas</b> dans des dossiers nominatifs</html>");
		}else {
			chckbxfichiersEtudiants.setToolTipText("Cochez si les fichiers ne sont pas dans des dossiers nominatifs.");
			lblImageDossierEtudiant.setIcon(new ImageIcon(getClass().getResource("/resources/dossieretudiant.png")));
			chckbxfichiersEtudiants.setText("<html>Les fichiers des étudiants<b><br>sont</b> dans des dossiers nominatifs</html>");
		}
		chckbxfichiersEtudiants.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxfichiersEtudiants.isSelected()) {
					commandes.fichierStudentMoodle=true;
					chckbxfichiersEtudiants.setToolTipText("Décochez si les fichiers sont dans des dossiers nominatifs.");
					chckbxfichiersEtudiants.setText("<html>Les fichiers des étudiants<b><br>ne sont pas</b> dans des dossiers nominatifs</html>");
					lblImageDossierEtudiant.setIcon(new ImageIcon(getClass().getResource("/resources/fichieretudiant.png")));
					commandes.evaluationChargeEnMemoire.getAttributs().put("fichierStudentMoodle", "true" );
				}else {
					commandes.fichierStudentMoodle=false;
					chckbxfichiersEtudiants.setToolTipText("Cochez si les fichiers ne sont pas dans des dossiers nominatifs.");
					chckbxfichiersEtudiants.setText("<html>Les fichiers des étudiants<b><br>sont</b> dans des dossiers nominatifs</html>");
					lblImageDossierEtudiant.setIcon(new ImageIcon(getClass().getResource("/resources/dossieretudiant.png")));
					commandes.evaluationChargeEnMemoire.getAttributs().put("fichierStudentMoodle", "false" );
				}
			}
		});
		
		chckPasDeProgression = new JCheckBox("<html><p><b>Afficher</b> le coefficient de<br>progression dans les feedbacks.</p></html>");
		chckPasDeProgression.setToolTipText("Cochez si vous ne voulez pas afficher le coef. de profression dans les feeedbacks.");
		JLabel lblafficheprogression = new JLabel((new ImageIcon(create.class.getResource("/resources/afficheprogression.png"))));
		panelBoutons.add(lblafficheprogression, "cell 0 1");
		if(commandes.noAfficheProgression) {
			chckPasDeProgression.setToolTipText("Décochez si vous voulez afficher le coef. de profression dans les feeedbacks.");
			chckPasDeProgression.setText("<html><p><b>Ne pas afficher</b> le coefficient de<br>progression dans les feedbacks.</p></html>");
			lblafficheprogression.setIcon(new ImageIcon(create.class.getResource("/resources/noafficheprogression.png")));
		}else {
			chckPasDeProgression.setToolTipText("Cochez si vous ne voulez pas afficher le coef. de profression dans les feeedbacks.");
			chckPasDeProgression.setText("<html><p><b>Afficher</b> le coefficient de<br>progression dans les feedbacks.</p></html>");	
			lblafficheprogression.setIcon(new ImageIcon(create.class.getResource("/resources/afficheprogression.png")));
		}
		chckPasDeProgression.setFont(new Font("Tahoma", Font.PLAIN, 12));
		panelBoutons.add(chckPasDeProgression, "cell 1 1,alignx left,aligny center");
		chckPasDeProgression.setSelected(commandes.noAfficheProgression);
		chckPasDeProgression.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckPasDeProgression.isSelected()) {
					chckPasDeProgression.setToolTipText("Décochez si vous voulez afficher le coef. de profression dans les feeedbacks.");
					commandes.noAfficheProgression=true;
					chckPasDeProgression.setText("<html><p><b>Ne pas afficher</b> le coefficient de<br>progression dans les feedbacks.</p></html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("noAfficheProgression", "true" );
					lblafficheprogression.setIcon(new ImageIcon(create.class.getResource("/resources/noafficheprogression.png")));
				}else {
					chckPasDeProgression.setToolTipText("Cochez si vous ne voulez pas afficher le coef. de profression dans les feeedbacks.");
					chckPasDeProgression.setText("<html><p><b>Afficher</b> le coefficient de<br>progression dans les feedbacks.</p></html>");
					commandes.noAfficheProgression=false;
					commandes.evaluationChargeEnMemoire.getAttributs().put("noAfficheProgression", "false" );
					lblafficheprogression.setIcon(new ImageIcon(create.class.getResource("/resources/afficheprogression.png")));
				}
			}
		});
		
		chckbxnoFeedback = new JCheckBox("<html><b>Générer</b> des feedbacks<br>pour chaque étudiant.</html>");
		chckbxnoFeedback.setToolTipText("Cochez si vous ne voulez pas générer des feedbacks.");
		chckbxnoFeedback.setFont(new Font("Tahoma", Font.PLAIN, 12));
		panelBoutons.add(chckbxnoFeedback, "cell 1 3,growx,aligny top");
		chckbxnoFeedback.setSelected(commandes.sansFeeback);
		lblNoFeedBack = new JLabel(new ImageIcon(getClass().getResource("/resources/feedbackstudent.png")));
		panelBoutons.add(lblNoFeedBack, "cell 0 3");
		if(commandes.sansFeeback) {
			chckbxnoFeedback.setToolTipText("Décochez si vous voulez générer des feedbacks.");
			chckbxnoFeedback.setText("<html><b>Ne pas générer</b> des feedbacks<br>pour chaque étudiant.</html>");
			lblNoFeedBack.setIcon(new ImageIcon(getClass().getResource("/resources/nofeedbackstudent.png")));
		}else {
			chckbxnoFeedback.setToolTipText("Cochez si vous ne voulez pas générer des feedbacks.");
			chckbxnoFeedback.setText("<html><b>Générer</b> des feedbacks<br>pour chaque étudiant.</html>");
			lblNoFeedBack.setIcon(new ImageIcon(getClass().getResource("/resources/feedbackstudent.png")));
		}
		chckbxnoFeedback.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxnoFeedback.isSelected()) {
						chckbxnoFeedback.setToolTipText("Décochez si vous voulez générer des feedbacks.");
						lblNoFeedBack.setIcon(new ImageIcon(getClass().getResource("/resources/nofeedbackstudent.png")));
						commandes.sansFeeback=true;
						chckbxnoFeedback.setText("<html><b>Ne pas générer</b> des feedbacks<br>pour chaque étudiant.</html>");
						commandes.evaluationChargeEnMemoire.getAttributs().put("sansFeeback", "true" );
					}else {
						chckbxnoFeedback.setToolTipText("Cochez si vous ne voulez pas générer des feedbacks.");
						lblNoFeedBack.setIcon(new ImageIcon(getClass().getResource("/resources/feedbackstudent.png")));
						commandes.sansFeeback=false;
						chckbxnoFeedback.setText("<html><b>Générer</b> des feedbacks<br>pour chaque étudiant.</html>");
						commandes.evaluationChargeEnMemoire.getAttributs().put("sansFeeback", "false" );
					}
			}
		});
		

		lblNoDeatail = new JLabel(new ImageIcon(getClass().getResource("/resources/detailfeedback.png")));
		chckbxNoDetail = new JCheckBox("<html><b>Afficher</b> les détails des erreurs<br>dans les feedbacks.</html>");
		chckbxNoDetail.setFont(new Font("Tahoma", Font.PLAIN, 12));
		panelBoutons.add(chckbxNoDetail, "cell 1 4,growx,aligny top");
		chckbxNoDetail.setSelected(commandes.noDetail);
		chckbxNoDetail.setToolTipText("Cochez si vous ne voulez pas afficher les détails de l'évaluation dans les feedbacks.");
		panelBoutons.add(lblNoDeatail, "cell 0 4");
		if(commandes.noDetail) {
			chckbxNoDetail.setToolTipText("Décochez si vous voulez afficher les détails de l'évaluation dans les feedbacks.");
			chckbxNoDetail.setText("<html><b>Ne pas afficher</b> les détails des erreurs<br>dans les feedbacks.</html>");
			lblNoDeatail.setIcon(new ImageIcon(getClass().getResource("/resources/nodetailfeedback.png")));
		}else {
			chckbxNoDetail.setToolTipText("Cochez si vous ne voulez pas afficher les détails de l'évaluation dans les feedbacks.");
			chckbxNoDetail.setText("<html><b>Afficher</b> les détails des erreurs<br>dans les feedbacks.</html>");
			lblNoDeatail.setIcon(new ImageIcon(getClass().getResource("/resources/detailfeedback.png")));
		}
		chckbxNoDetail.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxNoDetail.isSelected()) {
					chckbxNoDetail.setToolTipText("Décochez si vous voulez afficher les détails de l'évaluation dans les feedbacks.");
					lblNoDeatail.setIcon(new ImageIcon(getClass().getResource("/resources/nodetailfeedback.png")));
					commandes.noDetail=true;
					chckbxNoDetail.setText("<html><b>Ne pas afficher</b> les détails des erreurs<br>dans les feedbacks.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("noDetail", "true" );
				}else {
					lblNoDeatail.setIcon(new ImageIcon(getClass().getResource("/resources/detailfeedback.png")));
					commandes.noDetail=false;
					chckbxNoDetail.setToolTipText("Cochez si vous ne voulez pas afficher les détails de l'évaluation dans les feedbacks.");
					chckbxNoDetail.setText("<html><b>Afficher</b> les détails des erreurs<br>dans les feedbacks.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("noDetail", "false" );
				}
			}
		});


		
		chckbxNoNote = new JCheckBox("<html><b>Afficher</b> les notes dans les feedbacks.</html>");
		chckbxNoNote.setToolTipText("Cochez si vous ne voulez pas faire apparaître les notes dans les feedbacks.");
		chckbxNoNote.setFont(new Font("Tahoma", Font.PLAIN, 12));
		chckbxNoNote.setSelected(commandes.noNote);
		lblnonote = new JLabel(new ImageIcon(evaluate.class.getResource("/resources/notestudent.png")));
		panelBoutons.add(lblnonote, "cell 0 5");
		panelBoutons.add(chckbxNoNote, "cell 1 5,grow");
		if(commandes.noNote) {
			chckbxNoNote.setToolTipText("Décochez si vous voulez faire apparaître les notes dans les feedbacks.");
			chckbxNoNote.setText("\"<html><b>Ne pas Afficher</b> les notes dans les feedbacks.</html>\"");
			lblnonote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nonotestudent.png")));
		}else {
			chckbxNoNote.setToolTipText("Cochez si vous ne voulez pas faire apparaître les notes dans les feedbacks.");
			chckbxNoNote.setText("<html><b>Afficher</b> les notes dans les feedbacks.</html>");
			lblnonote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/notestudent.png")));
		}
		chckbxNoNote.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxNoNote.isSelected()) {
					chckbxNoNote.setToolTipText("Décochez si vous voulez faire apparaître les notes dans les feedbacks.");
					lblnonote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nonotestudent.png")));
					commandes.noNote=true;
					chckbxNoNote.setText("<html><b>Ne pas afficher</b> les notes dans les feedbacks.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("noNote", "true" );
				}else {
					chckbxNoNote.setToolTipText("Cochez si vous ne voulez pas faire apparaître les notes dans les feedbacks.");
					lblnonote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/notestudent.png")));
					commandes.noNote=false;
					chckbxNoNote.setText("<html><b>Afficher</b> les notes dans les feedbacks.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("noNote", "false" );
				}
			}
		});
		
		

		chckbxZipfeedback = new JCheckBox("<html><b>Zipper</b> les feedbacks<br>pour les importer dans Moodle.</html>");
		chckbxZipfeedback.setToolTipText("Cochez si vous voulez placer les feedbacks dans une archive ZIP");
		chckbxZipfeedback.setFont(new Font("Tahoma", Font.PLAIN, 12));
		lblnozip = new JLabel(new ImageIcon(evaluate.class.getResource("/resources/zipstudent.png")));
		panelBoutons.add(lblnozip, "cell 0 6");
		panelBoutons.add(chckbxZipfeedback, "cell 1 6,grow");
		chckbxZipfeedback.setSelected(commandes.zipfeedback);
		if(commandes.zipfeedback) {
			chckbxZipfeedback.setToolTipText("Décochez si vous ne voulez pas placer les feedbacks dans une archive ZIP");
			chckbxZipfeedback.setText("<html><b>Ne pas zipper</b> les feedbacks<br>pour les importer dans Moodle.</html>");
			lblnozip.setIcon(new ImageIcon(evaluate.class.getResource("/resources/zipstudent.png")));
		}else {
			chckbxZipfeedback.setToolTipText("Cochez si vous voulez placer les feedbacks dans une archive ZIP");
			chckbxZipfeedback.setText("<html><b>Zipper</b> les feedbacks<br>pour les importer dans Moodle.</html>");
			lblnozip.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nozipstudent.png")));
		}
		chckbxZipfeedback.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxZipfeedback.isSelected()) {
					chckbxZipfeedback.setToolTipText("Décochez si vous ne voulez pas placer les feedbacks dans une archive ZIP");
					lblnozip.setIcon(new ImageIcon(evaluate.class.getResource("/resources/zipstudent.png")));
					commandes.zipfeedback=true;
					chckbxZipfeedback.setText("<html><b>Ne pas zipper</b> les feedbacks<br>pour les importer dans Moodle.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("zipfeedback", "true" );
				}else {
					chckbxZipfeedback.setToolTipText("Cochez si vous voulez placer les feedbacks dans une archive ZIP");
					lblnozip.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nozipstudent.png")));
					commandes.zipfeedback=false;
					chckbxZipfeedback.setText("<html><b>Zipper</b> les feedbacks<br>pour les importer dans Moodle.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("zipfeedback", "false" );
				}
			}
		});
		
		chckbxVerif = new JCheckBox("<html><b>Ne pas vérifier</b> les historiques avant<br>l'évaluation des fichiers.</html>");
		lblVerifHistorique = new JLabel(new ImageIcon(evaluate.class.getResource("/resources/noverifhistoriquestudent.png")));
		panelBoutons.add(lblVerifHistorique, "cell 0 7");
		chckbxVerif.setFont(new Font("Tahoma", Font.PLAIN, 12));
		panelBoutons.add(chckbxVerif, "flowy,cell 1 7,growx,aligny top");
		chckbxVerif.setSelected(commandes.verifHisto2);
		if(commandes.verifHisto2) {
			chckbxVerif.setToolTipText("Décochez si vous voulez ne pas vérifier l'historique des modifications.");
			chckbxVerif.setText("<html><b>Vérifier</b> les historiques avant<br>l'évaluation des fichiers.</html>");
			lblVerifHistorique.setIcon(new ImageIcon(evaluate.class.getResource("/resources/verifhistoriquestudent.png")));
		}else {
			chckbxVerif.setToolTipText("Cochez si vous voulez vérifier l'historique des modifications.");
			chckbxVerif.setText("<html><b>Ne pas vérifier</b> les historiques avant<br>l'évaluation des fichiers.</html>");
			lblVerifHistorique.setIcon(new ImageIcon(evaluate.class.getResource("/resources/noverifhistoriquestudent.png")));
		}
		chckbxVerif.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckbxVerif.isSelected()) {
					lblVerifHistorique.setIcon(new ImageIcon(evaluate.class.getResource("/resources/verifhistoriquestudent.png")));
					commandes.verifHisto2=true;
					chckbxVerif.setToolTipText("Décochez si vous voulez ne pas vérifier l'historique des modifications.");
					chckbxVerif.setText("<html><b>Vérifier</b> les historiques avant<br>l'évaluation des fichiers.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("verifHisto2", "true" );
				}else {
					chckbxVerif.setToolTipText("Cochez si vous voulez vérifier l'historique des modifications.");
					lblVerifHistorique.setIcon(new ImageIcon(evaluate.class.getResource("/resources/noverifhistoriquestudent.png")));
					commandes.verifHisto2=false;
					chckbxVerif.setText("<html><b>Ne pas vérifier</b> les historiques avant<br>l'évaluation des fichiers.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("verifHisto2", "false" );
				}
			}
		});
		
		lblCsvNote = new JLabel(new ImageIcon(evaluate.class.getResource("/resources/nocsvstudent.png")));
		panelBoutons.add(lblCsvNote, "cell 0 8");
		chckCSVNotes = new JCheckBox("<html><b>Ne pas créer</b> un fichier CSV<br>des notes.</html>");
		chckCSVNotes.setToolTipText("Cochez si vous voulez importer les notes dans un fichier CSV.");
		panelBoutons.add(chckCSVNotes, "flowx,cell 1 8,grow");
		chckCSVNotes.setSelected(commandes.ecritNoteCSV);
		chckCSVNotes.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				if(chckCSVNotes.isSelected()) {
					chckCSVNotes.setToolTipText("Décochez si vous voulez ne pas importer les notes dans un fichier CSV.");
					lblCsvNote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/csvstudent.png")));
					commandes.ecritNoteCSV=true;
					chckCSVNotes.setText("<html><b>Ne pas créer</b> un fichier CSV<br>des notes.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("ecritNoteCSV", "true" );
				}else {
					chckCSVNotes.setToolTipText("Cochez si vous voulez importer les notes dans un fichier CSV.");
					lblCsvNote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nocsvstudent.png")));
					commandes.ecritNoteCSV=false;
					chckCSVNotes.setText("<html><b>Créer</b> un fichier CSV<br>des notes.</html>");
					commandes.evaluationChargeEnMemoire.getAttributs().put("ecritNoteCSV", "false" );
				}
			}
		});
		if(commandes.ecritNoteCSV) {
			chckCSVNotes.setToolTipText("Décochez si vous voulez ne pas importer les notes dans un fichier CSV.");
			lblCsvNote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/csvstudent.png")));
			chckCSVNotes.setText("<html><b>Ne pas créer</b> un fichier CSV<br>des notes.</html>");
		}else {
			lblCsvNote.setIcon(new ImageIcon(evaluate.class.getResource("/resources/nocsvstudent.png")));
			chckCSVNotes.setToolTipText("Cochez si vous voulez importer les notes dans un fichier CSV.");
			chckCSVNotes.setText("<html><b>Créer</b> un fichier CSV<br>des notes.</html>");
		}
				

		
		JPanel panelCentre = new JPanel();
		contentPane.add(panelCentre, BorderLayout.CENTER);
		panelCentre.setLayout(new BorderLayout(0, 0));
		
		panelCentre.add(scrollPane);
		
		
		txtpnmessages = new afficheText();
		txtpnmessages.setForeground(Color.BLACK);
		txtpnmessages.setFont(new Font("Tahoma", Font.PLAIN, 16));
		txtpnmessages.setBackground(Color.LIGHT_GRAY);
		txtpnmessages.setContentType("text/html");
		txtpnmessages.setText(baliseStyle.balise() + "<hr><h1 class\"city\">*** Charger un fichier d'analyse. ***</h1><hr>");
		scrollPane.setViewportView(txtpnmessages);
		
		
		if(commandes.nodeCSV!=null) {
			if(commandes.nodeCSV.getAttributs().get("nameListStudent")==null) {
				commandes.nodeCSV.getAttributs().put("nameListStudent","?");
				commandes.nodeCSV.getAttributs().put("year", "?");
				lblListe.setText("<html><b>Liste ???</b></html>");
			}else {
				lblListe.setText("<html><b>"+commandes.nodeCSV.getAttributs().get("nameListStudent")+"</b></html>");
			}
		}else {
			lblListe.setText("<html><b>Liste ???</b></html>");
		}
		
		// Positionne le curseur au début du texte pour que le JScrollPane affiche le haut
		positionScrollDebut();
		
		this.setExtendedState(MAXIMIZED_BOTH);
		ListenerAction();
		refreshLabel();
		setVisible(true);
	}
	

	public static void positionScrollDebut() {
		// Positionne le curseur au début du texte pour que le JScrollPane affiche le haut
        SwingUtilities.invokeLater(() -> {
        	txtpnmessages.setCaretPosition(0);
            verticalScrollBar.setValue(verticalScrollBar.getMinimum());
        });
	}
	
	
	private void ListenerAction() {
		
		/**
		 * Ferme la fenêtre et quitte l'application.
		 */
		addWindowListener(new java.awt.event.WindowAdapter() {
		    @Override
		    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
		    	  new actExit().actionPerformed(null);
		    }
		});
		
		
	}
	
	/**
	 * Affichage de la fenêtre.
	 * @return
	 */
	public static evaluate getInstance() {
        if (instance == null) {
            instance = new evaluate();
        }else {
        	instance.setVisible(true);
        }
       
        if(commandes.fichierAnalyseValide) {
       		refreshLabel();
       	}else {
       		txtpnmessages.setText(baliseStyle.balise() + "<hr class=\"city\"><h1>*** Veuillez charger une évaluation ***</h1><hr>");
       	}
        positionScrollDebut();
        isDispose=false;
        return instance;
    }
	
	public  static void ferme() {
		if(!isDispose) {
			isDispose=true;
			instance.dispose();
		}
	}
	
	/**
	 * Create the application.
	 */
	public evaluate() {
		try {
			initialize();
		} catch (UnsupportedLookAndFeelException e) {
			e.printStackTrace();
		}
		setVisible(true);
	}
	
	
	/**
	 * Création du menu principal de la fenêtre.</br>
	 */
	private void createMenu() {
		JMenuBar menuBar = new JMenuBar();
		menuBar.setFont(new Font("Segoe UI", Font.BOLD, 14));
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("Base des évaluations");
		mnNewMenu.setMnemonic( 'F' );
		menuBar.add(mnNewMenu);
		JMenuItem menuItem = mnNewMenu.add( new actOpenBaseEvaluation() );
		menuItem.setText("Base des évaluations");
		mnNewMenu.addSeparator();
		mnNewMenu.add( new actSaveEvaluation() );
		mnNewMenu.addSeparator();
		mnNewMenu.add( new actExit() );

		
		
		JMenu mnMenu_Liste_Etudiant = new JMenu("Liste des étudiants");
		menuBar.add(mnMenu_Liste_Etudiant);
		mnMenu_Liste_Etudiant.add(new actOpenBaseListesEtudiants());
		mnMenu_Liste_Etudiant.addSeparator();
		mnMenu_Liste_Etudiant.add(actAfficheListeEtudiant);

		
		JMenu mnMenu_Evaluation = new JMenu("Evaluer des étudiants");
		menuBar.add(mnMenu_Evaluation);
		JMenuItem menuItem_1 = mnMenu_Evaluation.add(actSelectFolder);
		menuItem_1.setText("Dossier des étudiants");
		mnMenu_Evaluation.addSeparator();
		JMenuItem menuItem_2 = mnMenu_Evaluation.add(actEvaluate);
		menuItem_2.setText("Evaluer les fichiers des étudiants");
		mnMenu_Evaluation.addSeparator();
		mnMenu_Evaluation.add(actVerifHistorique);
		
		JMenu mnMenu_Informations = new JMenu("Aides");
		menuBar.add(mnMenu_Informations);
		mnMenu_Informations.add( new actAbout() );
		mnMenu_Informations.addSeparator();
		mnMenu_Informations.add(new actDocumentation());
		mnMenu_Informations.addSeparator();
		mnMenu_Informations.add(new actTutoriels());
		mnMenu_Informations.addSeparator();
		mnMenu_Informations.add( new actLicence());
	}
	
	
	/**
	 * Création de la barre d'outil de la fenêtre.</br>
	 */
	private void createToolBar() {
		toolBar = new JToolBar();
		btnChargeEvaluation = toolBar.add(new actOpenBaseEvaluation());
		btnChargeEvaluation.setIcon(new ImageIcon(create.class.getResource("/resources/BaseEvaluations.png")));
		btnChargeEvaluation.setHideActionText(true);
		toolBar.add(btnChargeEvaluation);

       	btnSaveEvaluation = toolBar.add( new actSaveEvaluation());
       	btnSaveEvaluation.setHideActionText( true );
		btnSaveEvaluation.setIcon(new ImageIcon(evaluate.class.getResource("/resources/saveEvaluation.png")));
		btnSaveEvaluation.setVisible(true);
		toolBar.add(btnSaveEvaluation);
		
		toolBar.addSeparator();
				
		JButton btnInformationAnalyse = toolBar.add( actCodeFichierAnalyse );
		btnInformationAnalyse.setVisible(false);
		btnInformationAnalyse.setHideActionText(true);
		btnInformationAnalyse.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseInfo2.png")));
				
		
		JButton btnAfficheCodeFichierAnalyse = toolBar.add( actAboutFichierAnalyse );
		btnAfficheCodeFichierAnalyse.setToolTipText("Informations sur l'évaluation chargée en mémoire (Ctrl+K)");
		btnAfficheCodeFichierAnalyse.setHideActionText(true);
		btnAfficheCodeFichierAnalyse.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseInfo.png")));
		toolBar.add(btnAfficheCodeFichierAnalyse);
		
		JButton btnModifierFichierAnalyse = toolBar.add(actModifierFichierAnalyse);

		btnModifierFichierAnalyse.setIcon(new ImageIcon(evaluate.class.getResource("/resources/versfichierAnalyse.png")));
		btnModifierFichierAnalyse.setHideActionText(true);
		toolBar.add(btnModifierFichierAnalyse);
		
		JButton btnEvaluerLesFichiers = toolBar.add(actEvaluate); 
		btnEvaluerLesFichiers.setHideActionText(true);
		
		toolBar.addSeparator();
		
		JButton btnBaseListeEtudiant = new JButton(new actOpenBaseListesEtudiants());
		btnBaseListeEtudiant.setText("");
		toolBar.add(btnBaseListeEtudiant);

//		JButton btnFichierCSV = toolBar.add(actChargeListeEtudiantCSV );
//		btnFichierCSV.setHideActionText(true);
//		btnFichierCSV.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierCSV.png")));
//		toolBar.add(btnFichierCSV);
		
//		// Pour l'instant je cache ce bouton car il n'est pas utile.
//		JButton btnVerificationCSVavecFichierAnalyse = toolBar.add( actVerifCSV );
//		btnVerificationCSVavecFichierAnalyse.setVisible(false);
//		btnVerificationCSVavecFichierAnalyse.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfoXML.png")));
//		btnVerificationCSVavecFichierAnalyse.setHideActionText(true);
//		toolBar.add(btnVerificationCSVavecFichierAnalyse);
		
		
//		JButton btnFichierCSV_delete = toolBar.add(actDeleteListeEtudiantCSV);
//		btnFichierCSV_delete.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierCSV_delete.png")));
//		btnFichierCSV_delete.setHideActionText(true);
		
		
		
		JButton btnInfoListeEtudiant = toolBar.add(actAfficheListeEtudiant);
		btnInfoListeEtudiant.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfo.png")));
		btnInfoListeEtudiant.setHideActionText(true);
		toolBar.add(btnInfoListeEtudiant);
		
		
//		JButton btnFichierCSV_modifier = toolBar.add(actModificationListeEtudiantCSV);
//		btnFichierCSV_modifier.setIcon(new ImageIcon(evaluate.class.getResource("/resources/fichier_csv_studen_modif.png")));
//		btnFichierCSV_modifier.setHideActionText(true);
		
		toolBar.addSeparator();
		
		JButton btnSelectFolder = toolBar.add(actSelectFolder); 
		btnSelectFolder.setIcon(new ImageIcon(evaluate.class.getResource("/resources/open.png")));
		btnSelectFolder.setHideActionText(true);
		toolBar.add(btnSelectFolder);
		
		btnEvaluerLesFichiers.setIcon(new ImageIcon(evaluate.class.getResource("/resources/evaluate.png")));
		toolBar.add(btnEvaluerLesFichiers);
		
		toolBar.addSeparator();
		
		JButton btnAbout = toolBar.add(new actAbout());
		btnAbout.setIcon(new ImageIcon(evaluate.class.getResource("/resources/apropos.png")));
		if(commandes.newVersion) btnAbout.setIcon(new ImageIcon(evaluate.class.getResource("/resources/apropos_new.png")));
		btnAbout.setHideActionText(true);
		toolBar.add(btnAbout);
		
		JButton btnTutoriels = toolBar.add(new actDocumentation());
		btnTutoriels.setIcon(new ImageIcon(evaluate.class.getResource("/resources/documentation.png")));
		toolBar.add(btnTutoriels);
		
		toolBar.addSeparator();
		
		JButton btnExit = toolBar.add(new actExit());
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnExit.setIcon(new ImageIcon(evaluate.class.getResource("/resources/exit.png")));
		btnExit.setHideActionText(true);
		toolBar.add(btnExit);
		
		
	}
	
	
	/**
	 * Raffraichissement des informationss.</br>
	 * Activation des chckBoxs.</br>
	 */
	private static void refreshLabel() {
		if(!commandes.fichierAnalyseValide) {
			System.out.println( "Erreur du fichier d'analyse" );
			if(!verificationFichierAnalyse_node_commandesSujet.messageErreur.toString().isEmpty()) {
				txtpnmessages.setText(verificationFichierAnalyse_node_commandesSujet.messageErreur.toString());
			}
			chckbxfichiersEtudiants.setEnabled(false);
			chckbxZipfeedback.setEnabled(false);
			chckbxnoFeedback.setEnabled(false);
			chckbxNoNote.setEnabled(false);
			chckCSVNotes.setEnabled(false);
			chckbxVerif.setEnabled(false);
			chckbxNoDetail.setEnabled(false);
			chckPasDeProgression.setEnabled(false);
		}else {
			chckbxfichiersEtudiants.setSelected(commandes.fichierStudentMoodle);
			chckbxZipfeedback.setSelected(commandes.zipfeedback);
			chckbxnoFeedback.setSelected(commandes.sansFeeback);
			chckCSVNotes.setSelected(commandes.ecritNoteCSV);
			chckbxNoNote.setSelected(commandes.noNote);
			chckbxVerif.setSelected(commandes.verifHisto2);
			chckbxNoDetail.setSelected(commandes.noDetail);
			chckPasDeProgression.setSelected(commandes.noAfficheProgression);
			chckbxfichiersEtudiants.setEnabled(true);
			chckbxZipfeedback.setEnabled(true);
			chckbxnoFeedback.setEnabled(true);
			chckbxNoNote.setEnabled(true);
			chckCSVNotes.setEnabled(true);
			chckbxVerif.setEnabled(true);
			chckbxNoDetail.setEnabled(true);
			chckPasDeProgression.setEnabled(true);
			
			if(commandes.nodeCSV!=null) {
				if(commandes.nodeCSV.getAttributs().get("nameListStudent")==null) {
					commandes.nodeCSV.getAttributs().put("nameListStudent","?");
					commandes.nodeCSV.getAttributs().put("year", "?");
					lblListe.setText("<html><b>Liste ???</b></html>");
				}else {
					lblListe.setText("<html><b>"+commandes.nodeCSV.getAttributs().get("nameListStudent")+"</b></html>");
				}
			}else {
				lblListe.setText("<html><b>Liste ???</b></html>");
			}
			
			txtpnmessages.afficheChargementFichierAnalyse();
		}
		
		String  nameEvaluation = commandes.NameEvaluationCharger;
		if(nameEvaluation.length()>44) nameEvaluation = nameEvaluation.substring(0, 44) + "<br>" + nameEvaluation.substring(44, nameEvaluation.length());
		
		String nameDossierAnalyse = commandes.path.substring(commandes.path.lastIndexOf("\\")+1,commandes.path.length());
		if(nameDossierAnalyse.length()>44) nameDossierAnalyse = nameDossierAnalyse.substring(0, 44) + "<br>" + nameDossierAnalyse.substring(44, nameDossierAnalyse.length());
		
		String nameFichierAnalyse = commandes.analysis_filename;
		if(nameFichierAnalyse.length()>44) nameFichierAnalyse = nameFichierAnalyse.substring(0, 44) + "<br>" + nameFichierAnalyse.substring(44, nameFichierAnalyse.length());
		
		if(commandes.NameEvaluationCharger!=null) lblNameEvaluation.setText("<html>Évalution :<br><b>  "+ nameEvaluation +"</b></html>");
		if(commandes.path!=null) lblPath.setText("<html><p>Dossier de l'analyse :<br><b>  " + nameDossierAnalyse + "</b></p><hr></html>");
		if(commandes.analysis_filename!=null)  lblFileAnalyse.setText("<html>Fichier de l'analyse :<br><b>  " + nameFichierAnalyse + "</b></html>");
		
	}
	
	/**
	 * Getter du texteField txtmessages.</br>
	 * @return
	 */
	public static afficheText getTxtpnmessages() {
		return txtpnmessages;
	}

	/**
	 * Setter du texteField txtmessages.</br>
	 * @param txtpnmessages
	 */
	public static void setTxtpnmessages(afficheText txtpnmessages) {
		evaluate.txtpnmessages = txtpnmessages;
	}


	/**
	 * 
	 * Evaluer l'ensemble des fichiers des étudiants.</br>
	 */
	private AbstractAction actEvaluate = new AbstractAction() {  
		
				private static final long serialVersionUID = 1L;
		
				{
					putValue(Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/evaluate.png")));
					putValue( Action.NAME, "Evaluer les fichiers" );
			        putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/evaluatemini.png")) );
			        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_E );
			        putValue( Action.SHORT_DESCRIPTION, "Evaluer les fichiers (CTRL+E)" );
			        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.CTRL_DOWN_MASK) ); 
			       }
	
				@Override
				public void actionPerformed(ActionEvent e) {
					if(commandes.fichierAnalyseValide) {
						Thread t2 = new Thread(new evaluerLesFichiersEtudiants(txtpnmessages));
						t2.start();
					}
				}
	};
	
	
		 /**
	    * Ouvre et affiche un fichier d'analyse au format XML.</br>
	    */
	   @SuppressWarnings("unused")
	   private AbstractAction actOpen = new AbstractAction() {  
	
		private static final long serialVersionUID = 1L;
	
		{
			putValue(LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyse.png")));
			putValue( Action.NAME, "Ouvrir un nouveau fichier d'analyse" );
	        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/fichierAnalysemini.png")) );
	        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_O );
	        putValue( Action.SHORT_DESCRIPTION, "Ouvrir un nouveau fichier d'analyse (CTRL+O)" );
	        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK) ); 
	       }
	       
	       @Override
	       public void actionPerformed( ActionEvent e ) {
	    	   new ChargeFichierXML();
	    	   refreshLabel();
	       }
	   };
	   
	   
		 /**
	    * Sélectionne le dossier courant contenant les fichiers des étudiants
	    */
	   private AbstractAction actSelectFolder = new AbstractAction() {  

		private static final long serialVersionUID = 1L;

		{
			putValue(LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/open.png")));
			putValue( Action.NAME, "Dossier d'analyse" );
	        putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/openmini.png")) );
	        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_U );
	        putValue( Action.SHORT_DESCRIPTION, "Dossier d'analyse (CTRL+U)" );
	        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_U, InputEvent.CTRL_DOWN_MASK) ); 
	       }
	       
	       @Override
	       public void actionPerformed( ActionEvent e ) {
	    	   JFileChooser chooser = new JFileChooser();
				
			    chooser.setCurrentDirectory(new java.io.File(commandes.path));
			    chooser.setDialogTitle("Sélectionner le dossier contenant les fichiers des étudiants.");
			    chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
			    chooser.setAcceptAllFileFilterUsed(false);

			    if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			      commandes.path = chooser.getSelectedFile().getAbsolutePath();
			    } else {
			      System.out.println("No Selection ");
			    }
				
			    refreshLabel();
	       }
	   };
	   
	    
	    /**
	    * Verification de l'historique.</br>
	    */
	   private AbstractAction actVerifHistorique = new AbstractAction() {  

			private static final long serialVersionUID = 1L;
			{
				putValue(Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/verifhistorique.png")));
				putValue( Action.NAME, "Evaluer l'historique des modification" );
		        putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/verifhistoriquemini.png")));
		        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_H );
		        putValue( Action.SHORT_DESCRIPTION, "Evaluer l'historique des modification (CTRL+H)" );
		        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_H, InputEvent.CTRL_DOWN_MASK) ); 
		       }
			 @Override
		       public void actionPerformed( ActionEvent e ) {
				 commandes.verifHisto = true;
				 commandes.analyse = false;
				 if(!commandes.path.isEmpty()) {
					 Thread t2 = new Thread(new evaluerLesFichiersEtudiants(txtpnmessages));
					t2.start();
					
//					meptl.analyseVerifieHistoriqueLesFichiersEtudiantsEtExportNoteCSV(fenetres.evaluate.getTxtpnmessages());
					txtpnmessages.setContentType("text/plain");
					txtpnmessages.setText(commandes.message.toString());
				 }else {
					 txtpnmessages.setContentType("text/html");
					 txtpnmessages.setText("<html><h1>*** Veuillez sélectionner un dossier d'analyse. ***</h1></html>");
				 }
				 commandes.verifHisto = false;
		       }
		   };
	
	   
	   
//	   /**
//	    * 
//	    */
//	   private AbstractAction actVerifCSV = new AbstractAction() {  
//
//			private static final long serialVersionUID = 1L;
//			{
//				putValue(Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfoXML.png")));
//				putValue( Action.NAME, "Vérification des champs du CSV" );
//		        putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfoXMLmini.png")) );
//		        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_U );
//		        putValue( Action.SHORT_DESCRIPTION, "Vérification des champs du CSV (CTRL+B)" );
//		        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_U, InputEvent.CTRL_DOWN_MASK) ); 
//		       }
//			 @Override
//		       public void actionPerformed( ActionEvent e ) {
//			
//				 if(commandes.fichierAnalyseValide) {
//					 if(commandes.fourniCSV) {
//						 node settingCSV = commandes.sujet.retourneFirstEnfantsByName("import_moodle");
//						 if(settingCSV.isHasAttributs()) {
//							 String email ="inconnu";
//							 String name = "inconnu";
//							 String firstname = "inconnu";
//							 String id = "inconnu";
//							 txtpnmessages.setContentType("text/html");
//							 boolean avertissement = false;
//							 if(settingCSV.getAttributs().get("email")!=null) {
//								email =  settingCSV.getAttributs().get("email");
//							 }
//							 if(settingCSV.getAttributs().get("name")!=null) {
//								name =  settingCSV.getAttributs().get("name");
//							 }
//							 if(settingCSV.getAttributs().get("firstname")!=null) {
//								 firstname =  settingCSV.getAttributs().get("firstname");
//							 }
//							 if(settingCSV.getAttributs().get("id")!=null) {
//								 id =  settingCSV.getAttributs().get("id");
//							 }
//							 if(commandes.nodeCSV.getNodes().get(0).getAttributs().get(firstname)==null) {
//								 txtpnmessages.setText("<html><h1>*** AVERTISSEMENT - Il n'y a pas le champ " + firstname + " dans le fichier CSV. ***</h1></html>");
//								 avertissement=true;
//							 }
//							 if(commandes.nodeCSV.getNodes().get(0).getAttributs().get(name)==null) {
//								 txtpnmessages.setText("<html><h1>*** AVERTISSEMENT - Il n'y a pas le champ " + name + " dans le fichier CSV. ***</h1></html>");
//								 avertissement=true;
//							 }
//							 if(commandes.nodeCSV.getNodes().get(0).getAttributs().get(id)==null) {
//								 txtpnmessages.setText("<html><h1>*** AVERTISSEMENT - Il n'y a pas le champ " + id + " dans le fichier CSV. ***</h1></html>");
//								 avertissement=true;
//							 }
//							 if(commandes.nodeCSV.getNodes().get(0).getAttributs().get(email)==null) {
//								 txtpnmessages.setText("<html><h1>*** AVERTISSEMENT - Il n'y a pas le champ " + email + " dans le fichier CSV. ***</h1></html>");
//								 avertissement=true;
//							 }
//							 if(!avertissement) {
//								 txtpnmessages.setText("<html><h1>*** Le fichier CSV contenant la liste des étudiants peut être utilisé avec les paramètres du fichier d'analyse ***</h1></html>");
//							 }
//						 }else {
//							 txtpnmessages.setText("<html><h1>*** Le fichier CSV contenant la liste des étudiants est vide ***</h1></html>");
//						 } 
//					 }else {
//						txtpnmessages.setText("<html><h1>*** Veuillez charger un fichier CSV contenant la liste des étudiants ***</h1></html>");
//						new msgBox("Le fichier CSV contenant la liste des étudiants n'est pas chargé.",true,false,"Avertissement");
//					 }
//				 }else {
//					txtpnmessages.setText("<html><h1>*** Veuillez charger une évaluation ***</h1></html>");
//					new msgBox("Le fichier d'analyse n'est pas valide.",true,false,"Avertissement");
//				 }
//		       }
//		   };
	   

	   /**
	    * Information sur le fichier d'analyse.</br>  
	    */
	   private AbstractAction actAboutFichierAnalyse = new AbstractAction() {  

			private static final long serialVersionUID = 1L;

			{
		           putValue( Action.NAME, "Informations du fichier d'analyse" );
		           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseInfo2mini.png")));
		           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_K );
		           putValue( Action.SHORT_DESCRIPTION, "Informations du fichier d'analyse (CTRL+K)" );
		           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_K, InputEvent.CTRL_DOWN_MASK) ); 
		       }
		       
		       @Override public void actionPerformed( ActionEvent e ) {
		       	if(commandes.fichierAnalyseValide) {
		       		txtpnmessages.afficheChargementFichierAnalyse();
		       	}else {
		       		txtpnmessages.setText(baliseStyle.balise() + "<hr class=\"city\"><h1>*** Veuillez charger une évaluation ***</h1><hr>");
		       	}

		       }
		   };
	
	   
			   
		   /**
		    * 
		    */
		   
		@SuppressWarnings("unused")
		private AbstractAction actSavePreference = new AbstractAction() {  
	
			private static final long serialVersionUID = 1L;
	
			{
		           putValue( Action.NAME, "Enregistrer prefrences" );
		           putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/savepreferencemini.png")) );
		           putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/savepreference.png")) );
		           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_W );
		           putValue( Action.SHORT_DESCRIPTION, "Enregistrer prefrences" );
		           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_W, KeyEvent.ALT_DOWN_MASK) ); 
		       }
		       
		       @Override public void actionPerformed( ActionEvent e ) {
		       	if(commandes.fichierAnalyseValide) {
		       		
		       	}else {
		       		JOptionPane.showMessageDialog(null, "Charger un fichier Writer (.odt) ou un fichier d'évaluaton (.xml).");
		       	}
		           System.out.println( "Configuration" );
		       }
		   };
	   
	   /**
	    
	    * Affiche le code XMl du fichier d'analyse
	    */
	   private AbstractAction actCodeFichierAnalyse = new AbstractAction() {  

		private static final long serialVersionUID = 1L;

		{
	           putValue( Action.NAME, "Affiche le code XML" );
	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseInfomini.png")) );
	           putValue( Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseInfo.png")) );
	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_J );
	           putValue( Action.SHORT_DESCRIPTION, "Affiche le code XML (CTRL+J)" );
	           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_J, InputEvent.CTRL_DOWN_MASK) ); 
	       }
	       
	       @Override public void actionPerformed( ActionEvent e ) {
	    	   txtpnmessages.setContentType("text/plain");
				if(commandes.fichierAnalyseValide) {
					txtpnmessages.setText(Run.ecritureNode(commandes.sujet, 0).toString());
				}else {
					txtpnmessages.setText("*** Veuillez charger une évaluation ***");
				}
				System.out.println( "Affiche le code XML du fichier d'analyse." );
	       }
	   };
	   
	   
	   /**
	    * Affiche le code XMl du fichier d'analyse
	    */
	   private AbstractAction actModifierFichierAnalyse = new AbstractAction() {  

		private static final long serialVersionUID = 1L;

		{
	           putValue( Action.NAME, "Modifier le fichier d'analyse" );
	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseModifmini.png")) );
	           putValue(Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierAnalyseModif.png")));
	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_M );
	           putValue( Action.SHORT_DESCRIPTION, "Modifier le fichier d'analyse (CTRL+M)" );
	           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_M, InputEvent.CTRL_DOWN_MASK) ); 
	       }
	       
	       @Override public void actionPerformed( ActionEvent e ) {
				create.getInstance();
				evaluate.getInstance().dispose();
				evaluate.isDispose=true;
	       }
	   };
	   
	   
//	   /**
//	    * Charge la liste des étudiants à partir d'un fichier CSV<br>
//	    * Et le converti sous la forme d'un node (pour fichier XML).
//	    */
//	   private AbstractAction actChargeListeEtudiantCSV = new AbstractAction() {  
//
//		private static final long serialVersionUID = 1L;
//
//		{
//	           putValue( Action.NAME, "Ajoute une liste ou des étudiants à une liste" );
//	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierCSVmini.png")) );
//	           putValue( Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierCSV.png")) );
//	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_L );
//	           putValue( Action.SHORT_DESCRIPTION, "Ajoute une liste ou des étudiants à une liste (CTRL+L)" );
//	           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK) ); 
//	       }
//	       
//	       @Override public void actionPerformed( ActionEvent e ) {
//	    	   
//				int nbrStudent = 0;
//			      if(commandes.nodeCSV==null) {
//			    	  commandes.nodeCSV = new node("fileCSV");
//			    	  nbrStudent=0;
//			      }else {
//			    	  if(commandes.nodeCSV.getNomElt()==null) commandes.nodeCSV.setNomElt("fileCSV");
//			    	  if(commandes.nodeCSV.getNomElt().isBlank()) commandes.nodeCSV.setNomElt("fileCSV");
//			    	  nbrStudent = commandes.nodeCSV.getNbrEnfants();
//			      }
//			      
//			      // Chargement du fichier CSV
//		    	  String nameListStudent =  CustomInputDialogListeEtudiant.showCustominputDialog();
//		    	  
//		    	  if(nameListStudent.equals("Code_Annule")) return;
//			      
//			      if(commandes.nodeCSV.getNbrEnfants()==nbrStudent) {
//			    	  txtpnmessages.setContentType("text/html");
//			    	  txtpnmessages.setText("<html><h1>*** Aucun nouveau étudiant a été ajouté à la liste "+ nameListStudent +"***</h1>"
//			    	  		+ "<p>Le nombre d'étudiant dans la liste est de "+ String.valueOf(nbrStudent) +"</p></html>");
//			      }else {
//			    	  if(commandes.fourniCSV) {
//							txtpnmessages.setContentType("text/html");
//							txtpnmessages.setText(baliseStyle.balise() + meptl.afficheNodeCSV().toString());
//							System.out.println( "Affiche la liste des étudiants déjà en mémoire." );
//					}else {
//						txtpnmessages.setContentType("text/html");
//						  txtpnmessages.setText("<html><h1>*** Veuillez sélectionner un fichier CSV contenant la liste des étudiants. ***</h1></html>");
//					}
//			      }
//			      System.out.println( "Charge la liste des étudiants." );
//
//			    
//				if(commandes.fourniCSV) {
//					if(commandes.nodeCSV.getAttributs().get("nameListStudent")==null) {
//						commandes.nodeCSV.getAttributs().put("nameListStudent","?");
//						commandes.nodeCSV.getAttributs().put("year", "?");
//					}
//					lblListe.setBackground(new Color(40,180,40));
//					lblListe.setText("Liste des étudiants : " + commandes.nodeCSV.getAttributs().get("nameListStudent"));
//					lblListe.setOpaque(true);
//				}else {
//					lblListe.setOpaque(false);
//					lblListe.setText("Pas de liste des étudiants");
//				}
//	       }
//	   };
	   
	   
	   
//	   /**
//	    * Supprime la liste des étudiants sous la forme d'un fichier XML.
//	    */
//	   private AbstractAction actDeleteListeEtudiantCSV = new AbstractAction() {  
//
//		private static final long serialVersionUID = 1L;
//
//		{
//	           putValue( Action.NAME, "Supprime la liste des étudiants" );
//	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierCSV_deletemini.png")) );
//	           putValue( Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierCSV_delete.png")) );
//	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_L );
//	           putValue( Action.SHORT_DESCRIPTION, "Supprime la liste des étudiants" );
//	       }
//	       
//	       @Override public void actionPerformed( ActionEvent e ) {
//
//	    	   if(JOptionPane.showConfirmDialog(null,"Voulez-vous supprimer la liste des étudiant ?", "Supprimer", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION) {
//			      commandes.nodeCSV = meptl.supprimeFichierCSV();    
//			      commandes.fourniCSV=false;
//			      txtpnmessages.setContentType("text/html");
//			      txtpnmessages.setText("<html><h1>***Suppression de la liste des étudiants ***</h1></html>");
//			      System.out.println( "Suppression de la liste des étudiants." );
//			      lblListe.setOpaque(false);
//			      lblListe.setText("Pas de liste des étudiants");
//	    	   }
//    	   
//	       }
//	   };
  
	   
//	   /**
//	    * Supprime la liste des étudiants sous la forme d'un fichier XML.
//	    */
//	   private AbstractAction actModificationListeEtudiantCSV = new AbstractAction() {  
//
//		private static final long serialVersionUID = 1L;
//
//		{
//	           putValue( Action.NAME, "Modification de la liste des étudiants" );
//	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichier_csv_studen_modifmini.png")) );
//	           putValue( Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichier_csv_studen_modif.png")) );
//	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_L );
//	           putValue( Action.SHORT_DESCRIPTION, "Modification de la liste des étudiants" );
//	       }
//	       
//	       @Override public void actionPerformed( ActionEvent e ) {
//
//	    	   txtpnmessages.setContentType("text/html");
//	    	   if(commandes.fourniCSV) {
//	    		   node nodImportCSV = commandes.sujet.retourneFirstEnfantsByName("import_moodle");
//	    		   String name = nodImportCSV.getAttributs().get("name");
//	    		   String email = nodImportCSV.getAttributs().get("email");
//	    		   String firstname = nodImportCSV.getAttributs().get("firstname");
//	    		   String id = nodImportCSV.getAttributs().get("id");
//	    				  
//	    		   String numStudent = JOptionPane.showInputDialog("<html><p>Quel est le numéro de l'étudiant ?</p></html>");
//	    		   node nodeStudent = commandes.nodeCSV.retourneFirstNodeByNameAndAttributValueExactStrict("student", id, numStudent);
//	    		   
//	    		   if(nodeStudent!=null) {
//		    		   txtpnmessages.setText("<html><h1>Etudiant trouvé</h1><hr><p>Nom : "+ nodeStudent.getAttributs().get(name) +"</p>"
//		    		   		+ "<p>Prenom : "+nodeStudent.getAttributs().get(firstname)+"</p>"
//		    		   				+ "<p>Email : " + nodeStudent.getAttributs().get(email) +"</p>"
//		    		   						+ "<p>Numéro étudiant : "+ nodeStudent.getAttributs().get(id) +"</p></html>");
//		    		   
//		    		   new modifStudent(nodeStudent, nodImportCSV).setVisible(true);
//		    		   
//		    		   System.out.println( "etudiant trouvé." );
//	    		   }else {
//	    			   txtpnmessages.setText("<html><h1>*** L'étudiant n'a pas été trouvé. ***</html>");
//	    		   }
//	    	   }else {
//	    		   txtpnmessages.setText("<html><h1>*** Veuillez charger une liste d'étudiant à partir d'un fichier au format CSV. ***</html>");
//	    	   }
//	       }
//	       
//	   };
  
	   
	   
	   /**
	    * Affiche le code XMl du fichier d'analyse
	    */
	   private AbstractAction actAfficheListeEtudiant = new AbstractAction() {  

		private static final long serialVersionUID = 1L;

		{
	           putValue( Action.NAME, "Affiche la liste des étudiants" );
	           putValue( Action.SMALL_ICON, new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfomini.png")) );
	           putValue( Action.LARGE_ICON_KEY, new ImageIcon(evaluate.class.getResource("/resources/fichierCSVInfo.png")) );
	           putValue( Action.MNEMONIC_KEY, KeyEvent.VK_L );
	           putValue( Action.SHORT_DESCRIPTION, "Affiche la liste des étudiants (ALT+L)" );
	           putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.ALT_DOWN_MASK) ); 
	       }
	       
	       @Override public void actionPerformed( ActionEvent e ) {
				if(commandes.nodeCSV!=null) {
					if(commandes.nodeCSV.getAttributs().get("nameListStudent")!=null) {
						txtpnmessages.setContentType("text/html");
						txtpnmessages.setText(baliseStyle.balise() + meptl.afficheNodeCSV().toString());
					}else {
						txtpnmessages.setContentType("text/html");
						txtpnmessages.setText("<html><h1>*** Veuillez sélectionner une liste d'étudiants dans la base. ***</h1></html>");
					}	
				}else {
						txtpnmessages.setContentType("text/html");
						txtpnmessages.setText("<html><h1>*** Veuillez sélectionner une liste d'étudiants dans la base. ***</h1></html>");
				}
	       }
	   };
	   
	  
}






