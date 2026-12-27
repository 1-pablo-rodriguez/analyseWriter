package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalTabAlignementGaucheOui;
import analyseWriter.fenetres.create;

public class mnEvalTabAlignementGauche {
	public static JMenu menu(){
		JMenu mnEvalTabAlignementGauche= new JMenu("Evaluer l'agniment à gauche d'une tab.");
		mnEvalTabAlignementGauche.setIcon(new ImageIcon(create.class.getResource("/resources/evaltabalgngauchemini.png")));
		mnEvalTabAlignementGauche.add(new actEvalTabAlignementGaucheOui());
		return mnEvalTabAlignementGauche;
	}
}
