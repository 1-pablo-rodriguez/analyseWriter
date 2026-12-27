package analyseWriter.fenetres.menu.sousmenuRepresentation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actmarquenodefalse;
import analyseWriter.action.actmarquenodetrue;
import analyseWriter.fenetres.create;

/**
 * Menu pour marquer les nodes évaluer dans le feedback des étudiants.</br>
 * Permet d'identifier les nodes évaluer pendant le création du fichier d'analyse.</br>
 * @author pabr6
 *
 */
public class mnMarqueNode {

	public static JMenu menu() {
		JMenu mnMarqueNode = new JMenu("Marque le node évalué dans le feedback");
		mnMarqueNode.setIcon( new ImageIcon(create.class.getResource("/resources/marquenodemini.png")));
		mnMarqueNode.add(new actmarquenodetrue());
		mnMarqueNode.add(new actmarquenodefalse());
		return mnMarqueNode;
	}
}
