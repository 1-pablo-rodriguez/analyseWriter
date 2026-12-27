package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesEvalPlacement;
import cXML.node;

public class actEvalPlacementEnfantNon extends AbstractAction{
	{
        putValue( Action.NAME, "Supprimer évaluer le placement de tous les enfants" );
        putValue( Action.SHORT_DESCRIPTION, "Supprime l'évaluation du placement de tous les enfants" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		for(int i =0 ; i < nod.getNodes().size(); i++) {
			if(listeDesNodesEvalPlacement.isPlacement(nod.getNodes().get(i))) {
				nod.getNodes().get(i).getAttributs().put("evalPlacement", "0");
			}
		} 
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
