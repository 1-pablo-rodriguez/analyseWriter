package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalNameNodeOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer la présence de ce node" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer la présence de ce node." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnodemini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalNameNode",
				"<html><p>Si ce node est présent dans le fichier de l'étudiant alors<br>"
						+ "l'étudiant obtiendra les points ci-dessous.</p><br>"
						+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
						+ "d'évaluation evalNameNode.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnode.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
	}

}
