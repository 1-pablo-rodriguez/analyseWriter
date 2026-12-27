package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalueFalse;
import analyseWriter.action.actEvalueTrue;
import analyseWriter.fenetres.create;

/**
 * Menu Evaluer.</br>
 * @author pabr6
 *
 */
public class mnEvaluer {
	public static JMenu menu(){
		JMenu mnEvaluer = new JMenu("Evaluer");
		mnEvaluer.setIcon( new ImageIcon(create.class.getResource("/resources/evaluermini.png")));
		mnEvaluer.add(new actEvalueTrue());
		mnEvaluer.add(new actEvalueFalse());
		return mnEvaluer;
	}
}
