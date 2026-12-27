package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalNombreDePageMiniNon;
import analyseWriter.action.actEvalNombreDePageMiniOui;
import analyseWriter.fenetres.create;

/**
 * Menu pour évaluer le nombre de page mini.</br>
 * @author pabr6
 *
 */
public class mnEvalNombreDePageMini{
	
	public static JMenu menu(){
		JMenu mnEvalNombreDePageMini = new JMenu("Nombre de page minimal");
		mnEvalNombreDePageMini.setIcon(new ImageIcon(create.class.getResource("/resources/evalnombredepageminimini.png")));
		mnEvalNombreDePageMini.add(new actEvalNombreDePageMiniOui());
		mnEvalNombreDePageMini.add(new actEvalNombreDePageMiniNon());
		return mnEvalNombreDePageMini;
	}
	
}
