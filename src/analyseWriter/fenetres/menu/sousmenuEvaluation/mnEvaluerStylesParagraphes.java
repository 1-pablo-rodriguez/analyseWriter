package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvaluerTousLesStylesParagraphesFalse;
import analyseWriter.action.actEvaluerTousLesStylesParagraphesTrue;
import analyseWriter.fenetres.create;

/**
 * Menu pour évaluer les tous les styles de paragraphe ou de titre.</br>
 * Ce menu apparaît uniquement dans le node page de la structurepage.</br>
 * @author pabr6
 *
 */
public class mnEvaluerStylesParagraphes {
	public static JMenu menu() {
		JMenu mnEvaluerStylesParagraphes = new JMenu("Evaluer tous les styles (paragraphes ou titres).");
		mnEvaluerStylesParagraphes.setIcon(new ImageIcon(create.class.getResource("/resources/evaluertouslesstylesparagraphesmini.png")));
		mnEvaluerStylesParagraphes.add( new actEvaluerTousLesStylesParagraphesTrue());
		mnEvaluerStylesParagraphes.add( new actEvaluerTousLesStylesParagraphesFalse());
		return mnEvaluerStylesParagraphes;
	}
}
