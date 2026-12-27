package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Enumeration;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JToolBar;
import javax.swing.JTree;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.plaf.SplitPaneUI;
import javax.swing.plaf.basic.BasicSplitPaneUI;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

import analyseWriter.MEPTL.commandes;
import analyseWriter.action.actAPropos;
import analyseWriter.action.actAbout;
import analyseWriter.action.actAfficheInformationFichierAnalyse;
import analyseWriter.action.actAllContent;
import analyseWriter.action.actAttribut;
import analyseWriter.action.actCollapseAll;
import analyseWriter.action.actCollapseNode;
import analyseWriter.action.actDeleteNode;
import analyseWriter.action.actDocumentation;
import analyseWriter.action.actDownNode;
import analyseWriter.action.actEvalAncrageNumeroAbsoluePageOui;
import analyseWriter.action.actEvalEnteteActive;
import analyseWriter.action.actEvalEntetePasActive;
import analyseWriter.action.actEvalFirstChildTrue;
import analyseWriter.action.actEvalFormatageDirect;
import analyseWriter.action.actEvalInitialCreator;
import analyseWriter.action.actEvalLastChildTrue;
import analyseWriter.action.actEvalNameNodeOui;
import analyseWriter.action.actEvalNamePageOui;
import analyseWriter.action.actEvalNameSequenceOui;
import analyseWriter.action.actEvalNombreParagraphe;
import analyseWriter.action.actEvalNumeroAbsoluePageOui;
import analyseWriter.action.actEvalNumeroPageOui;
import analyseWriter.action.actEvalPasParagrapheVideOui;
import analyseWriter.action.actEvalPiedPageActive;
import analyseWriter.action.actEvalPiedPagePasActive;
import analyseWriter.action.actEvalPlacementParagrapheOui;
import analyseWriter.action.actEvalSautPageColonneOui;
import analyseWriter.action.actEvalTabAlignementGaucheOui;
import analyseWriter.action.actEvalTabDefautStyleLeaderOui;
import analyseWriter.action.actEvalTextUserDefinedOui;
import analyseWriter.action.actEvalueFalse;
import analyseWriter.action.actEvalueTrue;
import analyseWriter.action.actEvaluer;
import analyseWriter.action.actEvaluerATraversAnalyseStyleTrue;
import analyseWriter.action.actEvaluerNomDuStyleHeriteTrue;
import analyseWriter.action.actEvaluerStyleTrue;
import analyseWriter.action.actEvaluerTousEnfantsFalse;
import analyseWriter.action.actEvaluerTousEnfantsTrue;
import analyseWriter.action.actExit;
import analyseWriter.action.actExpandAll;
import analyseWriter.action.actExpandNode;
import analyseWriter.action.actLicence;
import analyseWriter.action.actNewFichierAnalyse;
import analyseWriter.action.actNodeFichier;
import analyseWriter.action.actOpenBaseEvaluation;
import analyseWriter.action.actSaveEvaluation;
import analyseWriter.action.actSetting;
import analyseWriter.action.actTitre1;
import analyseWriter.action.actTitre2;
import analyseWriter.action.actTitre3;
import analyseWriter.action.actTotalPoint;
import analyseWriter.action.actTotalPointNode;
import analyseWriter.action.actTutoriels;
import analyseWriter.action.actUpNode;
import analyseWriter.action.actevalNameCreator;
import analyseWriter.fenetres.menu.menucontextuel.CreatePopupMenu;
import analyseWriter.list.listeDesNodesAllContent;
import analyseWriter.list.listeDesNodesAnalyseStyle;
import analyseWriter.list.listeDesNodesAncrable;
import analyseWriter.list.listeDesNodesContenantPargraphesOuTitres;
import analyseWriter.list.listeDesNodesContenantSaut;
import analyseWriter.list.listeDesNodesEvalPlacement;
import analyseWriter.list.listeDesNodesFormatageDirect;
import analyseWriter.list.listeDesNodesPourEvaluationEntetePage;
import analyseWriter.list.listeDesNodesPourEvaluerPage;
import analyseWriter.list.listeDesNodesPourEvaluerPiedDePage;
import analyseWriter.list.listeDesNodesTabStop;
import analyseWriter.list.listeEvalNameNode;
import cXML.Run;
import cXML.node;
import net.miginfocom.swing.MigLayout;



/**
 * AnalyseWriter
 * @author pablo rodriguez
 *
 */
public final class create extends JFrame {

	private static final long serialVersionUID = 1L;
	// les éléments de create
	 private static JTree tree = new JTree();
	 private static DefaultMutableTreeNode selectNode;
	 private static afficheText textNodeSelect = new afficheText();
	 private JToolBar toolBarPrincipal;
	 private JMenuBar menuBar = new JMenuBar();
	 private static JButton buttonEvaluate;
 	 private JPanel panelDroiteBoutons= new JPanel();
	 private static create instance;
	 public static boolean isDispose = true;
	 private static JLabel lblInfo = new JLabel("Fichier d'analyse");
	 private final JLabel lblNewLabel_1 = new JLabel("Les méthodes d'évaluation");
	 private static JScrollPane ScrollPaneTableBouton = new JScrollPane( );
	 private static JScrollBar verticalScrollBar = ScrollPaneTableBouton.getVerticalScrollBar();
	 
