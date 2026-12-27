package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalFirstChildTrue extends AbstractAction{
	{
        putValue( Action.NAME, "Le premier node" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer si le node est le premier enfant.");
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/premierenfantmini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalFirstChild",
				"<html><p>Si ce node est le premier node dans le fichier de l'étudiant alors<br>"
				+ "l'étudiant obtiendra les points ci-dessous.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalFirstChild</p></html>",
				 new ImageIcon(create.class.getResource("/resources/premierenfant.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		
	}

}
