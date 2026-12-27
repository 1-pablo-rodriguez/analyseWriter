package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointInputNombreSansCaseACocher;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalNombreParagraphe extends AbstractAction{

	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer le nombre de paragraphe et de titre." );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le nombre de paragraphe et de titre." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnombreparagraphemini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePointInputNombreSansCaseACocher.showCustominputDialog(nod,"evalnombreparagraphe",
				"<html><p>Si le node de l'étudiant contient le même nombre<br>"
				+ "de paragraphe <b>\"text:p\"</b> et de titre <b>\"text:h\"</b>,<br>"
				+ " alors l'étudiant obtiendra les points ci-dessous.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalnombreparagraphe.</p><br>"
				+ "<p>Le nombre de paragraphe doit être indiqué ci-dessous.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnombreparagraphe.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		
	}

}
