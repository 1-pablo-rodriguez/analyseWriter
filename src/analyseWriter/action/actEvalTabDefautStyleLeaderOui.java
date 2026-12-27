package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalTabDefautStyleLeaderOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer les caractères de remplissage par défaut de la tab." ); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evaltabstyleleadermini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalTABStyleLeaderDefault",
				"<html><p>Si ce node dans le fichier de l'étudiant ne contient pas le node<br>"
						+ "<i>style:leader-text</i> (remplissage des caractères par défaut),<br>"
						+ "alors l'étudiant obtiendra les points ci-dessous.</p><br>"
						+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
						+ "d'évaluation evalTABStyleLeaderDefault</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evaltabstyleleader.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
