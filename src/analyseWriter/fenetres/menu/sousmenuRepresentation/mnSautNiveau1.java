package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actsautfalse;
import analyseWriter.action.actsauttrue;
import analyseWriter.fenetres.create;

/**
 * Menu saut de ligne pour les niveau 1.</br>
 * @author pabr6
 *
 */
public class mnSautNiveau1 {
	public static JMenu menu(){
		JMenu mnSautNiveau1 = new JMenu("Saut de ligne avant");
		mnSautNiveau1.setIcon( new ImageIcon(create.class.getResource("/resources/sautmini.png")));
		mnSautNiveau1.add(new actsauttrue());
		mnSautNiveau1.add(new actsautfalse());
		return mnSautNiveau1;
	}
}
