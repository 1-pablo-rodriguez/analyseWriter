package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvaluerStyleTousLesNodesTrue;
import analyseWriter.action.actEvaluerStyleTouslesNodesFalse;
import analyseWriter.fenetres.create;

public class mnAnalyseStyleTousLesNodes {
	public static JMenu menu() {
		JMenu mnAnalyseStyle = new JMenu("Evaluer le style appliqué");
		mnAnalyseStyle.setIcon(new ImageIcon(create.class.getResource("/resources/evaluerstylemini.png")));
		mnAnalyseStyle.add(new actEvaluerStyleTousLesNodesTrue());
		mnAnalyseStyle.add( new actEvaluerStyleTouslesNodesFalse());
		return mnAnalyseStyle;
	}
}
