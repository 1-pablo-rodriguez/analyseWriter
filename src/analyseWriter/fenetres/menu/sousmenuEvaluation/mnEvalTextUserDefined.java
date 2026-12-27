package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalTextUserDefinedNon;
import analyseWriter.action.actEvalTextUserDefinedOui;
import analyseWriter.fenetres.create;

/**
 * Evaluer la propriété personnalisé.</br>
 * @author pabr6
 *
 */
public class mnEvalTextUserDefined{
	
	public static JMenu menu(){
		JMenu mnEvalTextUserDefined = new JMenu("Evaluer la valeur de la propriété");
		mnEvalTextUserDefined.setIcon(new ImageIcon(create.class.getResource("/resources/evaltextuserdefinedmini.png")));
		mnEvalTextUserDefined.add(new actEvalTextUserDefinedOui());
		mnEvalTextUserDefined.add(new actEvalTextUserDefinedNon());
		return mnEvalTextUserDefined;
	}

}
