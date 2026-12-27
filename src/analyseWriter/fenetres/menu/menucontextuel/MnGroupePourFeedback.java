package analyseWriter.fenetres.menu.menucontextuel;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.fenetres.create;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnAddMenuNiveauSup1;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnInsereInformation;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnInsereInformationMultiple;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnMarqueNode;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnSaut;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnSautMultiple;
import analyseWriter.fenetres.menu.sousmenuRepresentation.mnTitre;
import analyseWriter.list.listeDesNodesInfos;
import analyseWriter.list.listeDesNodesPourEvaluerPage;
import cXML.node;

/**
 * Menu pour la représentation dans les feedbacks des étudiants.</br>
 * Ce menu apparaît dans tous nodes supérieur à 1.</br>
 * @author pabr6
 *
 */
public class MnGroupePourFeedback {
	public static JMenu menu(node nod) {
		JMenu mnPourFeedback = new JMenu("Représentation dans le feedback");
		mnPourFeedback.setIcon(new ImageIcon(create.class.getResource("/resources/feedbackmini.png")));
		mnPourFeedback.add(mnSaut.menu());
		if(listeDesNodesInfos.isInfo(nod)) {
			mnPourFeedback.addSeparator();
			mnPourFeedback.add(mnInsereInformation.menu());
		}
		mnPourFeedback.addSeparator();
		mnPourFeedback.add(mnTitre.menu());
		mnPourFeedback.addSeparator();
		mnPourFeedback.add(mnAddMenuNiveauSup1.menu());
		if(listeDesNodesPourEvaluerPage.isPage(nod)) {
			mnPourFeedback.addSeparator();
			mnPourFeedback.add(mnInsereInformationMultiple.menu());
			mnPourFeedback.addSeparator();
			mnPourFeedback.add(mnSautMultiple.menu());
			mnPourFeedback.addSeparator();
			mnPourFeedback.add(mnMarqueNode.menu());
		}
		return mnPourFeedback;
	}
}
