package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.addTitreToutesLesPagesFalse;
import analyseWriter.action.addTitreToutesLesPagesTrue;
import analyseWriter.fenetres.create;

/**
 * Menu permettant ajouter des titre1 à toutes les pages.</br>
 * @author pabr6
 *
 */
public class mnaddTitreToutesLesPages {
	public static JMenu menu() {
		JMenu mnaddTitreToutesLesPages = new JMenu("Ajoute un titre à toutes les pages");
		mnaddTitreToutesLesPages.setIcon( new ImageIcon(create.class.getResource("/resources/ajoutetitretouteslespagesmini.png")));
		mnaddTitreToutesLesPages.add(new addTitreToutesLesPagesTrue());
		mnaddTitreToutesLesPages.add(new addTitreToutesLesPagesFalse());
		return mnaddTitreToutesLesPages;
	}
}
