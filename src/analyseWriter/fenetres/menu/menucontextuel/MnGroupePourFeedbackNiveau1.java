package analyseWriter.fenetres.menu.menucontextuel;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.fenetres.create;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnAddMenuNiveau1;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnSautNiveau1;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnTitreNiveau1;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnaddTitreToutesLesPages;
import cXML.node;

/**
 * Menu pour la représentation des nodes de niveau 1.</br>
 * Permet de modifier le coefficient du node de niveua 1.</br> 
 * @author pabr6
 *
 */
public class MnGroupePourFeedbackNiveau1 {
	public static JMenu menu(node nod) {
		JMenu mnNiveau1 = new JMenu("Représentation dans le feedback");
		mnNiveau1.setIcon( new ImageIcon(create.class.getResource("/resources/feedbackmini.png"))); ///resources/attributanalysewritermini.png
		mnNiveau1.add(mnSautNiveau1.menu());
		mnNiveau1.addSeparator();
		mnNiveau1.add(mnTitreNiveau1.menu());
		if(nod.getLevel()>1) {
			mnNiveau1.addSeparator();
			mnNiveau1.add(mnAddMenuNiveau1.menu());
		}
		if(nod.getNomElt().equals("structurepage")) {
			mnNiveau1.addSeparator();
			mnNiveau1.add(mnaddTitreToutesLesPages.menu());
		}
		return mnNiveau1;
	}
}
