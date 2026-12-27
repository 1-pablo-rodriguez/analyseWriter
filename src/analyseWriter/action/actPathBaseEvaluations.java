package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.ChargePathBaseEvaluation;
import analyseWriter.fenetres.baseDonneesEvaluations;
import analyseWriter.fenetres.create;

public class actPathBaseEvaluations extends AbstractAction{
	{
        putValue( Action.NAME, "Indiquer le chemin vers la base des évaluations" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/sauvegardehistoriqueevaluationmini.png")) );
        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_O );
        putValue( Action.SHORT_DESCRIPTION, "Indiquer le chemin vers la base des évaluation" );
    }
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		new ChargePathBaseEvaluation(false);
		baseDonneesEvaluations.getInstance();
	}
}
