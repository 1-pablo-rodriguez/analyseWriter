package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalAncrageNumeroAbsoluePageEnfantsNon extends AbstractAction{
	{
        putValue( Action.NAME, "Supprime évaluer de l'ancrage au numéro absolue de la page de tous les nodes enfants" );
        putValue( Action.SHORT_DESCRIPTION, "Supprime l'évaluation de l'ancrage au numéro absolue de la page de tous les nodes enfants." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		for(int i = 0 ; i < nod.getNodes().size();i++) {
			nod.getNodes().get(i).supprimeAttribut("evalAncrageNumeroAbsoluePage");
		}
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	}
}
