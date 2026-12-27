package analyseWriter.fenetres;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import cXML.node;


public class CustomInputDialogSimplePointInputNombreSansCaseACocher {
    public static void showCustominputDialog(node nod, String nameMethod, String explication, ImageIcon icon) {
        Integer initialPoint = 0;
        int nombre = 0;
        String[] nameMethodNombrelePoint ;
        // schémat de l'attribut du node : nameMethod=nameMethod_nombre:point
        if (nod.getAttributs().get(nameMethod) != null) {
        	nameMethodNombrelePoint = nod.getAttributs().get(nameMethod).split(":");
        	if(nameMethodNombrelePoint[1]!=null) initialPoint = Integer.parseInt(nameMethodNombrelePoint[1]);
        	if(nameMethodNombrelePoint[0]!=null) {
        		nameMethodNombrelePoint[0] = nameMethodNombrelePoint[0].replace(nameMethod+"_", "");
        		nombre = Integer.parseInt(nameMethodNombrelePoint[0]);
        	}
       }

        JLabel lblTitre = new JLabel("<html><h2>"+nameMethod+"<h2></html>");
        lblTitre.setForeground(new Color(50,50,200));
        
        JLabel lblExpliaction = new JLabel(explication);
        lblExpliaction.setFont(new Font("Tahoma", Font.BOLD, 12));
        lblExpliaction.setForeground(Color.blue);
        
        JTextField textFieldpoint = new JTextField(String.valueOf(initialPoint), 4);
        textFieldpoint.setFont(new Font("Tahoma", Font.BOLD, 14));
        textFieldpoint.setHorizontalAlignment(SwingConstants.LEFT);
       
        
        JTextField textFieldNombre = new JTextField(String.valueOf(nombre), 4);
        textFieldNombre.setFont(new Font("Tahoma", Font.BOLD, 14));
        textFieldNombre.setHorizontalAlignment(SwingConstants.LEFT);
        
        Object[] message = {
        		lblTitre,
        		lblExpliaction,
        		textFieldNombre,
                "Quel est le nombre de points ?",
                textFieldpoint
        };

        String[] options = {"Ajouter", "Supprimer"};

        int optionSelected = JOptionPane.showOptionDialog(
                null,
                message,
                "Ajouter ou supprimer la méthode " + nameMethod,
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.INFORMATION_MESSAGE, 
                icon, 
                options,
                options[0]);

        if (optionSelected == 0) { // Bouton "Ajouter" sélectionné
            try {
                Integer inputValuePoint = Integer.parseInt(textFieldpoint.getText());
                Integer inputValueNombre= Integer.parseInt(textFieldNombre.getText());
                if(inputValuePoint<0) inputValuePoint=0;
                if(inputValueNombre<0) inputValueNombre=0;
                if(inputValueNombre>0) {
                	 // schémat de l'attribut du node : nameMethod=nameMethod_nombre:point
                	nod.getAttributs().put(nameMethod, nameMethod+"_"+ String.valueOf(inputValueNombre) + ":" + String.valueOf(inputValuePoint));
                }
                else {
                	nod.getAttributs().remove(nameMethod);
                }
           } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Veuillez saisir un entier valide.", "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        } else if (optionSelected == 1) { // Bouton "Supprimer" sélectionné
        	nod.getAttributs().remove(nameMethod);
        } else { 

        }
           
    }
 	
}
