package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalEntetePasActive;
import analyseWriter.fenetres.create;

/**
 * Menu entête pas active.</br>
 * @author pabr6
 *
 */
public class mnEvalEntetePasActive{
	
	public static JMenu menu(){
		JMenu mnEvalEntetePasActive = new JMenu("Entête pas activé");
		mnEvalEntetePasActive.setIcon(new ImageIcon(create.class.getResource("/resources/entetenonmini.png")));
		mnEvalEntetePasActive.add(new actEvalEntetePasActive());
		return mnEvalEntetePasActive;
	}

}
