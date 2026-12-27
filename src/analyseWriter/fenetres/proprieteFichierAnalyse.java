package analyseWriter.fenetres;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import analyseWriter.MEPTL.commandes;
import analyseWriter.MEPTL.meptl;
import analyseWriter.calcul.calculNotesProgression;
import analyseWriter.calcul.formatDateWriter;
import net.miginfocom.swing.MigLayout;

public final class proprieteFichierAnalyse extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFieldTitre;
	private JTextField textFieldAuteur;
	private JTextField textFieldMetaSujet;
	private JTextField textFieldNoteFrom;
	private JTextField textFieldProgression;
	private JTextField textFieldDateCreation;
	private JTextArea textAreaCommentaire;
	private JComboBox<String> comboBoxPresenceMetaSujet;
	private JComboBox<String> comboBoxBaremeABC;
	private JComboBox<String> comboBoxhistoriquePresent;
	private JComboBox<String> comboBoxcontrole_Initial_Creator;
	private JComboBox<String> comboBoxcontroleDateCreation;
	private JComboBox<String> comboBoxcontrole_modificationDateMini;
	private JComboBox<String> comboBoxModele;
	private JComboBox<String> comboBoxPremierAuteurIdentiqueMoodle;
	private JComboBox<String> comboBoxVerifAuteurMaximum;
	private JLabel lblNewLabel_8;
	private JLabel lblNewLabel_9;
	private JTextField textFieldInitial_Creator;
	private JLabel lblNewLabel_10;
	private JLabel lblNewLabel_11;
	private JTextField textFieldlink_help;
	private JLabel lblNewLabel_12;
	private JTextField textFieldlink_sujet;
	private JButton btnAideTitre;
	private JButton btnAideAuteur;
	private JButton btnAideMetaSujet;
	private JButton btnAidePresenceMetaSujet;
	private JButton btnAideBaremeABC;
	private JButton btnAideNoteFrom;
	private JButton btnAideProgression;
	private JButton btnAideHistoriquePresent;
	private JButton btnAideDateCreation;
	private JButton btnAideControleDateCreation;
	private JButton btnAideInitial_Creator;
	private JButton btnAidecontrole_Initial_Creator;
	private JButton btnAidecontrole_URLAide;
	private JButton btnAidecontrole_dateModificationMini;
	private JButton  btnAidecontrole_URLSujet;
	private JButton  btnAidecontrole_Commentaire;
	private JButton btnVoirBaremeABC;
	private JButton btnVoirBaremeNumeric;
	private static proprieteFichierAnalyse instance;
	private JLabel lblNewLabel_13;
	private JLabel lblNewLabel_14;
	private JTextField textField_dateModificationMini;
	private JLabel lblNewLabel_15;
	private JLabel lblNewLabel_16;
	private JLabel lblNewLabel_17;
	private JLabel lblNewLabel_18;
	private JLabel lblNewLabel_19;
	private JLabel lblNewLabel_21;
	private JButton btnAideModele;
	private JLabel lblNewLabel_22;
	private JButton btnAidePremierAuteurIdentiqueMoodle;
	private JLabel lblNewLabel_23;
	private JTextField textFieldNombreMaximumAuteur;
	private JLabel lblNewLabel_24;
	private JButton btnVerifAuteurMaximum;
	private JButton btnAideNombreAuteurMaximum;




	/**
	 * Create the frame.
	 */
	public proprieteFichierAnalyse() {

		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		setTitle("Propriétés du fichier d'analyse - " + commandes.version + " " + commandes.branch);
		setIconImage(img.getImage());

		setBounds(0, 0, 1220, 792);

		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
		
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new MigLayout("", "[180px:180px][260px,grow][10,grow 20][2px:12px:24px][320px][200px][10,grow 20]", "[18px][18px][18px][15px:20px][18px][18px][64px:64px:100px][50px:50px][18px][50px:50px][40px:40px][][][46px:46px][30px:30px][18px:18px][18px][][][][]"));

		
		lblNewLabel_17 = new JLabel("INFORMATIONS");
		lblNewLabel_17.setForeground(new Color(0, 0, 255));
		lblNewLabel_17.setFont(new Font("Tahoma", Font.BOLD, 16));
		contentPane.add(lblNewLabel_17, "cell 0 0,alignx left,aligny bottom");
		
		lblNewLabel_16 = new JLabel("<html>VERIFICATIONS FICHIER TRANSMIS</html>");
		lblNewLabel_16.setForeground(new Color(255, 0, 0));
		lblNewLabel_16.setFont(new Font("Tahoma", Font.BOLD, 16));
		contentPane.add(lblNewLabel_16, "cell 4 0 2 1,alignx left,aligny bottom");
		btnAideMetaSujet = new JButton("");
		btnAideMetaSujet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>La propriété personnalisé Sujet apparaît dans les feedbacks.<br>"
						+ "Elle est placée sous la note des étudiants.<br>"
						+ "Si la donnée personnalisé Sujet dans les fichiers des étudiants est présente,<br>"
						+ "alors il peut y avoir comparaison avec cet valeur (voir la valeur logique suivante).</html>");
			}
		});
		
		JLabel lblNewLabel = new JLabel("Titre de l'exercice");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(lblNewLabel, "cell 0 1,alignx left,aligny center");
		
		textFieldTitre = new JTextField();
		textFieldTitre.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textFieldTitre, "cell 1 1,grow");
		textFieldTitre.setColumns(10);
		
		btnAideTitre = new JButton("");
		btnAideTitre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Le titre de l'exercice apparaît<br>dans les feedbacks des étudiants.</html>");
			}
		});
		btnAideTitre.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideTitre, "cell 2 1,aligny top");
		
		JLabel lblNewLabel_2 = new JLabel("<html>La propriété <b>Sujet</b> dans le fichier transmis.</html>");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_2, "cell 4 1,alignx left,aligny top");
		
		// Meta
		textFieldMetaSujet = new JTextField();
		textFieldMetaSujet.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textFieldMetaSujet, "cell 5 1,grow");
		textFieldMetaSujet.setColumns(10);
		btnAideMetaSujet.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideMetaSujet, "cell 6 1,aligny top");

		
		JLabel lblNewLabel_1 = new JLabel("Auteur");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_1, "cell 0 2,alignx left,aligny center");
		
		textFieldAuteur = new JTextField();
		textFieldAuteur.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textFieldAuteur, "cell 1 2,grow");
		textFieldAuteur.setColumns(10);
		
		btnAideAuteur = new JButton("");
		btnAideAuteur.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>L'auteur de l'exercice apparaît<br>dans les feedbacks des étudiants.</html>");
			}
		});
		btnAideAuteur.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideAuteur, "cell 2 2,aligny top");
		
		
		JLabel lblNewLabel_3 = new JLabel("<HTML><p>La présence de la propriété personnalisée <b>Sujet</b> est obligatoire dans les fichiers des étudiants.</p></HTML>" );
		lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_3, "cell 4 2,alignx left,aligny top");		
		comboBoxPresenceMetaSujet = new JComboBox<String>();
		comboBoxPresenceMetaSujet.setFont(new Font("Tahoma", Font.BOLD, 12));
		comboBoxPresenceMetaSujet.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		contentPane.add(comboBoxPresenceMetaSujet, "cell 5 2,growx,aligny top");
		
		btnAidePresenceMetaSujet = new JButton("");
		btnAidePresenceMetaSujet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si la donnée personnalisé Sujet dans les fichiers des étudiants ne correspond pas,<br>"
						+ "à la valeur au-dessus alors le fichier n'est pas le fichier du sujet.<br>"
						+ "La note de l'étudiant sera nulle."
						+ "<br><br>L'étudiant doit utiliser le fichier remis par l'enseignant.<br>"
						+ "Cette technique peut être utilisée durant les contrôles.<br></html>");
			}
		});
		btnAidePresenceMetaSujet.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidePresenceMetaSujet, "cell 6 2,aligny top");

		lblNewLabel_11 = new JLabel("Lien URL de l'aide");
		lblNewLabel_11.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_11, "cell 0 4,alignx left");
		
				textFieldlink_help = new JTextField();
				textFieldlink_help.setFont(new Font("Tahoma", Font.PLAIN, 12));
				contentPane.add(textFieldlink_help, "cell 1 4,grow");
				textFieldlink_help.setColumns(10);
		btnAidecontrole_URLAide = new JButton("");
		btnAidecontrole_URLAide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si vous indiquez une URL alors elle apparaîtra dans"
						+ "le feedback des étudiants.<html>");
			}
		});
		btnAidecontrole_URLAide.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidecontrole_URLAide, "cell 2 4,aligny top");
		
		
		JLabel lblNewLabel_7 = new JLabel("<html><b>La date de création</b> du fichier transmis aux étudiants.</html>");
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_7, "cell 4 4,alignx left,aligny top");
		
		textFieldDateCreation = new JTextField();
		textFieldDateCreation.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textFieldDateCreation, "cell 5 4,grow");
		textFieldDateCreation.setColumns(10);
		
		btnAideDateCreation = new JButton("");
		btnAideDateCreation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Ne modifier pas cette date.<br>"
						+ "Sauf, si vous avez remis aux étudiants un nouveau fichier.</html>");
			}
		});
		btnAideDateCreation.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideDateCreation, "cell 6 4,aligny top");
		
		// URL Aide
		lblNewLabel_12 = new JLabel("Lien URL du sujet");
		lblNewLabel_12.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_12, "cell 0 5,alignx left");
		
				
						
				// URL Sujet Ligne 13
				textFieldlink_sujet = new JTextField();
				contentPane.add(textFieldlink_sujet, "cell 1 5,grow");
				textFieldlink_sujet.setColumns(10);
		btnAidecontrole_URLSujet = new JButton("");
		btnAidecontrole_URLSujet.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si vous indiquez une URL alors elle apparaîtra dans"
						+ "le feedback des étudiants.<html>");
			}
		});
		btnAidecontrole_URLSujet.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidecontrole_URLSujet, "cell 2 5,aligny top");
		
		lblNewLabel_8 = new JLabel("<html><b>La date de création</b> dans les fichers des étudiants doit être le même que celui du fichier transmis.</html>");
		lblNewLabel_8.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_8, "cell 4 5,alignx left,aligny top");
		
		comboBoxcontroleDateCreation = new JComboBox<String>();
		comboBoxcontroleDateCreation.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxcontroleDateCreation.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(comboBoxcontroleDateCreation, "cell 5 5,growx,aligny top");
		
		btnAideControleDateCreation = new JButton("");
		btnAideControleDateCreation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si VRAI alors la date de création du fichier de l'étudiant doit être identique à celle-ci.<br>"
						+ "Si ce n'est pas le cas alors l'étudiant aura une note nulle.<br><br>"
						+ "L'étudiant doit utiliser le fichier remis par l'enseignant.<br><br>"
						+ "Cette technique peut être utilisée durant les contrôles.<br>"
						+ "Elle permettra de rechercher les fichiers réïnitialisés pour effacer l'historique.</html>");
			}
		});
		btnAideControleDateCreation.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideControleDateCreation, "cell 6 5,aligny top");
		
		// Commentaire exercice Ligne 14
		lblNewLabel_13 = new JLabel("Commentaire sur l'exercice");
		lblNewLabel_13.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_13, "cell 0 6,alignx left");
		
				textAreaCommentaire = new JTextArea();
				textAreaCommentaire.setFont(new Font("Tahoma", Font.PLAIN, 12));
				contentPane.add(textAreaCommentaire, "cell 1 6,grow");
		btnAidecontrole_Commentaire = new JButton("");
		btnAidecontrole_Commentaire.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si vous tapez un commentaire, "
						+ "il apparaîtra dans les feedbacks des étudiants.<html>");
			}
		});
		btnAidecontrole_Commentaire.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidecontrole_Commentaire, "cell 2 6,aligny top");
		
		lblNewLabel_21 = new JLabel("<html><b>Interdire l'utilisation d'un modèle</b> pour créer le fichier. Protection contre les fraudes si le fichier est créé à partir d'un modèle (.ott) généré par un autre étudiant.</html>");
		lblNewLabel_21.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_21, "cell 4 6,alignx left,aligny top");
		
		comboBoxModele = new JComboBox<String>();
		comboBoxModele.setFont(new Font("Tahoma", Font.BOLD, 12));
		comboBoxModele.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxModele.setSelectedIndex(1);
		contentPane.add(comboBoxModele, "cell 5 6,growx,aligny top");
		
		btnAideModele = new JButton("");
		btnAideModele.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si VRAI alors rechercher la présence du node meta:template qui indique le modèle utilisé.<br>"
						+ "Si ce node est présent alors l'étudiant obtient une note nulle.</html>");
			}
		});
		btnAideModele.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideModele, "cell 6 6,aligny top");
		
		lblNewLabel_18 = new JLabel("NOTATIONS");
		lblNewLabel_18.setForeground(new Color(0, 128, 128));
		lblNewLabel_18.setFont(new Font("Tahoma", Font.BOLD, 16));
		contentPane.add(lblNewLabel_18, "cell 0 7,aligny bottom");
		
		lblNewLabel_22 = new JLabel("<html><b>Le premier auteur ou l'éditeur du fichier</b> doit être celui qui a remis le fichier sur Moodle</html>");
		lblNewLabel_22.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_22, "cell 4 7,alignx left,aligny top");
		
		comboBoxPremierAuteurIdentiqueMoodle = new JComboBox<String>();
		comboBoxPremierAuteurIdentiqueMoodle.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxPremierAuteurIdentiqueMoodle.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(comboBoxPremierAuteurIdentiqueMoodle, "cell 5 7,growx,aligny top");
		
		btnAidePremierAuteurIdentiqueMoodle = new JButton("");
		btnAidePremierAuteurIdentiqueMoodle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si VRAI alors le premier auteur du fichier doit être celui qui remet le fichier.<br>"
						+ "Si ce n'est pas le premier auteur qui remet le fichier alors la note est nulle.</html>");
			}
		});
		btnAidePremierAuteurIdentiqueMoodle.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidePremierAuteurIdentiqueMoodle, "cell 6 7,aligny top");
						
		JLabel lblNewLabel_4 = new JLabel("Barème alphabétique ABCDE");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_4, "cell 0 8,alignx left");
		
		comboBoxBaremeABC = new JComboBox<String>();
		comboBoxBaremeABC.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxBaremeABC.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(comboBoxBaremeABC, "cell 1 8,growx,aligny center");
		
		lblNewLabel_9 = new JLabel("<html><b>Premier auteur</b> du fichier qui a transmis le fichier aux étudiants.<br>(Le créateur du fichier)</html>");
		lblNewLabel_9.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_9, "cell 4 8,alignx left,aligny top");
		
		textFieldInitial_Creator = new JTextField();
		textFieldInitial_Creator.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textFieldInitial_Creator, "cell 5 8,grow");
		textFieldInitial_Creator.setColumns(10);
		
		btnAideInitial_Creator = new JButton("");
		btnAideInitial_Creator.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Le premier auteur du fichier (créateur).<br>"
						+ "Ne modifier pas, sauf si vous avez fourni un nouveau fichier aux étudiants avec un autre créateur.<html>");
			}
		});
		btnAideInitial_Creator.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideInitial_Creator, "cell 6 8,aligny top");
		
		JLabel lblNoteFrom = new JLabel("Barème");
		lblNoteFrom.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNoteFrom, "cell 0 9,alignx left");
		
		
		comboBoxBaremeABC.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
		        String resultat = (String) comboBoxBaremeABC.getSelectedItem();
		        if(resultat.equals("true")) {
		        	lblNoteFrom.setEnabled(false);
		        	textFieldNoteFrom.setEnabled(false);
		        	textFieldNoteFrom.setEditable(false);
		        }else {
		        	lblNoteFrom.setEnabled(true);
		        	textFieldNoteFrom.setEnabled(true);
		        	textFieldNoteFrom.setEditable(true);
		        }
			}
		});
						
				btnAideBaremeABC = new JButton("");
				btnAideBaremeABC.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						JOptionPane.showMessageDialog(null, "<html>Permet d'utiliser une notation alphabétique à 5 niveaux (de A à E).<br>"
								+ "Si le coefficient de progression est de 1 alors la largeur des intervalles est de 20%.");
					}
				});
				btnAideBaremeABC.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
				contentPane.add(btnAideBaremeABC, "flowx,cell 2 8,aligny top");

						textFieldNoteFrom = new JTextField();
				textFieldNoteFrom.setFont(new Font("Tahoma", Font.PLAIN, 12));
				contentPane.add(textFieldNoteFrom, "cell 1 9,grow");
				textFieldNoteFrom.setColumns(10);
				
				btnAideNoteFrom = new JButton("");
				btnAideNoteFrom.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						JOptionPane.showMessageDialog(null, "<html>La notation par défaut est numérique.<br>"
								+ "La note maximale est par défaut de 20 points.<br>"
								+ "La note maximale doit être une valeur supérieur strictement 0 point.<br><br>"
								+ "Si le coefficient de progression est de 1 alors un exercice à 50% correct<br>"
								+ "aura la note (maximale/2).");
					}
				});
				btnAideNoteFrom.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
				contentPane.add(btnAideNoteFrom, "flowx,cell 2 9,aligny top");
		if(!commandes.sujet.getContenu().isEmpty()) {
			if(commandes.sujet.getContenu().get(0)!=null) {
				String textCommentaire = commandes.sujet.getContenu().get(0).replace("-NewLine-", "\n");
				textAreaCommentaire.setText(textCommentaire);
			}
		}
				
						
						lblNewLabel_10 = new JLabel("<html><b>Le premier auteur</b> dans le fichier doit être le même le premier auteur du fichier remis par l'enseignant."
								+ "<br>L'auteur qui se trouve dans le champ ci-dessus.</html>");
						lblNewLabel_10.setFont(new Font("Tahoma", Font.PLAIN, 12));
						contentPane.add(lblNewLabel_10, "cell 4 9,alignx left,aligny top");
				
				comboBoxcontrole_Initial_Creator = new JComboBox<String>();
				comboBoxcontrole_Initial_Creator.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
				comboBoxcontrole_Initial_Creator.setFont(new Font("Tahoma", Font.BOLD, 12));
				contentPane.add(comboBoxcontrole_Initial_Creator, "cell 5 9,growx,aligny top");
				
				btnAidecontrole_Initial_Creator = new JButton("");
				btnAidecontrole_Initial_Creator.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						JOptionPane.showInternalMessageDialog(null, "<html>Si vrai alors le créateur du fichier des étudiants doit correspondre avec cet auteur.<br>"
								+ "Si ce n'est pas le cas, l'étudiant aura une note nulle.<br><br>"
								+ "Cette technique peut être utilisée pour les contrôles.<html>");
					}
				});
				btnAidecontrole_Initial_Creator.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
				contentPane.add(btnAidecontrole_Initial_Creator, "cell 6 9,aligny top");
				
				JLabel lblNewLabel_5 = new JLabel("Coefficient de progression");
				lblNewLabel_5.setFont(new Font("Tahoma", Font.PLAIN, 12));
				contentPane.add(lblNewLabel_5, "cell 0 10,alignx left");
				
				textFieldProgression = new JTextField();
				contentPane.add(textFieldProgression, "cell 1 10,grow");
				textFieldProgression.setColumns(10);
				
				btnAideProgression = new JButton("");
				btnAideProgression.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						JOptionPane.showMessageDialog(null, "<html>Le coefficient de progression permet de régler la difficulté de l'exercice.<br><br>"
								+ "Le coefficient de progression d'affiche dans les feedbacks des étudiants.<br><br>"
								+ "Le coefficient de progression doit être compris entre ]0 et 10[.<br>"
								+ "  Un coef. inférieur à 1 signifie qu'il est facile d'atteindre la note maximale<br>"
								+ "  Un coef. supérieur à 1 signifie qu'il est difficile d'atteindre la note maximale.");
					}
				});
				btnAideProgression.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
				contentPane.add(btnAideProgression, "cell 2 10,aligny top");
												
		// Bouton de calcul de la base numérique
		btnVoirBaremeNumeric = new JButton("");
		btnVoirBaremeNumeric.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double progression = Double.valueOf(textFieldProgression.getText());
				double noteFrom = Double.valueOf(textFieldNoteFrom.getText());
				calculNotesProgression C = new calculNotesProgression(progression,noteFrom);
				JOptionPane.showMessageDialog(null, C.getMessageHTMLColonne());
			}
		});
		btnVoirBaremeNumeric.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/voirmini.png")));
		contentPane.add(btnVoirBaremeNumeric, "cell 2 9,aligny top");
		

		
		btnVoirBaremeABC = new JButton("");
		btnVoirBaremeABC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				double progression = Double.valueOf(textFieldProgression.getText());
				analyseWriter.calcul.calculIntervalleBaremeABCDE C = new analyseWriter.calcul.calculIntervalleBaremeABCDE(progression);
				JOptionPane.showMessageDialog(null, C.getMessageHTMLColonne());
			}
		});
		btnVoirBaremeABC.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/voirmini.png")));
		contentPane.add(btnVoirBaremeABC, "cell 2 8,aligny top");
		
		lblNewLabel_23 = new JLabel("<html>Nombre maximum d'auteur présent dans l'historique.</html>");
		lblNewLabel_23.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_23, "cell 4 10,alignx left,aligny top");
		
		textFieldNombreMaximumAuteur = new JTextField();
		textFieldNombreMaximumAuteur.setFont(new Font("Tahoma", Font.BOLD, 14));
		textFieldNombreMaximumAuteur.setText("1");
		contentPane.add(textFieldNombreMaximumAuteur, "cell 5 10,growx");
		textFieldNombreMaximumAuteur.setColumns(10);
		
		btnAideNombreAuteurMaximum = new JButton("");
		btnAideNombreAuteurMaximum.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "<html>Le nombre d'auteur présent dans le suivi des modifications<br>doit être compris entre 1 et 3 auteurs.</html>");
			}
		});
		btnAideNombreAuteurMaximum.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideNombreAuteurMaximum, "cell 6 10,aligny top");
		
		lblNewLabel_24 = new JLabel("<html>Historique doit contenir un nombre d'auteur inférieur ou égale au nombre d'auteur maximale.</html>");
		lblNewLabel_24.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_24, "cell 4 11,alignx left");
		
		comboBoxVerifAuteurMaximum = new JComboBox<String>();
		comboBoxVerifAuteurMaximum.setFont(new Font("Tahoma", Font.BOLD, 12));
		comboBoxVerifAuteurMaximum.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		contentPane.add(comboBoxVerifAuteurMaximum, "cell 5 11,growx,aligny top");
		
		btnVerifAuteurMaximum = new JButton("");
		btnVerifAuteurMaximum.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "<html>Si TRUE : lorsque le nombre d'auteur présent dans l'historique<br>est supérieur au nombre d'auteur maximum alors<br>la note est de zéro."
						+ "<br>Il faut lancer la vérification des historiques pour vérifier le nombre d'auteur présent.</html>");
			}
		});
		btnVerifAuteurMaximum.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnVerifAuteurMaximum, "cell 6 11,aligny top");
		
		lblNewLabel_19 = new JLabel("<html>VERIFICATION AVEC SUIVI DES MODIFIACTIONS</html>");
		lblNewLabel_19.setForeground(Color.RED);
		lblNewLabel_19.setFont(new Font("Tahoma", Font.BOLD, 16));
		lblNewLabel_19.setToolTipText("");
		contentPane.add(lblNewLabel_19, "cell 4 13 2 1");
		

		
		// Bouton pour validation
		JButton btnNewButton = new JButton("Valider");
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 20));
		contentPane.add(btnNewButton, "cell 0 14 3 4,grow");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(verifCoefProgression()&&verifBareme()&&formatDateWriter.isCorrect(textFieldDateCreation.getText())
						&&VerificationDateDuControle()){
					commandes.sujet.getAttributs().put("titre", textFieldTitre.getText().trim() );
					commandes.sujet.getAttributs().put("auteur", textFieldAuteur.getText().trim() );
					commandes.sujet.getAttributs().put("metaSujet", textFieldMetaSujet.getText().trim() );
					commandes.sujet.getAttributs().put("presenceMetaSujet", comboBoxPresenceMetaSujet.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("baremeABC", comboBoxBaremeABC.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("notefrom", textFieldNoteFrom.getText().trim() );
					commandes.sujet.getAttributs().put("progression", textFieldProgression.getText().trim() );
					commandes.sujet.getAttributs().put("historiquePresent", comboBoxhistoriquePresent.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("creationDate", textFieldDateCreation.getText().trim() );
					commandes.sujet.getAttributs().put("modificationDateMini", textField_dateModificationMini.getText().trim() );
					commandes.sujet.getAttributs().put("controleDateCreation", comboBoxcontroleDateCreation.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("controleDateModificationMini", comboBoxcontrole_modificationDateMini.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("Initial_Creator", textFieldInitial_Creator.getText().trim() );
					commandes.sujet.getAttributs().put("controle_Initial_Creator", comboBoxcontrole_Initial_Creator.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("link_help", textFieldlink_help.getText().trim() );
					commandes.sujet.getAttributs().put("link_sujet", textFieldlink_sujet.getText().trim() );
					commandes.sujet.getAttributs().put("interdireModele", comboBoxModele.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("premierAuteurIdentiqueMoodle", comboBoxPremierAuteurIdentiqueMoodle.getSelectedItem().toString() );
					commandes.sujet.getAttributs().put("verifAuteurMaximum", comboBoxVerifAuteurMaximum.getSelectedItem().toString() );
					
					String input = textFieldNombreMaximumAuteur.getText().trim();
					int nombre;
					try {
					    nombre = Integer.parseInt(input);
					    System.out.println("Nombre auteur maximum valide : " + nombre);
					    if(nombre>0 && nombre<4) {
					    	 commandes.sujet.getAttributs().put("nombreAuteurMaximum", String.valueOf(nombre) );
					    }else {
					    	JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre entier d'auteur compris entre 1 et 3.", "Erreur", JOptionPane.ERROR_MESSAGE);
						    commandes.sujet.getAttributs().put("nombreAuteurMaximum", "1");
						    textFieldNombreMaximumAuteur.setText("1");
						    return;
					    }
					} catch (NumberFormatException e1) {
					    System.out.println("Erreur : Veuillez entrer un nombre entier d'auteur compris entre 1 et 3.");
					    // Afficher un message d'erreur à l'utilisateur, par exemple avec un JOptionPane
					    JOptionPane.showMessageDialog(null, "Veuillez entrer un nombre entier valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
					    commandes.sujet.getAttributs().put("nombreAuteurMaximum", "1");
					    textFieldNombreMaximumAuteur.setText("1");
					    return;
					}

					
					String textCommentaire = textAreaCommentaire.getText().replace("\n", "-NewLine-");
					if(!commandes.sujet.getContenu().isEmpty()) {
						commandes.sujet.getContenu().remove(0);
						commandes.sujet.getContenu().add(0, textCommentaire);
					}

					
					meptl.chargementParametresFichierAnalyse();
					analyseWriter.fenetres.create.getTextNodeSelect().afficheChargementFichierAnalyse();
					
					dispose();
				}
				
				
			}
		});
		
		JLabel lblNewLabel_6 = new JLabel("<html>Le suivi des modifications doit être activé dans les fichiers des étudiants.</html>");
		lblNewLabel_6.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_6, "cell 4 14,alignx left");
		
		comboBoxhistoriquePresent = new JComboBox<String>();
		comboBoxhistoriquePresent.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxhistoriquePresent.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(comboBoxhistoriquePresent, "cell 5 14,growx,aligny top");
		
		btnAideHistoriquePresent = new JButton("");
		btnAideHistoriquePresent.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si VRAI alors le suivi des modifications doit être activé dans les fichiers des étudiants.<br>"
						+ "Si ce n'est pas le cas alors l'étudiant aura une note nulle.<br><br>"
						+ "L'étudiant doit utiliser le fichier remis par l'enseignant.<br>"
						+ "L'enseignant aura activé le suivi des modifications et protégé le suivi par un mot de passe.<br><br>"
						+ "Cette technique peut être utilisée durant les contrôles.<br>"
						+ "Elle permettra de rechercher les fichiers échangés entre les étudiants en comparant les modifications.</html>");
			}
		});
		btnAideHistoriquePresent.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAideHistoriquePresent, "cell 6 14,aligny top");
		
		lblNewLabel_14 = new JLabel("<html>La date et heure du début du contrôle.<br>C'est la date de modification qui doit être la plus ancienne dans le fichier des étudiants.</html>");
		lblNewLabel_14.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_14, "cell 4 16,alignx left");
		textField_dateModificationMini = new JTextField();
		textField_dateModificationMini.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(textField_dateModificationMini, "cell 5 16,grow");
		textField_dateModificationMini.setColumns(10);
		btnAidecontrole_dateModificationMini = new JButton("");
		btnAidecontrole_dateModificationMini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si vous indiquez une date, alors toutes les dates"
						+ "<br>de modification dans un fichier doivent être postérieures à la date indiquée.<html>");
			}
		});
		btnAidecontrole_dateModificationMini.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidecontrole_dateModificationMini, "cell 6 16,aligny top");
		
		lblNewLabel_15 = new JLabel("<html>Les dates des modifications doivent être postérieures à la date du début du contrôle.</html>");
		lblNewLabel_15.setFont(new Font("Tahoma", Font.PLAIN, 12));
		contentPane.add(lblNewLabel_15, "cell 4 17,alignx left");
		comboBoxcontrole_modificationDateMini = new JComboBox<String>();
		comboBoxcontrole_modificationDateMini.setModel(new DefaultComboBoxModel<String>(new String[] {"false", "true"}));
		comboBoxcontrole_modificationDateMini.setFont(new Font("Tahoma", Font.BOLD, 12));
		contentPane.add(comboBoxcontrole_modificationDateMini, "cell 5 17,growx,aligny top");
		btnAidecontrole_dateModificationMini = new JButton("");
		btnAidecontrole_dateModificationMini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showInternalMessageDialog(null, "<html>Si vrai, alors les dates"
						+ "des modifications dans un fichier<br>doivent être postérieures à la date indiquée.<html>");
			}
		});
		btnAidecontrole_dateModificationMini.setIcon(new ImageIcon(proprieteFichierAnalyse.class.getResource("/resources/whatmini.png")));
		contentPane.add(btnAidecontrole_dateModificationMini, "cell 6 17");

		
		if(commandes.sujet.getAttributs().get("creationDate")!=null){
			textFieldDateCreation.setText(commandes.sujet.getAttributs().get("creationDate"));
		}
		if(commandes.sujet.getAttributs().get("controleDateCreation")!=null){
			comboBoxcontroleDateCreation.setSelectedItem(commandes.sujet.getAttributs().get("controleDateCreation").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("Initial_Creator")!=null){
			textFieldInitial_Creator.setText(commandes.sujet.getAttributs().get("Initial_Creator"));
		}
		if(commandes.sujet.getAttributs().get("controle_Initial_Creator")!=null){
			comboBoxcontrole_Initial_Creator.setSelectedItem(commandes.sujet.getAttributs().get("controle_Initial_Creator").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("modificationDateMini")!=null){
			textField_dateModificationMini.setText(commandes.sujet.getAttributs().get("modificationDateMini"));
		}
		if(commandes.sujet.getAttributs().get("controleDateModificationMini")!=null){
			comboBoxcontrole_modificationDateMini.setSelectedItem(commandes.sujet.getAttributs().get("controleDateModificationMini").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("metaSujet")!=null){
			textFieldMetaSujet.setText(commandes.sujet.getAttributs().get("metaSujet"));
		}
		if(commandes.sujet.getAttributs().get("link_help")!=null){
			textFieldlink_help.setText(commandes.sujet.getAttributs().get("link_help"));
		}
		if(commandes.sujet.getAttributs().get("link_sujet")!=null){
			textFieldlink_sujet.setText(commandes.sujet.getAttributs().get("link_sujet"));
		}
		if(commandes.sujet.getAttributs().get("notefrom")!=null){
			textFieldNoteFrom.setText(commandes.sujet.getAttributs().get("notefrom"));
		}
		if(commandes.sujet.getAttributs().get("progression")!=null){
			textFieldProgression.setText(commandes.sujet.getAttributs().get("progression"));
		}
		if(commandes.sujet.getAttributs().get("historiquePresent")!=null){
			comboBoxhistoriquePresent.setSelectedItem(commandes.sujet.getAttributs().get("historiquePresent").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("titre")!=null){
			textFieldTitre.setText(commandes.sujet.getAttributs().get("titre"));
		}
		if(commandes.sujet.getAttributs().get("auteur")!=null){
			textFieldAuteur.setText(commandes.sujet.getAttributs().get("auteur"));
		}
		if(commandes.sujet.getAttributs().get("presenceMetaSujet")!=null){
			comboBoxPresenceMetaSujet.setSelectedItem(commandes.sujet.getAttributs().get("presenceMetaSujet").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("baremeABC")!=null){
			comboBoxBaremeABC.setSelectedItem(commandes.sujet.getAttributs().get("baremeABC").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("interdireModele")!=null){
			comboBoxModele.setSelectedItem(commandes.sujet.getAttributs().get("interdireModele").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("premierAuteurIdentiqueMoodle")!=null){
			comboBoxPremierAuteurIdentiqueMoodle.setSelectedItem(commandes.sujet.getAttributs().get("premierAuteurIdentiqueMoodle").toLowerCase());
		}
		if(commandes.sujet.getAttributs().get("nombreAuteurMaximum")!=null){
			textFieldNombreMaximumAuteur.setText(commandes.sujet.getAttributs().get("nombreAuteurMaximum"));
		}
		if(commandes.sujet.getAttributs().get("verifAuteurMaximum")!=null){
			comboBoxVerifAuteurMaximum.setSelectedItem(commandes.sujet.getAttributs().get("verifAuteurMaximum"));
		}
												
		/**
		 * Fermeture de la fenêtre.
		 */
		addWindowListener(new java.awt.event.WindowAdapter() {
		    @Override
		    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
		    	if(JOptionPane.showConfirmDialog(null,"Voulez-vous quitter cette fenêtre?", "Quitter", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION) {
		    		dispose();
		    	};
		    }
		});
		
		
		Refresh();
		this.setVisible(true);
	}

	/**
	 * Lorsque le combobox du barème ABC est sélectionner.
	 */
	private void Refresh() {
			if(comboBoxBaremeABC.getSelectedItem().equals("true")) {
			textFieldNoteFrom.setEditable(false);
		}else {
			textFieldNoteFrom.setEditable(true);
		}
	}
	
	/**
	 * Retourn true si pas d'erreur dans le coefficient de progression
	 * @return
	 */
	private boolean verifCoefProgression() {
		double progression;
		try {
			progression = Double.valueOf(textFieldProgression.getText());
		}catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Le coef. de progression doit être une valeur numérique.");
			return false;
		}
		if(progression<0) {
			JOptionPane.showMessageDialog(null, "Le coef. de progression doit être positif.");
			return false;
		}
		if(progression>100) {
			JOptionPane.showMessageDialog(null, "Le coef. de progression doit être inférieur strictement à 10.");
			return false;
		}
		
		return true;
	}
	
	/**
	 * Retourne true si pas d'erreur dans le barème.<br>
	 * @return
	 */
	private boolean verifBareme() {
		double bareme;
		try {
			bareme = Double.valueOf(textFieldNoteFrom.getText());
		}catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Le barème doit être une valeur numérique.");
			return false;
		}
		if(bareme<0) {
			JOptionPane.showMessageDialog(null, "Le barème doit être positif.");
			return false;
		}
	
		
		return true;
	}
	
	/**
	 * Ouverture de la fenêtre, une seule instance.</br>
	 * @return
	 */
	public static proprieteFichierAnalyse getInstance() {
        if (instance == null) {
            instance = new proprieteFichierAnalyse();
        }
        instance.actualise();
        instance.setVisible(true);
        return instance;
    }
	
	/**
	 * Vérification de l'ensemble textField_dateModificationMini et comboBoxcontrole_modificationDateMini.</br>
	 * La date de début de contrôle.</br>
	 * @return
	 */
	private boolean VerificationDateDuControle() {
		if(textField_dateModificationMini.getText().isBlank() && comboBoxcontrole_modificationDateMini.getSelectedItem().equals("false")) {
			return true;
		}
		if(formatDateWriter.isCorrect(textField_dateModificationMini.getText())){
			return true;
		}
		JOptionPane.showMessageDialog(null, "La date du début du contrôle n'est pas correcte.");
		return false;
	}
	
	/**
	 * Actualisation des zone de texte et des combos à l'ouverture de la fenêtre.</br>
	 */
	public void actualise() {
		if(commandes.sujet.getAttributs().get("titre")!=null){
			textFieldTitre.setText(commandes.sujet.getAttributs().get("titre"));
		}else {
			textFieldTitre.setText("");
		}
		if(commandes.sujet.getAttributs().get("auteur")!=null){
			textFieldAuteur.setText(commandes.sujet.getAttributs().get("auteur"));
		}else {
			textFieldAuteur.setText("");
		}
		if(commandes.sujet.getAttributs().get("metaSujet")!=null){
			textFieldMetaSujet.setText(commandes.sujet.getAttributs().get("metaSujet"));
		}else {
			textFieldMetaSujet.setText("");
		}
		if(commandes.sujet.getAttributs().get("notefrom")!=null){
			textFieldNoteFrom.setText(commandes.sujet.getAttributs().get("notefrom"));
		}else {
			textFieldNoteFrom.setText("");
		}
		if(commandes.sujet.getAttributs().get("progression")!=null){
			textFieldProgression.setText(commandes.sujet.getAttributs().get("progression"));
		}else {
			textFieldProgression.setText("");
		}
		if(commandes.sujet.getAttributs().get("creationDate")!=null){
			textFieldDateCreation.setText(commandes.sujet.getAttributs().get("creationDate"));
		}else {
			textFieldDateCreation.setText("");
		}
		if(commandes.sujet.getAttributs().get("modificationDateMini")!=null){
			textField_dateModificationMini.setText(commandes.sujet.getAttributs().get("modificationDateMini"));
		}else {
			textField_dateModificationMini.setText("");
		}
		if(commandes.sujet.getAttributs().get("presenceMetaSujet")!=null){
			comboBoxPresenceMetaSujet.setSelectedItem(commandes.sujet.getAttributs().get("presenceMetaSujet").toLowerCase());
		}else {
			comboBoxPresenceMetaSujet.setSelectedItem(String.valueOf(commandes.analyse_presenceMetaSujet));
		}
		if(commandes.sujet.getAttributs().get("baremeABC")!=null){
			comboBoxBaremeABC.setSelectedItem(commandes.sujet.getAttributs().get("baremeABC").toLowerCase());
		}else {
			comboBoxBaremeABC.setSelectedItem(String.valueOf(commandes.analyse_baremeABC));
		}
		if(commandes.sujet.getAttributs().get("historiquePresent")!=null){
			comboBoxhistoriquePresent.setSelectedItem(commandes.sujet.getAttributs().get("historiquePresent").toLowerCase());
		}else {
			comboBoxhistoriquePresent.setSelectedItem(String.valueOf(commandes.analyse_historiquePresent));
		}
		if(commandes.sujet.getAttributs().get("Initial_Creator")!=null){
			textFieldInitial_Creator.setText(commandes.sujet.getAttributs().get("Initial_Creator"));
		}
		if(commandes.sujet.getAttributs().get("controle_Initial_Creator")!=null){
			comboBoxcontrole_Initial_Creator.setSelectedItem(commandes.sujet.getAttributs().get("controle_Initial_Creator").toLowerCase());
		}else {
			comboBoxcontrole_Initial_Creator.setSelectedItem(String.valueOf(commandes.analyse_controle_Initial_Creator));
		}
		if(commandes.sujet.getAttributs().get("controleDateCreation")!=null){
			comboBoxcontroleDateCreation.setSelectedItem(commandes.sujet.getAttributs().get("controleDateCreation").toLowerCase());
		}else {
			comboBoxcontroleDateCreation.setSelectedItem(String.valueOf(commandes.analyse_controleDateCreation));
		}
		if(commandes.sujet.getAttributs().get("controleDateModificationMini")!=null){
			comboBoxcontrole_modificationDateMini.setSelectedItem(commandes.sujet.getAttributs().get("controleDateModificationMini").toLowerCase());
		}else {
			comboBoxcontrole_modificationDateMini.setSelectedItem(String.valueOf(commandes.analyse_controleDateModificationMini));
		}
		if(commandes.sujet.getAttributs().get("interdireModele")!=null){
			comboBoxModele.setSelectedItem(commandes.sujet.getAttributs().get("interdireModele").toLowerCase());
		}else {
			comboBoxModele.setSelectedItem(String.valueOf(commandes.analyse_interdireModele));
		}
		if(commandes.sujet.getAttributs().get("premierAuteurIdentiqueMoodle")!=null){
			comboBoxPremierAuteurIdentiqueMoodle.setSelectedItem(commandes.sujet.getAttributs().get("premierAuteurIdentiqueMoodle").toLowerCase());
		}else {
			comboBoxPremierAuteurIdentiqueMoodle.setSelectedItem(String.valueOf(commandes.analyse_premierAuteurIdentiqueMoodle));
		}
		if(commandes.sujet.getAttributs().get("nombreAuteurMaximum")!=null){
			textFieldNombreMaximumAuteur.setText(commandes.sujet.getAttributs().get("nombreAuteurMaximum"));
		}else {
			textFieldNombreMaximumAuteur.setText(String.valueOf(commandes.analyse_nombreAuteurMaximum));
		}
		if(commandes.sujet.getAttributs().get("verifAuteurMaximum")!=null){
			comboBoxVerifAuteurMaximum.setSelectedItem(commandes.sujet.getAttributs().get("verifAuteurMaximum"));
		}else {
			comboBoxVerifAuteurMaximum.setSelectedItem(String.valueOf(commandes.analyse_verifAuteurMaximum));
		}
	}
	
	
}
