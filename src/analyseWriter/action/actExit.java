package analyseWriter.action;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;

import analyseWriter.MEPTL.commandes;
import analyseWriter.fenetres.baseDonneesEvaluations;
import analyseWriter.fenetres.baseDonneesListesEtudiants;
import analyseWriter.fenetres.create;
import analyseWriter.fenetres.evaluate;
import analyseWriter.fenetres.mainApp;

public class actExit extends AbstractAction {

	{
        putValue( Action.NAME, "Quitter" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/exitmini.png")) );
        putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/exit.png")) );
        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_Q );
        putValue( Action.SHORT_DESCRIPTION, "Quitter (CRTL+Q)" );
        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_Q, KeyEvent.CTRL_DOWN_MASK ) ); 
    }
	
	/**
	 * Fermeture de l'application analyseWriter.
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		int H = 0;
		if(commandes.evaluationChargeEnMemoire!=null) H=commandes.evaluationChargeEnMemoire.hashCode();
		
		if(H==commandes.hashCodeEvaluationSave){
			
			 // Définir les dimensions de la boîte de dialogue
            int dialogWidth = 420;
            int dialogHeight = 260;
			
			 // Chargement de l'icône personnalisée
	        ImageIcon customIcon = new ImageIcon(create.class.getResource("/resources/bye-bye.png"));

	        // Création du panneau pour contenir l'image
	        JPanel panel = new JPanel(new BorderLayout());
	        JLabel labelImage = new JLabel(customIcon, JLabel.CENTER);
			
	        // Ajouter l'image au panneau
	        panel.add(labelImage, BorderLayout.CENTER);
	        
	     // Définir les boutons personnalisés
            JButton buttonYes = new JButton("Quitter");
            JButton buttonNo = new JButton("Annuler");

            // Ajout des boutons à un panneau
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(buttonYes);
            buttonPanel.add(buttonNo);

            // Ajouter le panneau de boutons au panneau principal
            panel.add(buttonPanel, BorderLayout.SOUTH);

            // Affichage de la boîte de dialogue
            JDialog dialog = new JDialog();
            dialog.setTitle("Quitter");
            dialog.setModal(true);
            dialog.setContentPane(panel);
            dialog.setSize(dialogWidth, dialogHeight);
            dialog.setResizable(false);
            dialog.setLocationRelativeTo(null); // Pour centrer la boîte de dialogue à l'écran

            // Définir le bouton par défaut
            dialog.getRootPane().setDefaultButton(buttonYes);
            
            // Actions des boutons
            buttonYes.addActionListener((ActionEvent evt) -> {
            	baseDonneesListesEtudiants.ferme(false);
                baseDonneesEvaluations.ferme();
                create.fermeCreate();
                evaluate.ferme();
                mainApp.ferme();
                dialog.dispose();
                System.exit(0); // Fermer l'application
            });

            buttonNo.addActionListener((ActionEvent evt) -> {
                System.out.println("L'utilisateur a choisi de ne pas quitter.");
                dialog.dispose();
            });

            // Afficher la boîte de dialogue
            dialog.setVisible(true);
	        
            // Placer le focus sur le bouton "Oui"
            SwingUtilities.invokeLater(() -> buttonYes.requestFocusInWindow());
	    
	        
    	}else{
    		
    		 // Définir les dimensions de la boîte de dialogue
            int dialogWidth = 420;
            int dialogHeight = 260;
			
			 // Chargement de l'icône personnalisée
	        ImageIcon customIcon = new ImageIcon(create.class.getResource("/resources/enregistrer_modifications.png"));

	        // Création du panneau pour contenir l'image
	        JPanel panel = new JPanel(new BorderLayout());
	        JLabel labelImage = new JLabel(customIcon, JLabel.CENTER);
			
	        // Ajouter l'image au panneau
	        panel.add(labelImage, BorderLayout.CENTER);
	        
	     // Définir les boutons personnalisés
            JButton buttonYes = new JButton("Quitter");
            JButton buttonNo = new JButton("Annuler");
            JButton buttonSave = new JButton("Enregistrer puis quitter");

            // Ajout des boutons à un panneau
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(buttonSave);
            buttonPanel.add(buttonYes);
            buttonPanel.add(buttonNo);
            

            // Ajouter le panneau de boutons au panneau principal
            panel.add(buttonPanel, BorderLayout.SOUTH);

            // Affichage de la boîte de dialogue
            JDialog dialog = new JDialog();
            dialog.setTitle("Quitter");
            dialog.setModal(true);
            dialog.setContentPane(panel);
            dialog.setSize(dialogWidth, dialogHeight);
            dialog.setResizable(false);
            dialog.setLocationRelativeTo(null); // Pour centrer la boîte de dialogue à l'écran
            
            // Définir le bouton par défaut
            dialog.getRootPane().setDefaultButton(buttonSave);
            
            // Actions des boutons
            buttonYes.addActionListener((ActionEvent evt) -> {
            	baseDonneesListesEtudiants.ferme(false);
                baseDonneesEvaluations.ferme();
                create.fermeCreate();
                evaluate.ferme();
                mainApp.ferme();
                dialog.dispose();
                System.exit(0); // Fermer l'application
            });

            buttonNo.addActionListener((ActionEvent evt) -> {
                System.out.println("L'utilisateur a choisi de ne pas quitter.");
                dialog.dispose();
            });

            buttonSave.addActionListener((ActionEvent evt) -> {
                System.out.println("L'utilisateur a choisi d'enregistrer.");
                // Appeler l'action d'enregistrement
                new actSaveEvaluation().actionPerformed(null);
                baseDonneesEvaluations.ferme();
	            create.fermeCreate();
	            evaluate.ferme();
                dialog.dispose();
	            System.exit(0);
            });

            // Afficher la boîte de dialogue
            dialog.setVisible(true);
            
            // Placer le focus sur le bouton "Save"
            SwingUtilities.invokeLater(() -> buttonSave.requestFocusInWindow());
    	}
	}

}