	 private final static JButton btnAttribut= new JButton(new actAttribut());
	 private final static JButton btnAllContent = new JButton(new actAllContent());
	 private final static JButton btnevalNameLegacyStyleTrue = new JButton(new actEvaluerNomDuStyleHeriteTrue());
	 private final static JButton btnanalyseStyletrue = new JButton(new actEvaluerStyleTrue());
	 private final static JButton btnEvalSautPageColonnetrue = new JButton(new actEvalSautPageColonneOui());
	 private final static JButton btnEvalNameNodetrue = new JButton(new actEvalNameNodeOui());
	 private final static JButton btnEvalFormatageDirecttrue = new JButton(new actEvalFormatageDirect());
	 private final static JButton btnEvalPlacementtrue = new JButton(new actEvalPlacementParagrapheOui());
	 private final static JButton btnEvalFirstChildtrue = new JButton(new actEvalFirstChildTrue());
	 private final static JButton btnEvalLastChildtrue = new JButton(new actEvalLastChildTrue());
	 private final static JButton btnEvalAncrageNumeroAbsoluePagetrue = new JButton(new actEvalAncrageNumeroAbsoluePageOui());
	 private final static JButton btnEvalPasParagrapheVidetrue = new JButton(new actEvalPasParagrapheVideOui());
	 private final static JButton btnEvalNamePagetrue = new JButton(new actEvalNamePageOui());
	 private final static JButton btnEvalNumeroPagetrue = new JButton(new actEvalNumeroPageOui());
	 private final static JButton btnEvalNumeroAbsoluePagetrue = new JButton(new actEvalNumeroAbsoluePageOui());
	 private final static JButton btnEvalEnteteActivetrue = new JButton(new actEvalEnteteActive());
	 private final static JButton btnEvalEntetePasActivetrue = new JButton(new actEvalEntetePasActive());
	 private final static JButton btnEvalPiedPageActivetrue = new JButton(new actEvalPiedPageActive());
	 private final static JButton btnEvalPiedPagePasActivetrue = new JButton(new actEvalPiedPagePasActive());
	 private final static JButton btnEvalTABAlignementAGauchetrue = new JButton(new actEvalTabAlignementGaucheOui());
	 private final static JButton btnEvalTABStyleLeaderDefaulttrue = new JButton(new actEvalTabDefautStyleLeaderOui());
	 private final static JButton btnEvaluerATraversAnalyseStyletrue = new JButton(new actEvaluerATraversAnalyseStyleTrue());
	 private final static JButton btnEvalNameInitialCreator = new JButton(new actEvalInitialCreator());
	 private final static JButton btnEvalNameCreator = new JButton(new actevalNameCreator());
	 private final static JButton btnEvalNameSequence = new JButton(new actEvalNameSequenceOui());
	 private final static JButton btnEvalTextUserDefined = new JButton(new actEvalTextUserDefinedOui());
	 private final static JButton btnEvalNombreParagraphe= new JButton(new actEvalNombreParagraphe());
	 
	 
	/**
	 * Création de la fenêtre.</br>
	 */
	public create() {
		btnAllContent.setEnabled(false);
		btnevalNameLegacyStyleTrue.setIcon(new ImageIcon(create.class.getResource("/resources/heritagestyle.png")));
		btnevalNameLegacyStyleTrue.setEnabled(false);
		btnanalyseStyletrue.setIcon(new ImageIcon(create.class.getResource("/resources/evaluerstyle.png")));
		btnanalyseStyletrue.setEnabled(false);
		btnEvalSautPageColonnetrue.setIcon(new ImageIcon(create.class.getResource("/resources/sautpagecolonne.png")));
		btnEvalSautPageColonnetrue.setEnabled(false);
		btnEvalNameNodetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalnode.png")));
		btnEvalNameNodetrue.setEnabled(false);
		btnEvalFormatageDirecttrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalformatagedirect.png")));
		btnEvalFormatageDirecttrue.setEnabled(false);
		btnEvalPlacementtrue.setIcon(new ImageIcon(create.class.getResource("/resources/ordreparagraphe.png")));
		btnEvalPlacementtrue.setEnabled(false);
		btnEvalFirstChildtrue.setIcon(new ImageIcon(create.class.getResource("/resources/premierenfant.png")));
		btnEvalFirstChildtrue.setEnabled(false);
		btnEvalLastChildtrue.setIcon(new ImageIcon(create.class.getResource("/resources/dernierenfant.png")));
		btnEvalLastChildtrue.setEnabled(false);
		btnEvalAncrageNumeroAbsoluePagetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeropageancrage.png")));
		btnEvalAncrageNumeroAbsoluePagetrue.setEnabled(false);
		btnEvalPasParagrapheVidetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalpasparagraphevide.png")));
		btnEvalPasParagrapheVidetrue.setEnabled(false);
		btnEvalNamePagetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalnamepage.png")));
		btnEvalNamePagetrue.setEnabled(false);
		btnEvalNumeroPagetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeropage.png")));
		btnEvalNumeroPagetrue.setEnabled(false);
		btnEvalNumeroAbsoluePagetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeroabsoluepage.png")));
		btnEvalNumeroAbsoluePagetrue.setEnabled(false);
		btnEvalEnteteActivetrue.setIcon(new ImageIcon(create.class.getResource("/resources/enteteoui.png")));
		btnEvalEnteteActivetrue.setEnabled(false);
		btnEvalEntetePasActivetrue.setIcon(new ImageIcon(create.class.getResource("/resources/entetenon.png")));
		btnEvalEntetePasActivetrue.setEnabled(false);
		btnEvalPiedPageActivetrue.setIcon(new ImageIcon(create.class.getResource("/resources/piedpageoui.png")));
		btnEvalPiedPageActivetrue.setEnabled(false);
		btnEvalPiedPagePasActivetrue.setIcon(new ImageIcon(create.class.getResource("/resources/piedpagenon.png")));
		btnEvalPiedPagePasActivetrue.setEnabled(false);
		btnEvalTABAlignementAGauchetrue.setIcon(new ImageIcon(create.class.getResource("/resources/evaltabalgngauche.png")));
		btnEvalTABAlignementAGauchetrue.setEnabled(false);
		btnEvalTABStyleLeaderDefaulttrue.setIcon(new ImageIcon(create.class.getResource("/resources/evaltabstyleleader.png")));
		btnEvalTABStyleLeaderDefaulttrue.setEnabled(false);
		btnEvaluerATraversAnalyseStyletrue.setIcon(new ImageIcon(create.class.getResource("/resources/atraversanalysestyle.png")));
		btnEvaluerATraversAnalyseStyletrue.setEnabled(false);
		btnEvalNameInitialCreator.setIcon(new ImageIcon(create.class.getResource("/resources/auteurcreateur.png")));
		btnEvalNameInitialCreator.setEnabled(false);
		btnEvalNameCreator.setIcon(new ImageIcon(create.class.getResource("/resources/auteurediteur.png")));
		btnEvalNameCreator.setEnabled(false);
		btnEvalNameSequence.setIcon(new ImageIcon(create.class.getResource("/resources/evalnamesequence.png")));
		btnEvalNameSequence.setEnabled(false);
		btnEvalTextUserDefined.setIcon(new ImageIcon(create.class.getResource("/resources/evaltextuserdefined.png")));
		btnEvalTextUserDefined.setEnabled(false);
		btnEvalNombreParagraphe.setIcon(new ImageIcon(create.class.getResource("/resources/evalnombreparagraphe.png")));
		btnEvalNombreParagraphe.setEnabled(false);
		
		
		
		
		try {
			initialize();
		} catch (UnsupportedLookAndFeelException e) {
			e.printStackTrace();
		}
		setVisible(true);
	}
	
