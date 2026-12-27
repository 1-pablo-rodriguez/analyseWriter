package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actNameNodeEnfantsNon;
import analyseWriter.action.actNameNodeEnfantsOui;
import analyseWriter.fenetres.create;

/**
 * 
 * @author pabr6
 *
 */
public class mnEvalNameNodeEnfants {
	public static JMenu menu(){
		JMenu mnEvalNameNodeEnfants = new JMenu("Evaluer la présence de tous les nodes enfants");
		mnEvalNameNodeEnfants.setIcon(new ImageIcon(create.class.getResource("/resources/evalnodemini.png")));
		mnEvalNameNodeEnfants.add(new actNameNodeEnfantsOui());
		mnEvalNameNodeEnfants.add(new actNameNodeEnfantsNon());
		return mnEvalNameNodeEnfants;
	}
}
