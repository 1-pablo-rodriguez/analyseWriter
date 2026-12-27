package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actInsereInformationFalse;
import analyseWriter.action.actInsereInformationTrue;
import analyseWriter.fenetres.create;

/**
 * Insertion de l'information du node.</br>
 * @author pabr6
 *
 */
public class mnInsereInformation {
	public static JMenu menu() {
		JMenu mnInsereInformation = new JMenu("Insère l'information contenu du node");
		mnInsereInformation.setIcon( new ImageIcon(create.class.getResource("/resources/informationmini.png")));
		mnInsereInformation.add(new actInsereInformationTrue());
		mnInsereInformation.add(new actInsereInformationFalse());
		return mnInsereInformation;
	}
}
