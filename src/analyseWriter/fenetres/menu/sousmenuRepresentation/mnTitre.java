package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actSupprimeTitre;
import analyseWriter.action.actTitre1;
import analyseWriter.action.actTitre2;
import analyseWriter.action.actTitre3;
import analyseWriter.action.actTitrePrincipal;
import analyseWriter.fenetres.create;

/**
 * Menu Titre.</br>
 * @author pabr6
 *
 */
public class mnTitre {
	public static JMenu menu() {
		JMenu mnTitre = new JMenu("Titre");
		mnTitre.setIcon( new ImageIcon(create.class.getResource("/resources/titremini.png")));
		mnTitre.add(new actTitrePrincipal());
		mnTitre.add(new actTitre1());
		mnTitre.add(new actTitre2());
		mnTitre.add(new actTitre3());
		mnTitre.addSeparator();
		mnTitre.add(new actSupprimeTitre());
		return mnTitre;
	}
}
