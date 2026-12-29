package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableColumnModel;

import analyseWriter.MEPTL.commandes;
import analyseWriter.baseEvaluations.IndexBaseEvaluation;
import analyseWriter.baseEvaluations.InformationsEvaluation;
import analyseWriter.baseEvaluations.chargeEvaluation;
import analyseWriter.baseEvaluations.ecritureBaseEvaluation;
import analyseWriter.calcul.formatDateWriter;
import java.text.ParseException;
import java.util.Date;
import analyseWriter.baseEvaluations.creerNouvelleEvaluation;
import analyseWriter.baseEvaluations.myTableBaseEvaluation;
import analyseWriter.baseEvaluations.recupeNodeBaseEvaluations;
import analyseWriter.baseEvaluations.removeEvaluation;
import cXML.Run;
import cXML.node;
import net.lingala.zip4j.exception.ZipException;
import net.miginfocom.swing.MigLayout;


public class baseDonneesEvaluations extends JFrame {    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static baseDonneesEvaluations instance;
	private myTableBaseEvaluation model = new myTableBaseEvaluation();
	static JTable table = new JTable();
	private JPanel panelHaut = new JPanel();
	private JPanel panelBas = new JPanel();
	private JPanel panelGauche = new JPanel();
	private JLabel lblInformationBaseEvluation = new JLabel("");
	private  JButton btnSupprimeEvaluation = new JButton("<html>Supprimer une<br>évaluation</html>");
	private  JButton btnSaveEvaluation = new JButton("<html>Enregistrer ou renommer<br>l'évaluation chargée en mémoire.</html>");
	private  JButton btnRenommeFichierAnalyse = new JButton("<html>Renommer le fichier d'analyse<br>de l'évaluation sélectionnée</html>");
	private  JButton btnRenommerEvaluation = new JButton("<html>Modifier les propriétés<br>de l'évaluation</html>");
	private  JButton btndefautBaseEvaluation = new JButton("<html>Base par défaut</html>");
	public static boolean isDispose = true;
	int indexSelect=0;
	ListSelectionModel lsm = null;
	JScrollPane scrollPaneTable = new JScrollPane();
	JScrollPane scrollPaneBoutons = new JScrollPane();
	private final JButton btnChargerNewBase = new JButton("<html>Utiliser une autre<br>base d'évaluation</html>");
	private final JButton btnFermer = new JButton("<html>Femer</html>");
	private final JTextPane textPane = new JTextPane();
	private final JTextPane textPane_1 = new JTextPane();
	private final JButton btnExtraireFileAnalysis = new JButton("<html>Extraire le fichier d'analyse<br>de l'évaluation sélectionnée</html>");
	private final JButton btnFusionnerBase = new JButton("<html>Importer des évaluations<br>depuis une autre base</html>");
	private final JButton btnChargerFichierAnalyse = new JButton("<html>Créer une évaluation à <br>partir d'un fichier d'analyse</html>");
	private final static JLabel lblCheminVersBase = new JLabel(commandes.PathBaseEvaluations);
	private final JButton btnDupliquerEvaluation = new JButton("Dupliquer l'évaluation");
	private final JButton btnMonterEvaluation = new JButton("Monter");
	private final JButton btnDescendreEvaluation = new JButton("Descendre");
	private final JButton btnArchiveBase = new JButton("<html>Copie de sauvegarde</html>");

	
public baseDonneesEvaluations() {
    super();
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLocationRelativeTo( null );
    setSize(1600,900);
    int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
	int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
	setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
	
	ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
	setIconImage(img.getImage());
	setTitle(commandes.Titre + " - La base de données des évaluations");
	
	getContentPane().setLayout(new BorderLayout(2, 2));
	
	
	model.addOrUpdate();
	table.setModel(model);
	table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	TableColumnModel columnModel = table.getColumnModel();
     columnModel.getColumn(0).setPreferredWidth(300);
     columnModel.getColumn(0).setMaxWidth(400);
     columnModel.getColumn(1).setPreferredWidth(300);
     columnModel.getColumn(1).setMaxWidth(400);
     columnModel.getColumn(2).setPreferredWidth(300);
     columnModel.getColumn(2).setMaxWidth(400);
     columnModel.getColumn(3).setPreferredWidth(300);
     columnModel.getColumn(3).setMaxWidth(400);
     columnModel.getColumn(3).setPreferredWidth(300);
     columnModel.getColumn(3).setMaxWidth(400);
     columnModel.getColumn(4).setPreferredWidth(300);
     columnModel.getColumn(4).setMaxWidth(400);
     columnModel.getColumn(5).setPreferredWidth(300);
     columnModel.getColumn(5).setMaxWidth(400);
	
	table.setFont(new Font("Tahoma", Font.PLAIN, 14));

	scrollPaneTable = new JScrollPane(table);
 
    //Add the scroll pane to this panel.
    getContentPane().add(scrollPaneTable,BorderLayout.CENTER);
    
	 getContentPane().add(panelBas, BorderLayout.SOUTH);
	 FlowLayout fl_panelBas = new FlowLayout(FlowLayout.LEADING, 10, 10);
	 panelBas.setLayout(fl_panelBas);
	 textPane.setBackground(SystemColor.menu);
	 panelBas.add(textPane);
	 textPane_1.setBackground(SystemColor.menu);
	 
	 panelBas.add(textPane_1);
	 lblCheminVersBase.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/BaseEvaluationsmini.png")));
	 
	 panelBas.add(lblCheminVersBase);
	 if(commandes.evaluationChargeEnMemoire!=null) {
		 textPane.setText("Evaluation chargée en mémoire : " + commandes.evaluationChargeEnMemoire.getAttributs().get("name"));
	 }
	 
	 
	 //*Le haut
	getContentPane().add(panelHaut, BorderLayout.NORTH);
	panelHaut.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
	
	
	lblInformationBaseEvluation.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/accueilChargeEvaluation.png")));
	lblInformationBaseEvluation.setFont(new Font("Tahoma", Font.BOLD, 14));
	panelHaut.add(lblInformationBaseEvluation);
	panelGauche.setBorder(null);
	
	
	scrollPaneBoutons = new JScrollPane(panelGauche);
	
	getContentPane().add(scrollPaneBoutons, BorderLayout.WEST);
	panelGauche.setLayout(new MigLayout("", "[:300px:400px,fill]", "[53px][][][][20px:n][][][][][30.00][][][][][]"));
	btndefautBaseEvaluation.setToolTipText("Recharge la base de données par défaut.");
	
	btndefautBaseEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
	btndefautBaseEvaluation.setForeground(new Color(0, 128, 192));
	panelGauche.add(btndefautBaseEvaluation, "cell 0 0,grow");
	btndefautBaseEvaluation.setFont(new Font("Tahoma", Font.BOLD, 18));
	btndefautBaseEvaluation.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/defautBaseEvaluation.png")));
	
	btnChargerNewBase.setToolTipText("Charge les évaluations d'une autre base de données.");
	btnChargerNewBase.setHorizontalAlignment(SwingConstants.LEFT);
	btnChargerNewBase.setForeground(new Color(0, 128, 192));
	panelGauche.add(btnChargerNewBase, "cell 0 1,growx,aligny top");
	btnChargerNewBase.setFont(new Font("Tahoma", Font.BOLD, 15));
	btnChargerNewBase.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/sauvegardehistoriqueevaluation.png")));
	btnArchiveBase.setToolTipText("Archiver la base de données pour la sauvegarder et la réutiliser.");
	
	btnArchiveBase.setForeground(new Color(128, 128, 192));
	btnArchiveBase.setFont(new Font("Tahoma", Font.BOLD, 15));
	btnArchiveBase.setHorizontalAlignment(SwingConstants.LEFT);
	btnArchiveBase.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/saveZipEvaluation.png")));
	
	panelGauche.add(btnArchiveBase, "cell 0 2,growx,aligny top");
	
	btnFusionnerBase.setToolTipText("Importer des évaluations dans la base par défaut depuis une autre base.");
	btnFusionnerBase.setForeground(new Color(56, 184, 149));
	btnFusionnerBase.setHorizontalAlignment(SwingConstants.LEFT);
	btnFusionnerBase.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/fusionneBaseEvaluation.png")));
	btnFusionnerBase.setFont(new Font("Tahoma", Font.BOLD, 15));
	panelGauche.add(btnFusionnerBase, "cell 0 3,growx,aligny top");
	btnSaveEvaluation.setToolTipText("Enregistre l'évaluation chargée en mémoire.");
	
	btnSaveEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
	btnSaveEvaluation.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/saveEvaluation.png")));
	panelGauche.add(btnSaveEvaluation, "flowy,cell 0 5,growx,aligny top");
	
	btnSaveEvaluation.setForeground(new Color(0, 64, 128));
	btnSaveEvaluation.setFont(new Font("Tahoma", Font.BOLD, 14));
	btnRenommerEvaluation.setToolTipText("Modifier le nom, le titre, le fichier d'analyse et la propriété Sujet.");
	btnRenommerEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
	btnRenommerEvaluation.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/renommeEvaluaton.png")));
	panelGauche.add(btnRenommerEvaluation, "cell 0 6,growx,aligny top");
	btnRenommerEvaluation.setForeground(new Color(153, 50, 204));
	btnRenommerEvaluation.setFont(new Font("Tahoma", Font.BOLD, 15));

	btnChargerFichierAnalyse.setToolTipText("Création d'une évaluation à partir d'un fichier d'analyse au format XML.");
	btnChargerFichierAnalyse.setForeground(new Color(0, 64, 128));
	btnChargerFichierAnalyse.setHorizontalAlignment(SwingConstants.LEFT);
	btnChargerFichierAnalyse.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/fichierAnalyse.png")));
	btnChargerFichierAnalyse.setFont(new Font("Tahoma", Font.BOLD, 15));
	panelGauche.add(btnChargerFichierAnalyse, "cell 0 7,growx,aligny top");
	btnExtraireFileAnalysis.setToolTipText("Extraire le fichier d'analyse de l'évaluation sélectionnée.");

	
	btnExtraireFileAnalysis.setHorizontalAlignment(SwingConstants.LEFT);
	btnExtraireFileAnalysis.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/extraireFichierAnalyse.png")));
	btnExtraireFileAnalysis.setForeground(new Color(209, 105, 35));
	btnExtraireFileAnalysis.setFont(new Font("Tahoma", Font.BOLD, 15));
	
	panelGauche.add(btnExtraireFileAnalysis, "cell 0 8,growx,aligny top");
	btnRenommeFichierAnalyse.setHorizontalAlignment(SwingConstants.LEFT);
	btnRenommeFichierAnalyse.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/fichierAnalyseRenomme.png")));
	
	panelGauche.add(btnRenommeFichierAnalyse, "cell 0 9,growx,aligny top");
	btnRenommeFichierAnalyse.setForeground(new Color(255, 140, 0));
	
	
	btnRenommeFichierAnalyse.setFont(new Font("Tahoma", Font.BOLD, 15));
	btnDupliquerEvaluation.setIcon(new ImageIcon(getClass().getResource("/resources/copy.png")));
	btnDupliquerEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
	btnDupliquerEvaluation.setFont(new Font("Tahoma", Font.BOLD, 15));
	panelGauche.add(btnDupliquerEvaluation, "cell 0 10,growx,aligny top");

	JPanel panneauOrdre = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
	btnMonterEvaluation.setIcon(new ImageIcon(getClass().getResource("/resources/upnodemini.png")));
	btnMonterEvaluation.setToolTipText("Monter l’évaluation sélectionnée d’une ligne dans la base.");
	btnDescendreEvaluation.setIcon(new ImageIcon(getClass().getResource("/resources/downnodemini.png")));
	btnDescendreEvaluation.setToolTipText("Descendre l’évaluation sélectionnée d’une ligne dans la base.");
	panneauOrdre.add(btnMonterEvaluation);
	panneauOrdre.add(btnDescendreEvaluation);
	panelGauche.add(panneauOrdre, "cell 0 11,growx");

	btnSupprimeEvaluation.setForeground(new Color(255, 0, 0));
	btnSupprimeEvaluation.setFont(new Font("Tahoma", Font.BOLD, 15));
	btnSupprimeEvaluation.setHorizontalAlignment(SwingConstants.LEFT);
	btnSupprimeEvaluation.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/removeEvaluaton.png")));
	panelGauche.add(btnSupprimeEvaluation, "cell 0 12,growx,aligny top");
	
	
	btnFermer.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/quitteEvaluation.png")));
	btnFermer.setHorizontalAlignment(SwingConstants.LEFT);
	btnFermer.setFont(new Font("Tahoma", Font.BOLD, 15));
	
	panelGauche.add(btnFermer, "cell 0 13,growx,aligny top");

	//*Détection de la ligne sélectionnée
	table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    ListSelectionModel rowSM = table.getSelectionModel();
    rowSM.addListSelectionListener(new ListSelectionListener() {
		@Override
		public void valueChanged(ListSelectionEvent e) {
			//Ignore extra messages.
            if (e.getValueIsAdjusting()) return;
			actualiserBoutonsOrdre();
            	lsm = (ListSelectionModel)e.getSource();
            if (lsm.isSelectionEmpty()) {
                System.out.println("Aucune ligne sélectionnée.");
            } else {
            	indexSelect = lsm.getMinSelectionIndex();
                System.out.println("La ligne " + indexSelect + " est sélectionnée.");
            }
		}
    });
    
	model.addTableModelListener(e -> actualiserBoutonsOrdre());
	actualiserBoutonsOrdre();
	ListenerAction();
    
}




public static baseDonneesEvaluations getInstance() {
	if (isDispose) {
        instance = new baseDonneesEvaluations();
    }
//	afficheLesBoutonGestionBase();
    instance.setVisible(true);
    if(commandes.IndexEvaluationCharger!=-1) {
    	selectRow(commandes.IndexEvaluationCharger);
    }
    isDispose=false;
    lblCheminVersBase.setText(IndexBaseEvaluation.fichierActif().toString());
    return instance;
}

public static void selectRow(int indexRow) {
	if (indexRow >= 0 && indexRow < table.getRowCount()) {
		table.setRowSelectionInterval(indexRow, indexRow);
	}
}


private void actualiserBoutonsOrdre() {
	int ligne = table.getSelectedRow();
	btnDupliquerEvaluation.setEnabled(ligne >= 0 && ligne < table.getRowCount());
	btnMonterEvaluation.setEnabled(ligne > 0);
	btnDescendreEvaluation.setEnabled(ligne >= 0 && ligne < table.getRowCount() - 1);
}

private void deplacerEvaluationSelectionnee(int sens) {
	int selection = table.getSelectedRow();
	if (selection < 0) return;
	int ligne = table.convertRowIndexToModel(selection);
	int destination = ligne + sens;
	if (destination < 0 || destination >= model.getRowCount()) return;

	try {
		node choisie = model.getEvaluationAffichee(ligne);
		node voisine = model.getEvaluationAffichee(destination);
		var base = commandes.evaluationsBase;
		if (base == null || base.getNodes().size() != model.getRowCount()
				|| base.getNodes().get(ligne) != choisie || base.getNodes().get(destination) != voisine) {
			throw new IOException("La base affichée a changé. Rechargez-la avant de déplacer une évaluation.");
		}
		IndexBaseEvaluation.echanger(IndexBaseEvaluation.fichierActif(), ligne, destination,
				model.getRowCount(), choisie, voisine);
		Collections.swap(base.getNodes(), ligne, destination);
		model.addOrUpdate();
		actualiserPositionEvaluationChargee();
		int nouvelleLigne = table.convertRowIndexToView(destination);
		selectRow(nouvelleLigne);
		table.scrollRectToVisible(table.getCellRect(nouvelleLigne, 0, true));
	} catch (IOException | InvalidPathException e) {
		JOptionPane.showMessageDialog(this, "Impossible de déplacer l’évaluation.\n" + e.getMessage(),
				"Déplacement de l’évaluation", JOptionPane.ERROR_MESSAGE);
	}
}

private void dupliquerEvaluationSelectionnee() {
	int selection = table.getSelectedRow();
	if (selection < 0) return;
	int ligne = table.convertRowIndexToModel(selection);
	node evaluation = model.getEvaluationAffichee(ligne);
	String titre = "Dupliquer l’évaluation";
	try {
		var base = IndexBaseEvaluation.fichierActif();
		if (!IndexBaseEvaluation.estIndex(base)) {
			throw new IOException("Sélectionnez une base indexée pour enregistrer la copie dans son propre fichier XML.");
		}
		String original = model.getNameEvaluation(ligne);
		String nom = (original == null || original.isBlank() ? "Évaluation" : original) + " (copie)";
		do {
			nom = (String) JOptionPane.showInputDialog(this, "Nom de la copie", titre,
					JOptionPane.PLAIN_MESSAGE, null, null, nom);
			if (nom == null) return;
			if (nom.isBlank()) {
				JOptionPane.showMessageDialog(this, "Saisissez un nom pour la copie.", titre, JOptionPane.WARNING_MESSAGE);
			}
		} while (nom.isBlank());

		int positionCopie = IndexBaseEvaluation.dupliquer(base, evaluation, nom);
		if (!new recupeNodeBaseEvaluations().isChargee()) return;
		model.addOrUpdate();
		actualiserPositionEvaluationChargee();
		int ligneCopie = table.convertRowIndexToView(positionCopie);
		selectRow(ligneCopie);
		if (ligneCopie >= 0) table.scrollRectToVisible(table.getCellRect(ligneCopie, 0, true));
	} catch (IOException | InvalidPathException e) {
		JOptionPane.showMessageDialog(this, "Impossible de dupliquer l’évaluation.\n" + e.getMessage(),
				titre, JOptionPane.ERROR_MESSAGE);
	}
}

private void actualiserPositionEvaluationChargee() {
	node chargee = commandes.evaluationChargeEnMemoire;
	if (chargee == null) return;
	for (int ligne = 0; ligne < model.getRowCount(); ligne++) {
		if (IndexBaseEvaluation.correspondEvaluationChargee(model.getEvaluationAffichee(ligne), chargee)) {
			commandes.IndexEvaluationCharger = ligne;
			return;
		}
	}
}


/**
 * Ferme l'instance.
 */
public static void ferme() {
	if(!isDispose) {
		isDispose=true;
		instance.dispose();
	}
}


private void ListenerAction() {
	btnDupliquerEvaluation.addActionListener(e -> dupliquerEvaluationSelectionnee());
	btnMonterEvaluation.addActionListener(e -> deplacerEvaluationSelectionnee(-1));
	btnDescendreEvaluation.addActionListener(e -> deplacerEvaluationSelectionnee(1));
	
	/**
	 * Quitter le fenêtre.</br>
	 */
	addWindowListener(new java.awt.event.WindowAdapter() {
	    @Override
	    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
	    	isDispose=true;
	    	dispose();
	    }
	});
	
	
	/**
	 * Archive la base des évaluations.
	 */
	btnArchiveBase.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			if(Files.isReadable(Paths.get(""))) {
				if(commandes.evaluationsBase!=null) {
					try {
						String nameFile = Run.AddBaseToZip(IndexBaseEvaluation.contenuPourArchive(IndexBaseEvaluation.fichierActif()));
						JOptionPane.showMessageDialog(null, "La base des évaluations a été sauvegardée dans \"Archive des bases.zip\"\nSous le nom " + nameFile );
					} catch (IOException | ZipException e1) {
						JOptionPane.showMessageDialog(null, "La sauvegarde de la base a échoué.\n" + e1.getMessage());
					}
				}
			}else {
				JFrame frame = new JFrame();
				JLabel texte = new JLabel("<html><h1>Problème avec la lecture de la base de données</h1>"
							+ "<p>"+ Paths.get("") +"</p>"
									+ "<p>Vous devez avoir des droits pour lire dans ce dossier.</p></html>");
				JOptionPane.showMessageDialog(frame, texte);
			}
		}
	});
	
	
	
	/**
	 * Extrait le fichier d'analyse de l'évaluation.
	 */
	btnExtraireFileAnalysis.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {

			if(lsm!=null) {
				 if (!lsm.isSelectionEmpty()) {
					 node evaluation = chargeEvaluation.retourneEvaluationSelected(indexSelect);
					 String nameFile ="fichier analyse.xml";
					 if(evaluation.getAttributs().get("analysis_filename")!=null) {
						 nameFile = evaluation.getAttributs().get("analysis_filename");
					 }
					
					 
					 JFileChooser fileChooser = new JFileChooser();
				       	fileChooser.setDialogTitle("Enregistrer sous..."); 
				       	File file = null;
				       	
				       	String analysis_filename ="";
				       if(evaluation.getAttributs().get("analysis_filename")!=null) {
				    	   if(!evaluation.getAttributs().get("analysis_filename").isEmpty()) {
				    		   file = new File(commandes.PathBaseEvaluations);
					       		analysis_filename = evaluation.getAttributs().get("analysis_filename");
					       }
				    	}else {
				    		 file = new File(commandes.PathBaseEvaluations);
				    		 
				    	}

				       	fileChooser.setCurrentDirectory(file);
				       	fileChooser.setSelectedFile(new File(nameFile));
				       	 
				       	int userSelection = fileChooser.showSaveDialog(null);
				       	boolean notError = false;
				       	if (userSelection == JFileChooser.APPROVE_OPTION) {
				       	    File fileToSave = fileChooser.getSelectedFile();
								try {								
									if(commandes.os.contains("Win")) {
										notError = Run.ecritureNodeEnXML(evaluation.retourneFirstEnfantsByName("fichier"), fileToSave.getName(), fileToSave.getPath().substring(0,fileToSave.getPath().lastIndexOf("\\")),Run.TypeFile.Sujet );
									}else {
										notError = Run.ecritureNodeEnXML(evaluation.retourneFirstEnfantsByName("fichier"), fileToSave.getName(), fileToSave.getPath().substring(0,fileToSave.getPath().lastIndexOf("/")),Run.TypeFile.Sujet  );					
									}
									if(notError) {
										JFrame frame = new JFrame("Extration");
										JLabel texte = new JLabel("<html><h1>Extration réussie</h1><p>Le fichier d'analyse <b>"+ analysis_filename +"</b> a été extrait de la base.</p>"
												+ "<p>"+fileToSave.getAbsolutePath()+"<p></html>");
										JOptionPane.showMessageDialog(frame, texte);
									}else {
										JFrame frame = new JFrame("Erreur");
										JLabel texte = new JLabel("<html><h1>Erreur</h1><p>Le fichier d'analyse n'a pas été extrait de la base.</p>"
												+ "<p><p></html>");
										JOptionPane.showMessageDialog(frame, texte);
									}
					       	    } catch (IOException e1) {
										e1.printStackTrace();
								}
				       	    System.out.println("Save as file: " + fileToSave.getAbsolutePath());
							new recupeNodeBaseEvaluations();
				       	}
				          System.out.println( "Save as" );
				 }
			}
		}	
	});
	
	
	/**
	 * Charger un fichier d'analyse
	 */
	btnChargerFichierAnalyse.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			ChargeFichierXML chargement = new ChargeFichierXML();
			if (!chargement.isCharge()) return;
			
			//Encapsulation du node d'analyse fichier dans un node evaluation.
			node evaluation = new node();
			evaluation.setNomElt("evaluation");
			String name = "Nouvelle évaluation";

			name = JOptionPane.showInputDialog(null,"Donner un nom à cette évaluation ?",name);
		 	 
			if(name!=null) {
				if(!name.isBlank()) {	

					new creerNouvelleEvaluation(evaluation,name,false,false);
					new recupeNodeBaseEvaluations();
					model.addOrUpdate();
					table.setModel(model);
				}
			}else {
				JOptionPane.showConfirmDialog(null, "L'évaluation n'a pas été enregistrée.\nVous devez fournir un nom à l'évaluation.");
			}

		}
	});
	
	
	/**
	 * Fusionner deux bases d'évaluations
	 */
	btnFusionnerBase.addActionListener(new ActionListener() {
		@Override
		public void actionPerformed(ActionEvent e) {
			new ChargePathBaseEvaluation(true);
			if(!ChargePathBaseEvaluation.isErreurLecture()) {
				lblCheminVersBase.setText(IndexBaseEvaluation.fichierActif().toString());
				model.addOrUpdate();
				actualiserPositionEvaluationChargee();
				table.setModel(model);
				selectRow(commandes.IndexEvaluationCharger);
			}
		}
	});
    
	
	/**
	 * Femer la fenêtre.
	 */
	btnFermer.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			isDispose=true;
	    	dispose();
		}
	});
	
	/**
	 * Charger une nouvelle base d'évaluation
	 */
	btnChargerNewBase.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			new ChargePathBaseEvaluation(false);
			if(!ChargePathBaseEvaluation.isErreurLecture()) {
				if(commandes.evaluationsBase!=null) {
					baseDonneesEvaluations.getInstance();
				}
				lblCheminVersBase.setText(IndexBaseEvaluation.fichierActif().toString());
				model.addOrUpdate();
				table.setModel(model);
			}
		}
	});
	
	/**
	 * Charge la base par défaut
	 */
	btndefautBaseEvaluation.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			if(Files.isReadable(Paths.get(""))) {
				commandes.PathBaseEvaluations = Paths.get("").toAbsolutePath().toString();
				commandes.NameBaseEvaluations = IndexBaseEvaluation.NOM;
				commandes.PathBaseEvaluationDefaut = true;
				new recupeNodeBaseEvaluations();
				 lblCheminVersBase.setText(IndexBaseEvaluation.fichierActif().toString());
				model.addOrUpdate();
				table.setModel(model);
			}else {
				JFrame frame = new JFrame();
				JLabel texte = new JLabel("<html><h1>Problème avec la lecture de la base de données</h1>"
							+ "<p>"+ Paths.get("") +"</p>"
									+ "<p>Vous devez avoir des droits pour lire dans ce dossier.</p></html>");
				JOptionPane.showMessageDialog(frame, texte);
			}
		}
	});
	
	/**
	 * Chargement d'une évaluation par double click.
	 */
	table.addMouseListener( new MouseListener() {
		@Override
		public void mouseClicked(MouseEvent e) {
	        if (e.getClickCount() == 2) {
				if (e.getClickCount() == 2 && e.getButton() == MouseEvent.BUTTON1) {
					if(lsm!=null) {
						 if (!lsm.isSelectionEmpty()) {
							 indexSelect = lsm.getMinSelectionIndex();
							 if (!chargeEvaluation.chargeEnMémoireEvaluationSelected(indexSelect)) return;
							 commandes.IndexEvaluationCharger = indexSelect;
							 if(!create.isDispose) {
								 create.getInstance();
							 }else {
								 evaluate.getInstance();
							 }
							 isDispose=true;
							 dispose();
						 }
					}
				}
	        }
		}

		@Override
		public void mousePressed(MouseEvent e) {
		}

		@Override
		public void mouseReleased(MouseEvent e) {
		}

		@Override
		public void mouseEntered(MouseEvent e) {
		}

		@Override
		public void mouseExited(MouseEvent e) {
		}
	  });

	
	 
	 /**
	  * Bouton Sauvegarde de l'évaluation en cours</br>
	  * avec renommage de l'évaluation.</br>
	  */
	 btnSaveEvaluation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(commandes.evaluationChargeEnMemoire!=null) {
					String	name = commandes.evaluationChargeEnMemoire.getAttributs().get("name");
					name = JOptionPane.showInputDialog(null,"Voulez-vous renommer l'évaluation ?",name);
					if(name!=null) {
						if(!name.isBlank()) {
							new creerNouvelleEvaluation(commandes.evaluationChargeEnMemoire, name,true,false);
						}
					}
				}else {
					String name = JOptionPane.showInputDialog(null,"Voulez-vous renommer l'évaluation ?","Nouvelle évaluation");
					if(name!=null) {
						if(!name.isBlank()) {
							new creerNouvelleEvaluation(new node(), name,false,false);
						}
					}
				}
				new recupeNodeBaseEvaluations();
				model.addOrUpdate();
				actualiserPositionEvaluationChargee();
				table.setModel(model);
				selectRow(commandes.IndexEvaluationCharger);
			}
	 });
	 
	 /**
	  * Bouton supprimer une évaluation.</br>
	  */
	 btnSupprimeEvaluation.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(lsm!=null) {
					 if (!lsm.isSelectionEmpty()) {
						 if(JOptionPane.showConfirmDialog(null,"Voulez-vous supprimer l'évaluation sélectionnée ?", 
								 "Suppression", JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE)==JOptionPane.YES_OPTION) {
								indexSelect = lsm.getMinSelectionIndex();
								
								node evaluation = chargeEvaluation.retourneEvaluationSelected(indexSelect);
								if (evaluation == null) return;
								new removeEvaluation(evaluation);
								
								new recupeNodeBaseEvaluations();
								model.addOrUpdate();
								table.setModel(model);	
						 	}
					 	}
					}
				}
			});
	 
	/**
	 * Renomme le fichier d'analyse
	 */
	btnRenommeFichierAnalyse.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent e) {
			if(lsm!=null)if (!lsm.isSelectionEmpty()) {
//				indexSelect = lsm.getMinSelectionIndex();
				
				node evaluation = chargeEvaluation.retourneEvaluationSelected(indexSelect);
				if (evaluation == null) return;
				
				String nomFichierAnalyse = "";
				if(evaluation.retourneFirstEnfantsByName("fichier").getAttributs().get("analysis_filename")!=null) {
					nomFichierAnalyse = evaluation.retourneFirstEnfantsByName("fichier").getAttributs().get("analysis_filename");
				}
				JPanel panel = new JPanel();
				JLabel Text = new JLabel();
				Text.setText("<html><p>Renommer le fichier d'analyse avec le nom : </p></html>");
				panel.add(Text);


				nomFichierAnalyse = JOptionPane.showInputDialog(null,panel, nomFichierAnalyse);
				
				if(nomFichierAnalyse!=null) {
					if(nomFichierAnalyse!=null) {
						if(!nomFichierAnalyse.isBlank()) {		
							 Pattern pt = Pattern.compile("\\.xml$");
						     Matcher match= pt.matcher(nomFichierAnalyse);
						     if(!match.find()) {
						    	 nomFichierAnalyse = nomFichierAnalyse + ".xml";
						     }
						     evaluation.retourneFirstEnfantsByName("fichier").getAttributs().put("analysis_filename", nomFichierAnalyse);
						     evaluation.retourneFirstEnfantsByName("fichier").getAttributs().put("filenameAnalyse", nomFichierAnalyse);
						     evaluation.getAttributs().put("analysis_filename", nomFichierAnalyse);
							
						     
						     if (!enregistrerRenommage(evaluation)) return;
						     
						     new recupeNodeBaseEvaluations();
						     
							model.addOrUpdate();
							table.setModel(model);		
						}
					}
				}

			}	
		}
	});
	 
	btnRenommerEvaluation.addActionListener(e -> modifierEvaluationSelectionnee());
}


	private void modifierEvaluationSelectionnee() {
		int ligne = table.getSelectedRow();
		if (ligne < 0) return;
		int indice = table.convertRowIndexToModel(ligne);
		node entree = model.getEvaluationAffichee(indice);
		node evaluation = chargeEvaluation.retourneEvaluationSelected(indice);
		if (evaluation == null) return;
		Path base = IndexBaseEvaluation.fichierActif();
		var fenetre = new FenetreInformationsEvaluation(this, InformationsEvaluation.lire(evaluation),
				valeurs -> enregistrerInformations(base, entree, evaluation, valeurs, ligne));
		setEnabled(false);
		fenetre.setVisible(true);
	}

	private boolean enregistrerInformations(Path base, node entree, node evaluation,
			InformationsEvaluation valeurs, int ligne) {
		if (!base.equals(IndexBaseEvaluation.fichierActif())) {
			JOptionPane.showMessageDialog(this, "La base active a changé. Rouvrez les propriétés de l’évaluation.");
			return false;
		}

		String date;
		try {
			date = formatDateWriter.DateLibreOffice(new Date());
		} catch (ParseException e) {
			JOptionPane.showMessageDialog(this, "La date de modification n’a pas pu être enregistrée.");
			return false;
		}

		valeurs.appliquer(evaluation, date);
		if (!new ecritureBaseEvaluation(evaluation).isEnregistree()) return false;
		node chargee = commandes.evaluationChargeEnMemoire;
		if (chargee != null && IndexBaseEvaluation.correspondEvaluationChargee(entree, chargee)) {
			valeurs.appliquer(chargee, date);
			node analyse = chargee.retourneFirstEnfantsByName("fichier");
			if (commandes.sujet != null && commandes.sujet != analyse
					&& "fichier".equals(commandes.sujet.getNomElt())) {
				valeurs.appliquerAnalyse(commandes.sujet, date);
			}
			commandes.NameEvaluationCharger = valeurs.nom();
			commandes.nameSujet = valeurs.fichierXml();
			commandes.analyse_titre = valeurs.titre();
			commandes.analyse_metaSujet = valeurs.sujet();
			textPane.setText("Évaluation chargée en mémoire : " + valeurs.nom());
		}
		if (new recupeNodeBaseEvaluations().isChargee()) {
			model.addOrUpdate();
			actualiserPositionEvaluationChargee();
			selectRow(ligne);
		}
		return true;
	}

	private boolean enregistrerRenommage(node evaluation) {
		try {
			evaluation.getAttributs().put("dateModification", formatDateWriter.DateLibreOffice(new Date()));
			return new ecritureBaseEvaluation(evaluation).isEnregistree();
		} catch (ParseException e) {
			JOptionPane.showMessageDialog(this, "La date de modification n’a pas pu être enregistrée.");
			return false;
		}
	}
}
