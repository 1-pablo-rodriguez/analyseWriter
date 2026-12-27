package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.calcul.calculNombrePointEvaluation;
import analyseWriter.fenetres.create;

public class actTotalPoint extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Nombre de point" );
        putValue( Action.SHORT_DESCRIPTION, "Nombre de point total dans l'exercice" ); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/totalpointmini.png")) );
        putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/totalpoint.png")) ); 
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		analyseWriter.fenetres.create.getTextNodeSelect().afficheListeDesPointsDansToutExercice(calculNombrePointEvaluation.calculPointDansToutExercice());
	}

}
