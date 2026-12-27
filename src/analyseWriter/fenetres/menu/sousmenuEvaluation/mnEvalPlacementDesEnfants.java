package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalPlacementEnfantNon;
import analyseWriter.action.actEvalPlacementEnfantOui;
import analyseWriter.fenetres.create;

/**
 * 
 * @author pabr6
 *
 */
public class mnEvalPlacementDesEnfants {
	public static JMenu menu() {
		JMenu mnEvalPlacementDesEnfants = new JMenu("Placement de tous les enfants");
		mnEvalPlacementDesEnfants.setIcon(new ImageIcon(create.class.getResource("/resources/ordreparagraphemini.png")));
		mnEvalPlacementDesEnfants.add(new actEvalPlacementEnfantOui());
		mnEvalPlacementDesEnfants.add(new actEvalPlacementEnfantNon());
		return mnEvalPlacementDesEnfants;
	}
}
