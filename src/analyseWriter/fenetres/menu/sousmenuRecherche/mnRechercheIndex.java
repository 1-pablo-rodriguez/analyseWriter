package analyseWriter.fenetres.menu.sousmenuRecherche;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actRechercheIndexfalse;
import analyseWriter.action.actRechercheIndextrue;
import analyseWriter.fenetres.create;

/**
 * Menu rechercher par l'index.</br>
 * @author pabr6
 *
 */
public class mnRechercheIndex {
	public static JMenu menu(){
		JMenu mnRechercheIndex = new JMenu("Recherche par l'index");
		mnRechercheIndex.setIcon(new ImageIcon(create.class.getResource("/resources/rechercheindexmini.png")));
		mnRechercheIndex.add( new actRechercheIndextrue())	;
		mnRechercheIndex.add(new actRechercheIndexfalse());
		return mnRechercheIndex;
	}
}
