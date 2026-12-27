package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actsautfalse;
import analyseWriter.action.actsauttrue;
import analyseWriter.fenetres.create;

/**
 * Menu saut de ligne.</br>
 * @author pabr6
 *
 */
public class mnSaut {

	public static JMenu menu() {
		JMenu mnSaut = new JMenu("Saut de ligne avant");
		mnSaut.setIcon( new ImageIcon(create.class.getResource("/resources/sautmini.png")));
		mnSaut.add(new actsauttrue());
		mnSaut.add(new actsautfalse());
		return mnSaut;
	}
}
