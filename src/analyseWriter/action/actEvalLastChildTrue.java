package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalLastChildTrue extends AbstractAction{
	{
        putValue( Action.NAME, "Le dernier node" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer si le node est le dernier enfant.");
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/dernierenfantmini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalLastChild",
				"<html><p>Si ce node est le dernier node dans le fichier de l'étudiant alors<br>"
						+ "l'étudiant obtiendra les points ci-dessous.</p><br>"
						+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
						+ "d'évaluation evalLastChild</p></html>",
				 new ImageIcon(create.class.getResource("/resources/dernierenfant.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
