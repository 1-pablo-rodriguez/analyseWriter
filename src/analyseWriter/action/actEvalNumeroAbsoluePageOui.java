package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointpourNumeroPageEtStructure;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalNumeroAbsoluePageOui extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer le numéro absolue de la page" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le numéro absolue de la page" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalnumeroabsoluepagemini.png")) );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogSimplePointpourNumeroPageEtStructure.showCustominputDialog(nod,"evalNumeroAbsoluePage",
				"<html><p>Si le node \"page\" dans le fichier de l'étudiant est situé <br>"
				+ "au même numéro de page absolue que ce node de page, <br>"
				+ "alors l'étudiant obtiendra les points ci-dessous.</p><br>"
				+"<p>Cochez sur la case sur \"Sur toutes les pages\" pour insérer <br>"
				+"ou supprimer la méthode sur toutes les pages.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalNumeroAbsoluePage.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalnumeroabsoluepage.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		}
	}
