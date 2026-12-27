package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actsautmultiplefalse;
import analyseWriter.action.actsautmultipletrue;
import analyseWriter.fenetres.create;

/**
 * Menu saut de ligne entre les nodes.
 * @author pabr6
 *
 */
public class mnSautMultiple {
	public static JMenu menu() {
		JMenu mnSautMultiple = new JMenu("Saut de ligne entre les nodes");
		mnSautMultiple.setIcon( new ImageIcon(create.class.getResource("/resources/sautmultiplemini.png")));
		mnSautMultiple.add(new actsautmultipletrue());
		mnSautMultiple.add(new actsautmultiplefalse());
		return mnSautMultiple;
	}
}
