package analyseWriter.fenetres.menu.sousmenuArbre;

import javax.swing.JMenu;

import analyseWriter.action.actCollapseAll;
import analyseWriter.action.actCollapseNode;
import analyseWriter.action.actDownNode;
import analyseWriter.action.actExpandAll;
import analyseWriter.action.actExpandNode;
import analyseWriter.action.actUpNode;

/**
 * Menu Arbre.</br>
 * @author pabr6
 *
 */
public class mnArbre {
	public static JMenu menu() {
		JMenu mnManageTree = new JMenu("Arbre");
		mnManageTree.add(new actUpNode());
		mnManageTree.add(new actDownNode());
		mnManageTree.addSeparator();
		mnManageTree.add(new actExpandAll());
		mnManageTree.add(new actExpandNode());
		mnManageTree.addSeparator();
		mnManageTree.add(new actCollapseAll());
		mnManageTree.add(new actCollapseNode());
		return mnManageTree;
	}
}
