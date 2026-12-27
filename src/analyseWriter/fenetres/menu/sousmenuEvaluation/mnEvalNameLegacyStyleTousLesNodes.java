package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvaluerNomDuStyleHeriteTousLesNodesFalse;
import analyseWriter.action.actEvaluerNomDuStyleHeriteTousLesNodesTrue;
import analyseWriter.fenetres.create;

/**
 * Menu pour évaluer le nom du style hérité de tous les nodes text:p, text:h, text:span (voir plus tard text:list).</br>
 * Permet d'évaluer les formatages directs sans utiliser analyseStyle.</br>
 * @author pabr6
 *
 */
public class mnEvalNameLegacyStyleTousLesNodes {

	public static JMenu menu() {
		JMenu mnevalNameLegacyStyle = new JMenu("Evaluer les noms de tous les styles Parents");
		mnevalNameLegacyStyle.setIcon( new ImageIcon(create.class.getResource("/resources/heritagestyletouslesnodesmini.png")));
		mnevalNameLegacyStyle.add(new actEvaluerNomDuStyleHeriteTousLesNodesTrue());
		mnevalNameLegacyStyle.add( new actEvaluerNomDuStyleHeriteTousLesNodesFalse());
		return mnevalNameLegacyStyle;
	}
}
