package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import analyseWriter.fenetres.proprieteFichierAnalyse;

public class actNodeFichier extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Modifier les paramètres de l'évaluation" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/nodeFichiermini.png")) );
        putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/nodeFichier.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Modifier les paramètres de l'évaluation" );

    }
	@Override
	public void actionPerformed(ActionEvent e) {
		proprieteFichierAnalyse.getInstance();
	}

}
