package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalPiedPagePasActive extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer la non activation du pied de page" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/piedpagenonmini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalPiedPagePasActive",
				"<html><p>Si ce node dans le fichier de l'étudiant contient le node<br>"
				+ "<i>style:header-footer-properties</i> (pied de page activé),<br>"
				+ "alors l'étudiant obtiendra les points ci-dessous.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalPiedPagePasActive</p></html>",
				 new ImageIcon(create.class.getResource("/resources/piedpagenon.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);		
	}

}
