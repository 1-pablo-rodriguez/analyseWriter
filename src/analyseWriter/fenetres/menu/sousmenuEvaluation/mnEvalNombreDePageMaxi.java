package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalNombreDePageMaxiNon;
import analyseWriter.action.actEvalNombreDePageMaxiOui;
import analyseWriter.fenetres.create;

/**
 * Menu pour évaluer le nombre de page maxi.</br>
 * @author pabr6
 *
 */
public class mnEvalNombreDePageMaxi{

	public static JMenu menu(){
		JMenu mnEvalNombreDePageMaxi = new JMenu("Nombre de page maximal");
		mnEvalNombreDePageMaxi.setIcon(new ImageIcon(create.class.getResource("/resources/evalnombredepagemaximini.png")));
		mnEvalNombreDePageMaxi.add(new actEvalNombreDePageMaxiOui());
		mnEvalNombreDePageMaxi.add(new actEvalNombreDePageMaxiNon());
		return mnEvalNombreDePageMaxi;
	}
	
}
