package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointpourNumeroPageEtStructure;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalNamePageOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer le nom du style de la page" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le nom du style de la page" ); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnamepagemini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePointpourNumeroPageEtStructure.showCustominputDialog(nod,"evalNamePage",
				"<html><p>Si le node \"page\" dans le fichier de l'étudiant est du <br>"
				+ "même style de page (même nom de la page) que ce node, <br>"
				+ "alors l'étudiant obtiendra les points ci-dessous.</p><br>"
				+"<p>Cochez sur la case sur \"Sur toutes les pages\" pour insérer <br>"
				+"ou supprimer la méthode sur toutes les pages.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalNamePage.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnamepage.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		}
	}	




