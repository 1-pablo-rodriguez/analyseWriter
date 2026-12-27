package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointpourNumeroPageEtStructure;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalPasParagrapheVideOui extends AbstractAction{
	{
        putValue( Action.NAME, "Evaluer l'absence de paragraphe vide" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer l'absence de paragraphe vide" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalpasparagraphevidemini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePointpourNumeroPageEtStructure.showCustominputDialog(nod,"evalPasParagrapheVide",
				"<html><p>Si ce node, dans le fichier de l'étudiant, ne contient pas <br>"
				+ "de paragraphe vide <i>(Empty or blank)<i>, alors l'étudiant <br>"
				+ "obtiendra les points ci-dessous.</p><br>"
				+"<p>Cochez sur la case sur \"Sur toutes les pages\" pour insérer <br>"
				+"ou supprimer la méthode sur toutes les pages.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalPasParagrapheVide.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalpasparagraphevide.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);			
	}
}
