package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalAncrageNumeroAbsoluePageOui;
import analyseWriter.fenetres.create;

/**
 * Evaluation de l'ancrage du node dans la page par son numéro absolue.</br>
 * @author pabr6
 *
 */
public class mnEvalAncrageNumeroAbsoluPage extends JMenu {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public mnEvalAncrageNumeroAbsoluPage() {
		super();
		setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeropageancragemini.png")));
		setAction(new actEvalAncrageNumeroAbsoluePageOui());
	}
	
//	public static JMenu menu(){
//		JMenu mnEvalAncrageNumeroAbsoluPageAncrage = new JMenu("Numéro absolue de la page");
//		mnEvalAncrageNumeroAbsoluPageAncrage.setIcon(new ImageIcon(create.class.getResource("/resources/evalnumeropageancragemini.png")));
//		mnEvalAncrageNumeroAbsoluPageAncrage.add(new actEvalAncrageNumeroAbsoluePageOui());
//		return mnEvalAncrageNumeroAbsoluPageAncrage;
//	}
}
