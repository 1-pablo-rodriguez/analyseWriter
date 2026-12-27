package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalAncrageNumeroAbsoluePageOui extends AbstractAction{
	{
        putValue( Action.NAME, "Node de la page de numéro absolue." );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer l'appartenance du node à la page de numéro absolue" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnumeropageancragemini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalAncrageNumeroAbsoluePage",
				"<html><p>Si le node dans le fichier de l'étudiant est sur la même page de<br>"
				+ "numéro absolue, alors l'étudiant obtiendra les points ci-dessous.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalAncrageNumeroAbsoluePage.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnumeropageancrage.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}
}
