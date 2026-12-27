package analyseWriter.fenetres.menu.sousmenuRecherche;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actRechercheContenuPlusProcheVoisinfalse;
import analyseWriter.action.actRechercheContenuPlusProcheVoisintrue;
import analyseWriter.fenetres.create;

/**
 * Menu rechercher par le contenu du plus proche voisin.</br>
 * @author pabr6
 *
 */
public class mnRechercheContenuPlusProcheVoisin {
	public static JMenu menu(){
		JMenu mnRechercheContenuPlusProcheVoisin2 = new JMenu("Recherche par le plus proche voisin");
		mnRechercheContenuPlusProcheVoisin2.setIcon(new ImageIcon(create.class.getResource("/resources/recherchecontenuplusprochevoisinmini.png")));
		mnRechercheContenuPlusProcheVoisin2.add( new actRechercheContenuPlusProcheVoisintrue());
		mnRechercheContenuPlusProcheVoisin2.add(new actRechercheContenuPlusProcheVoisinfalse());
		return mnRechercheContenuPlusProcheVoisin2;
	}
}
