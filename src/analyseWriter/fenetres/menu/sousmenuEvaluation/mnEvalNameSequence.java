package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvalNameSequenceNon;
import analyseWriter.action.actEvalNameSequenceOui;
import analyseWriter.fenetres.create;

/**
 * Menu évaluer une variable de séquence.</br>
 * @author pabr6
 *
 */
public class mnEvalNameSequence{
	
	public static JMenu menu(){
		JMenu mnEvalNameSequence = new JMenu("Evaluer le nom de la séquence");
		mnEvalNameSequence.setIcon(new ImageIcon(create.class.getResource("/resources/evalnamesequencemini.png")));
		mnEvalNameSequence.add(new actEvalNameSequenceOui());
		mnEvalNameSequence.add(new actEvalNameSequenceNon());
		return mnEvalNameSequence;
	}

}