	/**
	 * Obtient l'instance encours.</br>
	 * @return l'instance de la fenêtre.</br>
	 */
	public static create getInstance() {
        if (isDispose) {
            instance = new create();
        }
        instance.setVisible(true);
        lectureFichierDejaCharger();
        refreshLabelInfo();
        positionScrollDebut();
        isDispose=false;
        return instance;
    }
	
	/**
	 * Ferme la fenêtre et quitte.
	 */
	public static void fermeCreate() {
		if(!isDispose) {
			isDispose=true;
			instance.dispose();
		}
	}

	/**
	 * Initialize the contents of the frame.
	 * @throws UnsupportedLookAndFeelException 
	 */
	private void initialize() throws UnsupportedLookAndFeelException {
		
		setBackground(new Color(255, 255, 255));
		setSize(1200,800);
		int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);

		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		setTitle(commandes.Titre + " " + commandes.version + " " + commandes.branch);
		setIconImage(img.getImage());
		
		setLocationRelativeTo( null );
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		// Construction et injection de la barre de menu
		setJMenuBar( this.createMenuBar() );
		
		// coloration et nombre de ligne de l'arbre
		tree.setBackground(new Color(255, 255, 255));
		tree.setVisibleRowCount(30);
		
		// Ajoute le menu contextuel de la tree
		tree.setComponentPopupMenu(null);

		this.createToolBar();

		FlowLayout layout = new FlowLayout(FlowLayout.LEFT);
        toolBarPrincipal.setLayout(layout);
		getContentPane().add(toolBarPrincipal,BorderLayout.NORTH);
       
       // The content of the window
       if(commandes.fichierAnalyseValide) tree = commandes.tree;
       
       JPanel panelLeft = new JPanel();
       panelLeft.setLayout(new BorderLayout());
       
       JPanel panelNorth = new JPanel();
       panelNorth.setLayout(new GridLayout(2,1,0,0));
       
       JScrollPane leftScrollPane = new JScrollPane( );
       leftScrollPane.setPreferredSize( new Dimension(400, 0) );
       
       JLabel lblNewLabel = new JLabel("");
       lblNewLabel.setIcon(new ImageIcon(create.class.getResource("/resources/accueil fichier anlyse.png")));
       panelNorth.add(lblNewLabel);
       lblInfo.setFont(new Font("Tahoma", Font.BOLD, 12));
       
       panelNorth.add(lblInfo);
       
       panelLeft.add(panelNorth,BorderLayout.NORTH);
       
       	panelLeft.add(leftScrollPane,BorderLayout.CENTER);
       
       	JScrollPane rightScrollPane = new JScrollPane();
	   	textNodeSelect.setBackground(Color.LIGHT_GRAY);
	    textNodeSelect.setFont(new Font("Monospaced", Font.PLAIN, 15));
       
	    ScrollPaneTableBouton = new JScrollPane( );
       	panelDroiteBoutons.setBackground(Color.LIGHT_GRAY);

       	panelDroiteBoutons.setBorder(null);
    	panelDroiteBoutons.setLayout(new MigLayout("", "[40px:n,fill][40px:n,fill][40px:n,fill][40px:n,fill][40px:n,fill][40px:n,fill]", "[20px][40px][40px][60px][60px][60px][60px][60px][60px][60px][60px][60px][60px]"));
 	   
	   	rightScrollPane.setViewportView(panelDroiteBoutons);
	   	ScrollPaneTableBouton.setViewportView(textNodeSelect);
		
		lblNewLabel_1.setIcon(new ImageIcon(create.class.getResource("/resources/evaluermini.png")));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		
		panelDroiteBoutons.add(lblNewLabel_1, "cell 0 0 6 1,aligny center,grow");
		btnAttribut.setText("");

		
		btnAttribut.setHorizontalAlignment(SwingConstants.LEFT);
		btnAttribut.setForeground(new Color(0, 128, 192));
		panelDroiteBoutons.add(btnAttribut, "cell 0 1,grow");
		btnAttribut.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/attribut.png")));
	   	
	   	btnAllContent.setText("");
	   	btnAllContent.setHorizontalAlignment(SwingConstants.LEFT);
	   	btnAllContent.setForeground(new Color(0, 128, 192));
	   	panelDroiteBoutons.add(btnAllContent, "cell 1 1,grow");
	   	btnAllContent.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/allcontent.png")));
	   	
	   	
	   	btnEvalNameNodetrue.setText("");
	   	panelDroiteBoutons.add(btnEvalNameNodetrue, "cell 2 1");
	   	
	   	
	   	btnevalNameLegacyStyleTrue.setText("");
	   	panelDroiteBoutons.add(btnevalNameLegacyStyleTrue, "cell 3 1");
		
	   	btnanalyseStyletrue.setText("");
	   	panelDroiteBoutons.add(btnanalyseStyletrue, "cell 4 1");
		
		btnEvaluerATraversAnalyseStyletrue.setText("");
		panelDroiteBoutons.add(btnEvaluerATraversAnalyseStyletrue, "cell 5 1");
		
