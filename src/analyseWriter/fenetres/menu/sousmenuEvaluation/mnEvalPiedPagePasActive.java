package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalPiedPagePasActive;
import analyseWriter.fenetres.create;

/**
 * Menu pied de page pas active.</br>
 * @author pabr6
 *
 */
public class mnEvalPiedPagePasActive{
	
	public static JMenu menu(){
		JMenu mnEvalPiedPagePasActive = new JMenu("Pied page pas activé");
		mnEvalPiedPagePasActive.setIcon(new ImageIcon(create.class.getResource("/resources/piedpagenonmini.png")));
		mnEvalPiedPagePasActive.add(new actEvalPiedPagePasActive());
		return mnEvalPiedPagePasActive;
	}

}
