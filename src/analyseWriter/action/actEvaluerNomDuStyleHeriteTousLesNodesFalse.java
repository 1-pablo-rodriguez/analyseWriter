package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesAnalyseStyle;
import cXML.node;

public class actEvaluerNomDuStyleHeriteTousLesNodesFalse extends AbstractAction{
	{
        putValue( Action.NAME, "Supprime l'évaluation de tous les noms des styles hérités dans tous les nodes." );
        putValue( Action.SHORT_DESCRIPTION, "Supprime l'évaluation des noms des styles hérités." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		if(nod.getNomElt().equals("page")) {
			supprimeAttribut(nod);
		}
		if(nod.getNomElt().equals("structurepage")) {
			for(int i = 0 ; i < nod.getNodes().size();i++) {
				if(nod.getNodes().get(i).getNomElt().equals("page")) {
					supprimeAttribut(nod.getNodes().get(i));
				}
			}
		}
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}
	
	private void supprimeAttribut(node nodePage) {
		for(int i = 0 ; i < nodePage.getNodes().size();i++) {
			if(listeDesNodesAnalyseStyle.isAnalyseStyle(nodePage.getNodes().get(i))) {
				nodePage.getNodes().get(i).supprimeAttribut("evalNameLegacyStyle");
			}
		}
	}

}
