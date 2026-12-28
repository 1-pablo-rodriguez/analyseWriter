package analyseWriter.fenetres;

import java.awt.Color;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Paths;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import analyseWriter.MEPTL.commandes;
import analyseWriter.OnLineVersions.verificationNewVersion;
import analyseWriter.action.actAbout;
import analyseWriter.action.actExit;
import analyseWriter.baseEvaluations.CreerBaseParDefautEvaluation;
import analyseWriter.baseEvaluations.recupeNodeBaseEvaluations;
import analyseWriter.baseEvaluations.validatorBaseEvaluation;
import analyseWriter.baseListesEtudiants.CreerBaseParDefautListesEtudiants;

public final class mainApp extends JFrame {

	private static final long serialVersionUID = 1L;

		
		private static JButton btnCreate;
		private static JButton actCharge;
		public static boolean isDispose = true;
		private static mainApp instance;
		 
		/**
		 * Launch the application.
		 */
		public static void main(String[] args) {
			getInstance();
		}
		
		public static mainApp getInstance() {
	        if (isDispose) {
	            instance = new mainApp();
	        }
	        instance.setVisible(true);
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
		 * Initialize the contents of the frame.
		 */
		public mainApp() {
			
			// Configurer l'arrière-plan et la taille de la police des tooltips globalement
	        UIManager.put("ToolTip.background", Color.YELLOW);
	        UIManager.put("ToolTip.font", new Font("SansSerif", Font.BOLD, 14));
	        UIManager.put("ToolTip.initialDelay", 500);  // Délai avant d'afficher le tooltip (500 ms)
	        UIManager.put("ToolTip.dismissDelay", 9000); // Durée d'affichage du tooltip (8 500 ms)
			
			
			try {
				new verificationNewVersion();
			}catch (Exception e) {
				System.out.println("Pas de connexion internet.");
			}		
			
			Boolean LaBaseEvaluationsExiste = false;
			Boolean LabaseListesEtudiantsExiste = false;
			
			try {
				LaBaseEvaluationsExiste = new CreerBaseParDefautEvaluation().isExist();
				LabaseListesEtudiantsExiste = new CreerBaseParDefautListesEtudiants().isExist();
				if(!LaBaseEvaluationsExiste) {
					String message = "";
					if(!LaBaseEvaluationsExiste) message = message + "<html>Une nouvelle base des évaluation a été créée.</p>"
							+ "<p>La base se trouve dans le dossier de l'application.</p></html>";
					if (!message.isEmpty()) {
					    JOptionPane.showMessageDialog(null, message, "Message", JOptionPane.INFORMATION_MESSAGE);
					}
				}
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, "La base n’a pas pu être ouverte.\n" + e.getMessage(),
						"Base des évaluations", JOptionPane.ERROR_MESSAGE);
				e.printStackTrace();
			}
			
			
			
			
//			frmEvalwriter = new JFrame();
			setResizable(false);
			setBounds(100, 100, 530, 420);
			int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
			int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
			setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
			
			
			setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
			getContentPane().setLayout(null);
			ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
			setIconImage(img.getImage());
			
			btnCreate = new JButton("Créer ou modifier un fichier d'analyse");
			btnCreate.setToolTipText("<html>Création et/ou modification d'un fichier d'analyse d'une évaluation.</html>");
			btnCreate.setHorizontalAlignment(SwingConstants.LEFT);
			btnCreate.setIcon(new ImageIcon(mainApp.class.getResource("/resources/fichierAnalyseModif.png")));
			btnCreate.setFont(new Font("Arial", Font.BOLD, 16));
//			btnCreate.addActionListener(this);
				
			btnCreate.setBounds(10, 208, 494, 60);
			getContentPane().add(btnCreate);
			
			actCharge = new JButton("Evaluer les fichiers des étudiants");
			actCharge.setToolTipText("<html>Chargement d'une évaluation présente dans la base<br>pour réaliser l'évaluation des fichiers des étudiants.</html>");
			if(!LabaseListesEtudiantsExiste) actCharge.setText("Evaluer les fichiers des étudiants*");
			actCharge.setHorizontalAlignment(SwingConstants.LEFT);
			actCharge.setIcon(new ImageIcon(mainApp.class.getResource("/resources/evaluate.png")));
			actCharge.setBackground(SystemColor.inactiveCaption);
			actCharge.setFont(new Font("Arial", Font.BOLD, 16));
			actCharge.setBounds(10, 137, 494, 60);
			getContentPane().add(actCharge);
			if(LaBaseEvaluationsExiste) {
				actCharge.setEnabled(!validatorBaseEvaluation.isVide());
			}else {
				actCharge.setEnabled(LaBaseEvaluationsExiste);
			}
			
			JLabel lblNewLabel = new JLabel();
			ImageIcon img2 = new ImageIcon(getClass().getResource("/resources/accueil.png") );
			if(commandes.newVersion) {
				img2 = new ImageIcon(getClass().getResource("/resources/accueil_new_version.png") );
			}
			
			lblNewLabel.setIcon(img2);
			lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
			lblNewLabel.setFont(new Font("Pacifico", Font.PLAIN, 26));
			lblNewLabel.setBounds(0, 0, 514, 126);
			getContentPane().add(lblNewLabel);
			
			JButton btnNewButton = new JButton(new actAbout());
			btnNewButton.setText("Verif. version");
			btnNewButton.setToolTipText("<html>Avez-vous la dernière version ?<br>Visitez la forge du logiciel sur forge.chapril.org</html>");
			btnNewButton.setHorizontalAlignment(SwingConstants.LEFT);
			btnNewButton.setFont(new Font("Arial", Font.PLAIN, 14));
			btnNewButton.setIcon(new ImageIcon(mainApp.class.getResource("/resources/apropos.png")));
			btnNewButton.setBounds(10, 279, 242, 60);
			getContentPane().add(btnNewButton);
			
			JButton btnTutoriels = new JButton();
			btnTutoriels.setText("Documentation");
			btnTutoriels.setToolTipText("<html>Une petite documentation pour bien démarrer.</html>");
			btnTutoriels.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					 try { 
				         String url = "https://sites.google.com/view/analyseWriter";
				         java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
				       }
				       catch (java.io.IOException e1) {
				           System.out.println(e1.getMessage());
				       }
					System.out.println( "Affiche les tutoriels." );
				}
			});
			btnTutoriels.setIcon(new ImageIcon(mainApp.class.getResource("/resources/documentation.png")));
			btnTutoriels.setHorizontalAlignment(SwingConstants.LEFT);
			btnTutoriels.setFont(new Font("Arial", Font.PLAIN, 14));
			btnTutoriels.setBounds(262, 279, 242, 60);
			getContentPane().add(btnTutoriels);
			
			JLabel lblpath = new JLabel(Paths.get("").toAbsolutePath().toString());
			lblpath.setFont(new Font("Tahoma", Font.PLAIN, 9));
			lblpath.setBounds(10, 340, 494, 30);
			getContentPane().add(lblpath);
			
			actCharge.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					new recupeNodeBaseEvaluations();
					if(commandes.evaluationsBase!=null) {
						new chargeBaseAuDemarrage();
						dispose();
					}else {
						evaluate.getInstance();
						dispose();
					}
				}
			});
			
			btnCreate.addActionListener(new ActionListener(){
				public void actionPerformed(ActionEvent e) {
					create.getInstance();
					dispose();
				}
			});
			
			
			addWindowListener(new java.awt.event.WindowAdapter() {
			    @Override
			    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
			    	 new actExit().actionPerformed(null);
			    }
			});
			
			setTitle(commandes.Titre + " " + commandes.version + " " + commandes.branch);
			
		}

}
