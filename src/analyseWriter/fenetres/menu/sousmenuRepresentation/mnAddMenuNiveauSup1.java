package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actAddMenuFalse;
import analyseWriter.action.actAddMenuTrue;
import analyseWriter.fenetres.create;

/**
 * Menu lien de menu vers les niveau supérieur à 1.</br>
 * @author pabr6
 *
 */
public class mnAddMenuNiveauSup1 {
	public static JMenu menu() {
		JMenu mnAddMenuNiveauSup1= new JMenu("Lien"); //addMenu
		mnAddMenuNiveauSup1.setIcon( new ImageIcon(create.class.getResource("/resources/addmenumini.png")));
		mnAddMenuNiveauSup1.add(new actAddMenuTrue());
		mnAddMenuNiveauSup1.add(new actAddMenuFalse());
		return mnAddMenuNiveauSup1;
	}
}
