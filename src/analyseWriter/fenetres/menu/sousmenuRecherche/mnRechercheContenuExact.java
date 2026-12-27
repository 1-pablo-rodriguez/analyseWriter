package analyseWriter.fenetres.menu.sousmenuRecherche;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actRechercheContenufalse;
import analyseWriter.action.actRechercheContenutrue;
import analyseWriter.fenetres.create;

/**
 * Menu rechercher par le contenu exact.</br>
 * Ignore la case et les epaces avant et après.</br>
 * @author pabr6
 *
 */
public class mnRechercheContenuExact {
	public static JMenu menu(){
		JMenu mnRechercheContenu = new JMenu("Recherche par le contenu exact");
		mnRechercheContenu.setIcon(new ImageIcon(create.class.getResource("/resources/recherchecontenumini.png")));
		mnRechercheContenu.add( new actRechercheContenutrue());
		mnRechercheContenu.add( new actRechercheContenufalse());
		return mnRechercheContenu;
	}
}
