package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;

public class actAfficheInformationFichierAnalyse extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Affiche informations" );
        putValue( Action.SHORT_DESCRIPTION, "Affiche les informations du fichier d'analyse." );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
        analyseWriter.fenetres.create.getTextNodeSelect().afficheChargementFichierAnalyse();
	}

}
