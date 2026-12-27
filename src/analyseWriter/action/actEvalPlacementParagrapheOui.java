package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointCaseCoche;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalPlacementParagrapheOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer le placement du node" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le placement du node");
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/ordreparagraphemini.png")));
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		String nameNode = "null";
		String nodAvantContenu = "null";
		node nodAvant = nod.retourneLeNodeFrereAvant();
		if(nodAvant!=null) {
			nameNode = nodAvant.getNomElt();
			nodAvantContenu = nodAvant.retourneLesContenusEnfants("");
			int maxLenght = nodAvantContenu.length();
			if(maxLenght>9) {maxLenght = 8;}
			nodAvantContenu = nodAvantContenu.substring(0,maxLenght);
		}
		
		String texteInsert = "<p><span style=\"color: red;\">Le node précédent de ce node est de type <u>"+nameNode+"</u>.<br>"
				+ "Et son contenu débute par : <u>"+nodAvantContenu+"...</u></span></p><br>";
		CustomInputDialogSimplePointCaseCoche.showCustominputDialog(nod,"evalPlacement",
				"<html><p>Si ce node dans le fichier de l'étudiant est placé juste après le <br>"
				+ "node précédent de ce node, alors l'étudiant obtiendra les points <br>"
				+ "ci-dessous.</p><br>"
				+ texteInsert
				+ "<p>Cochez la case pour placer ou supprimer la méthode sur<br>tous les nodes frères.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalPlacement.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/ordreparagraphe.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
	}
}
