package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalTabDefautStyleLeaderOui;
import analyseWriter.fenetres.create;

public class mnEvalTabDefautStyleLeader {
	public static JMenu menu(){
		JMenu mnEvalTabAlignementGauche= new JMenu("Evaluer les caractères par défaut de remplissage d'une tab.");
		mnEvalTabAlignementGauche.setIcon(new ImageIcon(create.class.getResource("/resources/evaltabstyleleadermini.png")));
		mnEvalTabAlignementGauche.add(new actEvalTabDefautStyleLeaderOui());
		return mnEvalTabAlignementGauche;
	}
}
