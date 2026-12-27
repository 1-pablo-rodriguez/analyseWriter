package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalPiedPageActive;
import analyseWriter.fenetres.create;

/**
 * Menu pied de page active.</br>
 * @author pabr6
 *
 */
public class mnEvalPiedPageActive{
	
	public static JMenu menu() {
		JMenu mnEvalPiedPageActive = new JMenu("Pied page activé");
		mnEvalPiedPageActive.setIcon(new ImageIcon(create.class.getResource("/resources/piedpageouimini.png")));
		mnEvalPiedPageActive.add(new actEvalPiedPageActive());
		return mnEvalPiedPageActive;
	}

}
