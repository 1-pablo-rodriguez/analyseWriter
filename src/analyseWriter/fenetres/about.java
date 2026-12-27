package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JEditorPane;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import analyseWriter.MEPTL.HTML_licence;
import analyseWriter.MEPTL.commandes;

public final class about extends JFrame {
	
	private static about instance;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Create the application.
	 */
	public about() {
		initialize();
		setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		setResizable(false);
		setTitle(commandes.Titre);
		setLocation(100, 100);
		setSize(530,415);
		int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		getContentPane().setLayout(null);
		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		setIconImage(img.getImage());
		
		JPanel contentPane = (JPanel) getContentPane();
		
		JLabel lblNewLabelTitre = new JLabel();
		ImageIcon img2 = new ImageIcon(getClass().getResource("/resources/accueil.png") );
		if(commandes.newVersion) {
			img2 = new ImageIcon(getClass().getResource("/resources/accueil_new_version.png") );
		}
		
		lblNewLabelTitre.setIcon(img2);
		lblNewLabelTitre.setHorizontalAlignment(SwingConstants.LEFT);
		lblNewLabelTitre.setFont(new Font("Pacifico", Font.PLAIN, 26));
		lblNewLabelTitre.setBounds(0, 0, 514, 126);
		contentPane.add(lblNewLabelTitre);
		
		JLabel lblNewLabelVersion = new JLabel("<HTML><B><U>Version  :</U></B>  " + commandes.version + " "+ commandes.branch + "</HTML>");
		lblNewLabelVersion.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabelVersion.setBounds(20, 145, 240, 20);
		contentPane.add(lblNewLabelVersion);
		
		JLabel lblNewLabelAnnee = new JLabel("<HTML><B><U>Version  :</U></B>  " + commandes.version + " "+ commandes.branch + "</HTML>");
		lblNewLabelAnnee.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblNewLabelAnnee.setBounds(20, 163, 240, 20);
		contentPane.add(lblNewLabelAnnee);
		
		JLabel lblCredit = new JLabel("<HTML><U>Crédit</U></HTML>");
		lblCredit.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 14));
		lblCredit.setBounds(20, 256, 112, 20);
		getContentPane().add(lblCredit);
		
		
		JLabel lblNewLabelAuteur = new JLabel("<html><p><b>Pablo Rodriguez</b><br><i>Enseignant d'informatique - TICE<br>Université d'Artois</i></p></html>");
		lblNewLabelAuteur.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblNewLabelAuteur.setBounds(20, 275, 250, 55);
		contentPane.add(lblNewLabelAuteur);
		
		JLabel lblCommentaire = new JLabel("<HTML>Outil permettant l’évaluation des fichiers réalisés par des étudiants avec un traitement de texte au format ODF.</html>");
		lblCommentaire.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblCommentaire.setHorizontalAlignment(SwingConstants.LEFT);
		lblCommentaire.setVerticalAlignment(SwingConstants.TOP);
		lblCommentaire.setBounds(20, 212, 472, 46);
		getContentPane().add(lblCommentaire);
		
		JLabel lblLicence = new JLabel("<HTML><B><U>Licence : GNU GLP 3.0</U></B>  </HTML>");
		lblLicence.setFont(new Font("Tahoma", Font.PLAIN, 14));
		lblLicence.setBounds(305, 249, 187, 35);
		getContentPane().add(lblLicence);
		
		JButton btnNewButton = new JButton("<html><p {text-align: center;}>Les versions <br>du logiciel</p><html>");
		if(commandes.newVersion) {
			btnNewButton.setText("<html><p {text-align: center;}>Nouvelle version<br>"+commandes.nameNewVersion +"</p><html>");
		}
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 try { 
			         String url = "https://forge.chapril.org/pablo/analyseWriter/releases";
			         java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
			       }
			       catch (java.io.IOException e1) {
			           System.out.println(e1.getMessage());
			       }
				
			}
		});
		btnNewButton.setBounds(270, 146, 222, 55);
		getContentPane().add(btnNewButton);
		
		JLabel lblGPL3 = new JLabel("");
		lblGPL3.setHorizontalAlignment(SwingConstants.CENTER);
		lblGPL3.setIcon(new ImageIcon(getClass().getResource("/resources/GPLv3.png")));
		lblGPL3.setBounds(315, 271, 139, 59);
		getContentPane().add(lblGPL3);
		
		JLabel lblNewVersion = new JLabel("");
		lblNewVersion.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewVersion.setForeground(new Color(255, 0, 0));
		if(commandes.newVersion) {
			lblNewVersion.setText("Nouvelle version : " + commandes.nameNewVersion);
		}
		lblNewVersion.setBounds(20, 151, 240, 37);
		getContentPane().add(lblNewVersion);
		
		JButton btnLicence = new JButton("Licence");
		btnLicence.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					 showLicenceFrame();   
			}
		});
		btnLicence.setBounds(270, 330, 222, 23);
		getContentPane().add(btnLicence);
		
	}

	public static about getInstance() {
        if (instance == null) {
            instance = new about();
        }
        instance.setVisible(true);
        return instance;
    }
	
	
	
	
	 private void showLicenceFrame() {
	        // Créer une nouvelle fenêtre pour afficher la licence
	        JFrame licenceFrame = new JFrame("GNU GPL 3.0 Licence");
	        licenceFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        licenceFrame.setSize(600, 400);
	        
	        // Créer un JEditorPane pour afficher le contenu HTML
	        JEditorPane editorPane = new JEditorPane();
	        editorPane.setEditable(false);
	        
	        
			// Afficher le contenu dans le JEditorPane
			editorPane.setContentType("text/html");
			editorPane.setText(HTML_licence.getlicence());
			
	        // Ajouter le JEditorPane à un JScrollPane pour permettre le défilement
	        JScrollPane scrollPane = new JScrollPane(editorPane);
	        
	        // Ajouter le JScrollPane à la fenêtre
	        licenceFrame.getContentPane().add(scrollPane, BorderLayout.CENTER);
	        licenceFrame.setVisible(true);
	        
	        
	        SwingUtilities.invokeLater(() -> {
	        	editorPane.setCaretPosition(0);
	        });
	        
	    }
	 
	 public static void positionScrollDebut() {
			// Positionne le curseur au début du texte pour que le JScrollPane affiche le haut
	       
		}
	 
	}
	

