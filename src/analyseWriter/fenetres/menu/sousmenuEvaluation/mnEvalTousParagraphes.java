package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.fenetres.create;

/**
 * menu pour le node structure pour evaluer tous les nodes text:p (paragraphe).
 * @author pabr6
 *
 */
public class mnEvalTousParagraphes {
	public static JMenu menu() {
		JMenu mnEvalTousParagraphes = new JMenu("Tous les paragraphes de texte");
		mnEvalTousParagraphes.setIcon( new ImageIcon(create.class.getResource("/resources/menuEvalTousParagraphemini.png")));
		mnEvalTousParagraphes.add(mnEvalNameLegacyStyleTousLesNodes.menu());
		mnEvalTousParagraphes.addSeparator();
		mnEvalTousParagraphes.addSeparator();
		mnEvalTousParagraphes.add(mnAnalyseStyleTousLesNodes.menu());
		return mnEvalTousParagraphes;
	}
}
