package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalNameSequenceOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le nom de la variable de séquence" ); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnamesequencemini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalNameSequence",
				"<html><p>Si ce node contient le nom de la variable de séquence <br>"
						+ "<i>(ex. création d'une catégorie)</i>, alors l'étudiant obtiendra <br>"
						+ "les points ci-dessous.</p><br>"
						+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
						+ "d'évaluation evalNameSequence</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnamesequence.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		}
	}