		btnEvalSautPageColonnetrue.setText("");
		panelDroiteBoutons.add(btnEvalSautPageColonnetrue, "cell 0 2");	 		
	   	
		btnEvalFirstChildtrue.setText("");
		panelDroiteBoutons.add(btnEvalFirstChildtrue, "cell 1 2");
	   	
	   	btnEvalLastChildtrue.setText("");
	   	panelDroiteBoutons.add(btnEvalLastChildtrue, "cell 2 2");
	   	
	   	btnEvalPlacementtrue.setText("");
	   	panelDroiteBoutons.add(btnEvalPlacementtrue, "cell 3 2");
		
		btnEvalFormatageDirecttrue.setText("");
		panelDroiteBoutons.add(btnEvalFormatageDirecttrue, "cell 4 2");
	 	
		btnEvalAncrageNumeroAbsoluePagetrue.setText("");
		panelDroiteBoutons.add(btnEvalAncrageNumeroAbsoluePagetrue, "cell 5 2");
		
		btnEvalEnteteActivetrue.setText("");
		panelDroiteBoutons.add(btnEvalEnteteActivetrue, "cell 0 3");
	 	
		btnEvalEntetePasActivetrue.setText("");
		panelDroiteBoutons.add(btnEvalEntetePasActivetrue, "cell 1 3");
		
		btnEvalPiedPageActivetrue.setText("");
		panelDroiteBoutons.add(btnEvalPiedPageActivetrue, "cell 2 3");
	 	
		btnEvalPiedPagePasActivetrue.setText("");
		panelDroiteBoutons.add(btnEvalPiedPagePasActivetrue, "cell 3 3");
		
		btnEvalTABAlignementAGauchetrue.setText("");
		panelDroiteBoutons.add(btnEvalTABAlignementAGauchetrue, "cell 4 3");
	 	
		btnEvalTABStyleLeaderDefaulttrue.setText("");
		panelDroiteBoutons.add(btnEvalTABStyleLeaderDefaulttrue, "cell 5 3");
		
	 	btnEvalNamePagetrue.setText("");
	 	panelDroiteBoutons.add(btnEvalNamePagetrue, "cell 0 4");
		
		btnEvalNumeroAbsoluePagetrue.setText("");
		panelDroiteBoutons.add(btnEvalNumeroAbsoluePagetrue, "cell 1 4");
		
		btnEvalNumeroPagetrue.setText("");
		panelDroiteBoutons.add(btnEvalNumeroPagetrue, "cell 2 4");
		
		btnEvalPasParagrapheVidetrue.setText("");
		panelDroiteBoutons.add(btnEvalPasParagrapheVidetrue, "cell 3 4");
		
		btnEvalNameInitialCreator.setText("");
		panelDroiteBoutons.add(btnEvalNameInitialCreator, "cell 4 4");
		
		btnEvalNameCreator.setText("");
		panelDroiteBoutons.add(btnEvalNameCreator, "cell 5 4");
		
		btnEvalNameSequence.setText("");
		panelDroiteBoutons.add(btnEvalNameSequence, "cell 0 5");
		
		btnEvalTextUserDefined.setText("");
		panelDroiteBoutons.add(btnEvalTextUserDefined, "cell 1 5");
		
