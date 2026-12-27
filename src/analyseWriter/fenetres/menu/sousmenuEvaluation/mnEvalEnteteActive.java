package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalEnteteActive;
import analyseWriter.fenetres.create;

/**
 * Menu entête active.</br>
 * @author pabr6
 *
 */
public class mnEvalEnteteActive{
	
	public static JMenu menu(){
		JMenu mnEvalEnteteActive = new JMenu("Entête activé");
		mnEvalEnteteActive.setIcon(new ImageIcon(create.class.getResource("/resources/enteteouimini.png")));
		mnEvalEnteteActive.add(new actEvalEnteteActive());
		return mnEvalEnteteActive;
	}

}
