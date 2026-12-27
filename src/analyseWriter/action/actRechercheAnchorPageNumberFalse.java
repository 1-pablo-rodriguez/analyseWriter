package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import cXML.node;

public class actRechercheAnchorPageNumberFalse extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "false" );
        putValue( Action.SHORT_DESCRIPTION, "Ne recherche pas l'image par le numéro de la page." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")));
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		nod.getAttributs().put("recherche_anchor-page-number", "false");
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
	}

}