		btnEvalNombreParagraphe.setText("");
		panelDroiteBoutons.add(btnEvalNombreParagraphe, "cell 2 5");
		
	 	
       JSplitPane splitPane2 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, rightScrollPane, ScrollPaneTableBouton );
       splitPane2.setBounds(10, 10, 1364, 783);
       splitPane2.setDividerLocation(0.4);
       splitPane2.setOneTouchExpandable(true);
       SplitPaneUI spui = splitPane2.getUI();
       if (spui instanceof BasicSplitPaneUI) {
           ((BasicSplitPaneUI) spui).getDivider().addMouseListener(new MouseAdapter() {
               @Override
               public void mouseClicked(MouseEvent arg0) {
                   if (arg0.getClickCount() == 2) {
                	   Dimension size1 = rightScrollPane.getPreferredSize();
                       int dividerLocation = splitPane2.getOrientation() == JSplitPane.HORIZONTAL_SPLIT ?
                               size1.width : size1.height;
                       splitPane2.setDividerLocation(dividerLocation);
                   }
               }
           });
       }
       
       JSplitPane splitPane1 = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, panelLeft, splitPane2 );
       splitPane1.setBounds(10, 10, 1364, 783); //10, 10, 1364, 783
       splitPane1.setDividerLocation(0.25);
      

       leftScrollPane.setViewportView(tree);
       tree.setFont(new Font("Tahoma", Font.PLAIN, 16));
       
       getContentPane().add(splitPane1, BorderLayout.CENTER);
	   	
        if(commandes.fichierAnalyseValide) {
        	tree.setVisible(true);
        	constructionTree(); 
        }else {
        	tree.setVisible(false);
        }
  
       
       this.setExtendedState(MAXIMIZED_BOTH);
       rightScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
       
       positionScrollDebut();
       
       ListenerAction();
       
	}
	
	
	/**
	 * Selection du node du tree et d'un node CXML.</br>
	 * Fermeture de la fenêtre.<br>
	 */
	private void ListenerAction() {
		
		/**
		 * Selection d'un node dans le JTree.</br>
		 */
		tree.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if(tree.getSelectionPath()!=null) {
					selectNode = (DefaultMutableTreeNode) tree.getSelectionPath().getLastPathComponent();
					node nod = (node) selectNode.getUserObject(); //node sélectionné.
					new CreatePopupMenu(nod);  // création du popup menu.
					textNodeSelect.setEditable(true);
					textNodeSelect.refreshAffichage(nod); //affiche des informations sur le node.
					textNodeSelect.setEditable(false);
//					refreshTree(); //repaint l'arbre.
					if(tree.isCollapsed(tree.getSelectionPath())){
						tree.expandPath(tree.getSelectionPath()); //Etend le node sélectionné.
					}else {
						tree.collapsePath(tree.getSelectionPath());
					}
				}
			}
		});
		
		/**
		 * Selection d'un node sans la souris.
		 */
		tree.addTreeSelectionListener(new TreeSelectionListener() {
			@Override
			public void valueChanged(TreeSelectionEvent e) {
				if(tree.getSelectionPath()!=null) {
					selectNode = (DefaultMutableTreeNode) tree.getSelectionPath().getLastPathComponent();
					node nod = (node) selectNode.getUserObject(); //node sélectionné.
					new CreatePopupMenu(nod);  // création du popup menu.
					textNodeSelect.setEditable(true);
					textNodeSelect.refreshAffichage(nod); //affiche des informations sur le node.
					textNodeSelect.setEditable(false);
					
					btnevalNameLegacyStyleTrue.setEnabled(false);
					btnanalyseStyletrue.setEnabled(false);
					btnAllContent.setEnabled(false);
					btnEvalSautPageColonnetrue.setEnabled(false);
					btnEvalNameNodetrue.setEnabled(false);
					btnEvalFormatageDirecttrue.setEnabled(false);
					btnEvalPlacementtrue.setEnabled(false);
					btnEvalFirstChildtrue.setEnabled(false);
					btnEvalLastChildtrue.setEnabled(false);
					btnEvalAncrageNumeroAbsoluePagetrue.setEnabled(false);
					btnEvalPasParagrapheVidetrue.setEnabled(false);
					btnEvalNamePagetrue.setEnabled(false);
					btnEvalNumeroPagetrue.setEnabled(false);
					btnEvalNumeroAbsoluePagetrue.setEnabled(false);
					btnEvalEnteteActivetrue.setEnabled(false);
					btnEvalEntetePasActivetrue.setEnabled(false);
					btnEvalPiedPageActivetrue.setEnabled(false);
					btnEvalPiedPagePasActivetrue.setEnabled(false);
					btnEvalTABAlignementAGauchetrue.setEnabled(false);
					btnEvalTABStyleLeaderDefaulttrue.setEnabled(false);
					btnEvaluerATraversAnalyseStyletrue.setEnabled(false);
					btnEvalNameInitialCreator.setEnabled(false);
					btnEvalNameCreator.setEnabled(false);
					btnEvalNameSequence.setEnabled(false);
					btnEvalTextUserDefined.setEnabled(false);
					btnEvalNombreParagraphe.setEnabled(false);
					
					if(listeDesNodesAllContent.isAllContent(nod)) { 
						btnAllContent.setEnabled(true);
					}
					if(listeDesNodesFormatageDirect.isFormatageDirect(nod)) {
						btnevalNameLegacyStyleTrue.setEnabled(true);
						btnEvalFormatageDirecttrue.setEnabled(true);
					}
					if(listeDesNodesContenantSaut.isNodesContenantSaut(nod)) {
						btnEvalSautPageColonnetrue.setEnabled(true);
					}
					if(listeDesNodesAnalyseStyle.isAnalyseStyle(nod)) {
						btnanalyseStyletrue.setEnabled(true);
					}
					if(listeEvalNameNode.isNodeEvalNameNode(nod)) {
						btnEvalNameNodetrue.setEnabled(true);
					}
					if(listeDesNodesEvalPlacement.isPlacement(nod)) {
						btnEvalPlacementtrue.setEnabled(true);
						if(nod.retourneLeNodeFrereAvant()==null) {
							btnEvalFirstChildtrue.setEnabled(true);
						}
						if(nod.retourneLeNodeFrereApres()==null) {
							btnEvalLastChildtrue.setEnabled(true);
						}
					}
					if(listeDesNodesAncrable.isAncrable(nod)) {
						btnEvalAncrageNumeroAbsoluePagetrue.setEnabled(true);
					}
					if(listeDesNodesPourEvaluerPage.isPage(nod)) {
						btnEvalPasParagrapheVidetrue.setEnabled(true);
						btnEvalNamePagetrue.setEnabled(true);
						btnEvalNumeroPagetrue.setEnabled(true);
						btnEvalNumeroAbsoluePagetrue.setEnabled(true);
					}
					if(listeDesNodesPourEvaluationEntetePage.isEntete(nod)) {
						if(nod.isHasEnfant()) {
							btnEvalEnteteActivetrue.setEnabled(true);
						}else {
							btnEvalEntetePasActivetrue.setEnabled(true);
						}
					}
					if(listeDesNodesPourEvaluerPiedDePage.isPiedDePage(nod)){
						if(nod.isHasEnfant()) {
							btnEvalPiedPageActivetrue.setEnabled(true);
						}else {
							btnEvalPiedPagePasActivetrue.setEnabled(true);
						}
					}
					if(listeDesNodesTabStop.AlignementDefaut(nod)) {
						btnEvalTABAlignementAGauchetrue.setEnabled(true);
					}
					if(listeDesNodesTabStop.RemplissageDefaut(nod)) {
						btnEvalTABStyleLeaderDefaulttrue.setEnabled(true);
					}
					if(nod.getNomElt().equals("style:style")) {
						btnEvaluerATraversAnalyseStyletrue.setEnabled(true);
					}
					if(nod.getNomElt().equals("meta:initial-creator")) {
						btnEvalNameInitialCreator.setEnabled(true);
					}
					if(nod.getNomElt().equals("dc:creator")) {
						btnEvalNameCreator.setEnabled(true);
					}
					if(nod.getNomElt().equals("text:sequence-decl")) {
						btnEvalNameSequence.setEnabled(true);
					}
					if(nod.getNomElt().equals("text:user-defined")) {
						btnEvalTextUserDefined.setEnabled(true);
					}
					if(listeDesNodesContenantPargraphesOuTitres.isNodesContenantPargraphesOuTitres(nod)) {
						btnEvalNombreParagraphe.setEnabled(true);
					}
				}
			}
		});
		
		/**
		 * Fermeture de la fenêtre.</br>
		 */
		addWindowListener(new java.awt.event.WindowAdapter() {
		    @Override
		    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
		    	 new actExit().actionPerformed(null);
		    }
		});
		
		
	}
	
	/**
	 * Repaint l'arbre.</br>
	 */
	@SuppressWarnings("unused")
	private void refreshTree() {
		tree.repaint();
	}
	
	
	/**
	 * Methode de construction de la barre de menu.</br>
	 * */
	private JMenuBar createMenuBar() {

       // La barre de menu à proprement parler
       menuBar = new JMenuBar();

       // Définition du menu déroulant "File" et de son contenu
       JMenu mnuFile = new JMenu( "Base des évaluations" );
       mnuFile.setMnemonic( 'F' );
       JMenuItem menuItem_3 = mnuFile.add( new actOpenBaseEvaluation() );
       menuItem_3.setText("Base des évaluations");
       mnuFile.addSeparator();
       JMenuItem menuItem_4 = mnuFile.add( new actSaveEvaluation());
       menuItem_4.setText("Enregistrer l'évaluation");

       mnuFile.addSeparator();
       JMenuItem menuItem_5 = mnuFile.add( new actExit());
       menuItem_5.setText("Quitter");

       
       menuBar.add(mnuFile);
      
       // Définition du menu Node
       JMenu mnNode = new JMenu("Modifier");
       mnNode.add( new actNodeFichier() );
       mnNode.addSeparator();
       menuBar.add(mnNode);
		
		//Menu arbre
		JMenu mnManageTree = new JMenu("Arbre");
		JMenuItem menuMoveUp = mnManageTree.add(new actUpNode());
		menuMoveUp.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_U, InputEvent.SHIFT_DOWN_MASK));
		JMenuItem menuItem_2 = mnManageTree.add(new actDownNode());
		menuItem_2.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D, InputEvent.SHIFT_DOWN_MASK));
		mnManageTree.addSeparator();
		mnManageTree.add(new actExpandAll());
		mnManageTree.add(new actExpandNode());
		mnManageTree.addSeparator();
		mnManageTree.add(new actCollapseAll());
		mnManageTree.add(new actCollapseNode());
		mnManageTree.addSeparator();
		JMenuItem menuItem_1 = mnManageTree.add(new actDeleteNode());
		menuItem_1.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_D, InputEvent.CTRL_DOWN_MASK));
		mnNode.add(mnManageTree);
		mnNode.addSeparator();
		 
		//Définition Evaluer
	    JMenu mnEvaluer = new JMenu("Evaluer");
	    mnEvaluer.add(new actEvalueTrue());
	    mnEvaluer.add(new actEvalueFalse());
	    mnEvaluer.addSeparator();
	    mnEvaluer.add(new actAttribut());
	    mnEvaluer.addSeparator();
	    mnEvaluer.add(new actAllContent());
	    mnNode.add(mnEvaluer);
	    mnNode.addSeparator();
	    
	   //Les titres pour la représentation
	    JMenu mnLesTitres= new JMenu("Les titres");
	    mnNode.add(mnLesTitres);
	    JMenuItem mnTitre1 = mnLesTitres.add(new actTitre1());
	    mnTitre1.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_1, InputEvent.SHIFT_DOWN_MASK));
	    JMenuItem mnTitre2 = mnLesTitres.add(new actTitre2());
	    mnTitre2.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_2, InputEvent.SHIFT_DOWN_MASK));
	    JMenuItem mnTitre3 = mnLesTitres.add(new actTitre3());
	    mnTitre3.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_3, InputEvent.SHIFT_DOWN_MASK));
	    
       
    // Définition du menu déroulant "Création évaluation" et de son contenu
       JMenu mnuExercice = new JMenu( "Evaluer les fichiers des étudiants" );
       mnuExercice.setMnemonic( 'N' );
       mnuExercice.add(new actEvaluer());
       
       menuBar.add(mnuExercice);

       // Définition du menu déroulant "Help" et de son contenu
       JMenu mnuHelp = new JMenu( "Aides" );
       mnuHelp.setMnemonic( 'H' );
       mnuHelp.add( new actAPropos());
       mnuHelp.addSeparator();
       mnuHelp.add( new actDocumentation());
       mnuHelp.addSeparator();
       mnuHelp.add( new actTutoriels());
       mnuHelp.addSeparator();
       mnuHelp.add( new actLicence());
       
       menuBar.add( mnuHelp );
       
       return menuBar;
   }

   /**
    *  Methode de construction de la barre d'outils/</br>
    */
   private void createToolBar() {
       toolBarPrincipal = new JToolBar();
       toolBarPrincipal.setFloatable(true);
       toolBarPrincipal.setRollover(true);

       toolBarPrincipal.setName("outils principaux");
       
       JButton btnChargeEvaluation = toolBarPrincipal.add( new actOpenBaseEvaluation() );
       btnChargeEvaluation.setIcon(new ImageIcon(create.class.getResource("/resources/BaseEvaluations.png")));
       btnChargeEvaluation.setHideActionText(true);
       toolBarPrincipal.add(btnChargeEvaluation);
       
       JButton btnSaveEvaluation = toolBarPrincipal.add( new actSaveEvaluation() );
       btnSaveEvaluation.setIcon(new ImageIcon(create.class.getResource("/resources/saveEvaluation.png")));
       btnSaveEvaluation.setHideActionText(true);
       toolBarPrincipal.add(btnSaveEvaluation);
       
       toolBarPrincipal.addSeparator();
       
       JButton btnNewFichierAnalyse = toolBarPrincipal.add( new actNewFichierAnalyse() );

       btnNewFichierAnalyse.setIcon(new ImageIcon(create.class.getResource("/resources/fichierODF.png")));
       btnNewFichierAnalyse.setHideActionText(true);
       toolBarPrincipal.add(btnNewFichierAnalyse);
       
       toolBarPrincipal.addSeparator();
       
       buttonEvaluate = toolBarPrincipal.add( new actEvaluer() );
       buttonEvaluate.setIcon(new ImageIcon(create.class.getResource("/resources/versevaluate.png")));
       
       toolBarPrincipal.addSeparator();
       
       JButton btnAfficheInformationFichierAnalyse = toolBarPrincipal.add( new actAfficheInformationFichierAnalyse() );

       btnAfficheInformationFichierAnalyse.setIcon(new ImageIcon(create.class.getResource("/resources/fichierAnalyseInfo.png")));
       btnAfficheInformationFichierAnalyse.setHideActionText(true);
       toolBarPrincipal.add(btnAfficheInformationFichierAnalyse);
       
       JButton btnNodeFichier = toolBarPrincipal.add( new actNodeFichier() );

       btnNodeFichier.setIcon(new ImageIcon(create.class.getResource("/resources/nodeFichier.png")));
       btnNodeFichier.setHideActionText(true);
       toolBarPrincipal.add(btnNodeFichier);
       
       JButton btnSetting = toolBarPrincipal.add( new actSetting());
       btnSetting.setIcon(new ImageIcon(create.class.getResource("/resources/setting.png")));
       toolBarPrincipal.add(btnSetting);
       
       toolBarPrincipal.addSeparator();
       
       JButton btnEvaluerTrue = toolBarPrincipal.add( new actEvalueTrue() );

       btnEvaluerTrue.setIcon(new ImageIcon(create.class.getResource("/resources/evaluertrue.png")));
       btnEvaluerTrue.setHideActionText(true);
       toolBarPrincipal.add(btnEvaluerTrue);
       
       JButton btnEvaluerFalse = toolBarPrincipal.add(new actEvalueFalse() );

       btnEvaluerFalse.setIcon(new ImageIcon(create.class.getResource("/resources/evaluerfalse.png")));
       btnEvaluerFalse.setHideActionText(true);
       toolBarPrincipal.add(btnEvaluerFalse);
       
       JButton btnEvaluerTouteLaBrancheEtLesEnfantTrue = toolBarPrincipal.add( new actEvaluerTousEnfantsTrue() );

       btnEvaluerTouteLaBrancheEtLesEnfantTrue.setIcon(new ImageIcon(create.class.getResource("/resources/evaluertouslesenfants.png")));
       btnEvaluerTouteLaBrancheEtLesEnfantTrue.setHideActionText(true);
       toolBarPrincipal.add(btnEvaluerTouteLaBrancheEtLesEnfantTrue);
       
       JButton btnEvaluerTouteLaBrancheEtLesEnfantFalse = toolBarPrincipal.add( new actEvaluerTousEnfantsFalse() );

       btnEvaluerTouteLaBrancheEtLesEnfantFalse.setIcon(new ImageIcon(create.class.getResource("/resources/evaluertouslesenfantsfaux.png")));
       btnEvaluerTouteLaBrancheEtLesEnfantTrue.setHideActionText(true);
       toolBarPrincipal.add(btnEvaluerTouteLaBrancheEtLesEnfantFalse);
       
       toolBarPrincipal.addSeparator();
       
       
       JButton btnAttribut = new JButton(new actAttribut());
       btnAttribut.setText("");
       btnAttribut.setIcon(new ImageIcon(create.class.getResource("/resources/attribut.png")));
       toolBarPrincipal.add(btnAttribut);
       
       toolBarPrincipal.addSeparator();
       
       JButton btnTotalPoint = new JButton(new actTotalPoint());

       btnTotalPoint.setToolTipText("Nombre de point total dans l'exercice.");
       btnTotalPoint.setText("");
       btnTotalPoint.setIcon(new ImageIcon(create.class.getResource("/resources/totalpoint.png")));
       toolBarPrincipal.add(btnTotalPoint);
       
       JButton btnTotalPointNode = toolBarPrincipal.add( new actTotalPointNode() );
       btnTotalPointNode.setIcon(new ImageIcon(create.class.getResource("/resources/totalpointnode.png")));
       btnTotalPointNode.setHideActionText(true);
       toolBarPrincipal.add(btnTotalPointNode);
       
       toolBarPrincipal.addSeparator();
	   
       JButton btnAbout =  toolBarPrincipal.add( new actAbout() );
       btnAbout.setIcon(new ImageIcon(create.class.getResource("/resources/apropos.png")));
       if(commandes.newVersion)  btnAbout.setIcon(new ImageIcon(create.class.getResource("/resources/apropos_new.png")));
       btnAbout.setHideActionText( true );
       toolBarPrincipal.add(btnAbout);
       
       
       JButton btnNewButton = toolBarPrincipal.add( new actDocumentation());
       btnNewButton.setIcon(new ImageIcon(create.class.getResource("/resources/documentation.png")));
       btnNewButton.setHideActionText(true);
       toolBarPrincipal.add(btnNewButton);
       
       toolBarPrincipal.addSeparator();
       
       JButton buttonExit = toolBarPrincipal.add( new actExit() );

       buttonExit.setHideActionText( true );
   }

   
   
   
   /** 
    * Construction du Tree avec le node sujet.
	*/
	public static void constructionTree() {
		
		Run.parentAndLevel(commandes.sujet, commandes.sujet, 0);
		
	    DefaultMutableTreeNode root = null;
	    
	    commandes.tree.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
	    commandes.tree.setExpandsSelectedPaths(true);
	    commandes.tree.setInvokesStopCellEditing(true);
	    
	    tree.setExpandsSelectedPaths(true);
	    tree.setInvokesStopCellEditing(true);
	    
	    //Construction si c'est un fichier d'analyse
	    if(commandes.sujet.getNomElt().equals("fichier")) {
	    		    	
	    	root = new DefaultMutableTreeNode(commandes.sujet,true);
	    	
	    	root = addNodeMutable(commandes.sujet, root);
    	
		    commandes.tree = new JTree(root);
		    
		    tree.setCellRenderer(new MyTreeCellRenderer());
		    
		    tree.setModel(commandes.tree.getModel()) ;
		    
		    refreshLabelInfo();
		    
	    }

	}
	
	/**
	 * Rafraichi le label info contenant le nm du fichier d'analyse.
	 */
	private static void refreshLabelInfo() {
	    //Mise à jour du label info
        if(commandes.sujet.getAttributs().get("analysis_filename")!=null) {
        	lblInfo.setText(commandes.sujet.getAttributs().get("analysis_filename"));
        }else {
        	 lblInfo.setText("fichier d'analyse");
        }
	}
	
	/**
	 * Permet la construction du tree.
	 * @param nod
	 * @param parent
	 * @return
	 */
	private static DefaultMutableTreeNode addNodeMutable(node nod, DefaultMutableTreeNode parent) {
		if(nod!=null) {
			DefaultMutableTreeNode node1 = null;
			
			for(int i = 0 ; i < nod.getNodes().size(); i++) {
				// Le node setting ne doit pas s'afficher dans le JTree
				if(!nod.getNodes().get(i).getNomElt().equals("setting")) {
				
					 node1 = new DefaultMutableTreeNode(nod.getNodes().get(i));
					 addNodeMutable(nod.getNodes().get(i), node1);
					 parent.add(node1);
				}
			}
		}
		return parent;
	}
	
	/**
	 * Lecture du fichier déjà chargé.</br>
	 */
	private static void lectureFichierDejaCharger() {
		if(commandes.fichierAnalyseValide) {
			tree.setVisible(true);
       		analyseWriter.fenetres.create.constructionTree();
      		analyseWriter.fenetres.create.getTextNodeSelect().afficheChargementFichierAnalyse();
      		analyseWriter.fenetres.create.getButtonEvaluate().setEnabled(true);
      		analyseWriter.fenetres.create.getTextNodeSelect().afficheChargementFichierAnalyse();
      		
      		btnevalNameLegacyStyleTrue.setEnabled(false);
			btnanalyseStyletrue.setEnabled(false);
			btnAllContent.setEnabled(false);
			btnEvalSautPageColonnetrue.setEnabled(false);
			btnEvalNameNodetrue.setEnabled(false);
			btnEvalFormatageDirecttrue.setEnabled(false);
			btnEvalPlacementtrue.setEnabled(false);
			btnEvalFirstChildtrue.setEnabled(false);
			btnEvalLastChildtrue.setEnabled(false);
			btnEvalAncrageNumeroAbsoluePagetrue.setEnabled(false);
			btnEvalPasParagrapheVidetrue.setEnabled(false);
			btnEvalNamePagetrue.setEnabled(false);
			btnEvalNumeroPagetrue.setEnabled(false);
			btnEvalNumeroAbsoluePagetrue.setEnabled(false);
			btnEvalEnteteActivetrue.setEnabled(false);
			btnEvalEntetePasActivetrue.setEnabled(false);
			btnEvalPiedPageActivetrue.setEnabled(false);
			btnEvalPiedPagePasActivetrue.setEnabled(false);
			btnEvalTABAlignementAGauchetrue.setEnabled(false);
			btnEvalTABStyleLeaderDefaulttrue.setEnabled(false);
			btnEvaluerATraversAnalyseStyletrue.setEnabled(false);
			btnEvalNameInitialCreator.setEnabled(false);
			btnEvalNameCreator.setEnabled(false);
			btnEvalNameSequence.setEnabled(false);
			btnEvalTextUserDefined.setEnabled(false);
			btnEvalNombreParagraphe.setEnabled(false);
      		
      		
		}else {
       		analyseWriter.fenetres.create.getTextNodeSelect().setContentType("text/plain");
       	}
	}
	
	
	public static JTree getTree() {
		return tree;
	}
	
	
	public static void setTree(TreeModel newModel) {
		tree.setModel(newModel);
	}
	

	public static DefaultMutableTreeNode getSelectNode() {
		return selectNode;
	}
	
	

	public static afficheText getTextNodeSelect() {
		return textNodeSelect;
	}


	
	 public static JButton getButtonEvaluate() {
		return buttonEvaluate;
	}

	public static void expandAll() {
		Enumeration<?> topLevelNodes = ((TreeNode) tree.getModel().getRoot()).children();
		while(topLevelNodes.hasMoreElements()) {
			DefaultMutableTreeNode N = (DefaultMutableTreeNode) topLevelNodes.nextElement();
			tree.expandPath(new TreePath(N.getPath()));
			expandNode( N);
		}
	}
	
	public static void collapseAll() {
		Enumeration<?> topLevelNodes = ((TreeNode) tree.getModel().getRoot()).children();
		while(topLevelNodes.hasMoreElements()) {
			DefaultMutableTreeNode N = (DefaultMutableTreeNode) topLevelNodes.nextElement();
			tree.collapsePath(new TreePath(N.getPath()));
			collapseNode(N);
		}
	}
	
	public static void expandNode(DefaultMutableTreeNode N) {
		Enumeration<?> topLevelNodes = ((TreeNode) N).children();
		while(topLevelNodes.hasMoreElements()) {
			DefaultMutableTreeNode N1 = (DefaultMutableTreeNode) topLevelNodes.nextElement();
			tree.expandPath(new TreePath(N1.getPath()));
			expandNode(N1);
		}
	}
	
	public static void collapseNode(DefaultMutableTreeNode N) {
		Enumeration<?> topLevelNodes = ((TreeNode) N).children();
		while(topLevelNodes.hasMoreElements()) {
			DefaultMutableTreeNode N1 = (DefaultMutableTreeNode) topLevelNodes.nextElement();
			tree.collapsePath(new TreePath(N1.getPath()));
			collapseNode( N1 );
		}
		tree.collapsePath(new TreePath(N.getPath()));
	}

	
	public static void positionScrollDebut() {
		// Positionne le curseur au début du texte pour que le JScrollPane affiche le haut
        SwingUtilities.invokeLater(() -> {
        	textNodeSelect.setCaretPosition(0);
            verticalScrollBar.setValue(verticalScrollBar.getMinimum());
        });
	}


	
	
	
}





