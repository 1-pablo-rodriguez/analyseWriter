package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvaluerATraversAnalyseStyleTrue;
import analyseWriter.fenetres.create;

/**
 * Menu Evaluer un style dans la structure.</br>
 * @author pabr6
 *
 */
public class mnEvaluerATraversAnalyseStyle{
	
	public static JMenu menu(){
		JMenu mnEvaluerATraversAnalyseStyle = new JMenu("Evaluer le style dans la structure");
		mnEvaluerATraversAnalyseStyle.setIcon(new ImageIcon(create.class.getResource("/resources/atraversanalysestylemini.png")));
		mnEvaluerATraversAnalyseStyle.add(new actEvaluerATraversAnalyseStyleTrue());
		return mnEvaluerATraversAnalyseStyle;
	}

}
