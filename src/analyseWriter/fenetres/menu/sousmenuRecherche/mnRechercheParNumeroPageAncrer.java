package analyseWriter.fenetres.menu.sousmenuRecherche;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actRechercheAnchorPageNumberFalse;
import analyseWriter.action.actRechercheAnchorPageNumberTrue;
import analyseWriter.fenetres.create;

/**
 * Menu rechercher par le numéro de la page ancrer.</br>
 * Ce menu est utilisé pour les frames.</br>
 * @author pabr6
 *
 */
public class mnRechercheParNumeroPageAncrer {
	public static JMenu menu(){
		JMenu mnRechercheParNumeroPageAncrer = new JMenu("Recherche par le numéro de la page");
		mnRechercheParNumeroPageAncrer.setIcon(new ImageIcon(create.class.getResource("/resources/rechercheancragepagemini.png")));
		mnRechercheParNumeroPageAncrer.add( new actRechercheAnchorPageNumberTrue());
		mnRechercheParNumeroPageAncrer.addSeparator();
		mnRechercheParNumeroPageAncrer.add( new actRechercheAnchorPageNumberFalse());
		return mnRechercheParNumeroPageAncrer;
	}
}
