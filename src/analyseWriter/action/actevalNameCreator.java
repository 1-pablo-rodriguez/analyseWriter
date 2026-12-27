package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePoint;
import analyseWriter.fenetres.create;
import cXML.node;

public class actevalNameCreator extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer la présence du dernier éditeur" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer la présence du dernier éditeur" ); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/auteurediteurmini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePoint.showCustominputDialog(nod,"evalNameCreator",
				"<html><p>Si ce node contient le prénom et nom du dernier auteur <br>"
						+ "<i>(auteur des modifications)</i>, alors l'étudiant obtiendra <br>"
						+ "les points ci-dessous.</p><br>"
						+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
						+ "d'évaluation evalNameCreator</p></html>",
				 new ImageIcon(create.class.getResource("/resources/auteurediteur.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
		}
	}
