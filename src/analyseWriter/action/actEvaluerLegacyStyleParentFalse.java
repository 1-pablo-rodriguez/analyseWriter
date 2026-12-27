package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import cXML.node;

public class actEvaluerLegacyStyleParentFalse extends AbstractAction{
	{
        putValue( Action.NAME, "Supprime l'évaluation de la présence ou absence du style Parent." );
        putValue( Action.SHORT_DESCRIPTION, "Supprime l'évaluation de la présence ou absence du style Parent." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")) );
    }
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		nod.supprimeAttribut("evalLegacyStyleParentPresent");
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
