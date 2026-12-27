package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalAncrageNumeroAbsoluePageEnfantsNon;
import analyseWriter.action.actEvalAncrageNumeroAbsoluePageEnfantsOui;
import analyseWriter.fenetres.create;

/**
 * 
 * @author pabr6
 *
 */
public class mnEvalAncrageNumeroAbsoluPageEnfants {
	public static JMenu menu()  {
		JMenu mnEvalAncrageNumeroAbsoluPageEnfants = new JMenu("Ancrage dans la page de tous les nodes enfants");
		mnEvalAncrageNumeroAbsoluPageEnfants.setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeropageancragemini.png")));
		mnEvalAncrageNumeroAbsoluPageEnfants.add(new actEvalAncrageNumeroAbsoluePageEnfantsOui());
		mnEvalAncrageNumeroAbsoluPageEnfants.add(new actEvalAncrageNumeroAbsoluePageEnfantsNon());
		return mnEvalAncrageNumeroAbsoluPageEnfants;
	}
}
