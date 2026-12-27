package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import analyseWriter.fenetres.baliseStyle;
import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesEvalPlacement;
import cXML.node;

public class actEvalPlacementEnfantOui extends AbstractAction{
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le placement de tous les enfants");
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/truemini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		int point = 0;
		if(nod.getAttributs().get("evalPlacement")!=null) {
			point =  Integer.valueOf(nod.getAttributs().get("evalPlacement"));
		}
		String a = JOptionPane.showInputDialog(null,"Quel est le nombre de point?",point);
		if(a!=null)if(!a.isBlank()) {
			try {
				point = Integer.valueOf(a);
				if(point<=0) {
					analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
					analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier POSITIF SUPÉRIEUR à zéro.<br>Cependant,l'attribut <b>evalPlacement</b> a été supprimé.</h2>");
					for(int i =0 ; i < nod.getNodes().size(); i++) {
						if(listeDesNodesEvalPlacement.isPlacement(nod.getNodes().get(i))) {
							nod.getNodes().get(i).supprimeAttribut("evalPlacement");
						}
					}
				}else {
					for(int i =0 ; i < nod.getNodes().size(); i++) {
						if(listeDesNodesEvalPlacement.isPlacement(nod.getNodes().get(i))) {
							nod.getNodes().get(i).getAttributs().put("evalPlacement", String.valueOf(point));
						}
					}
				}
			} catch (Exception e2) {
				analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
				analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un <b>nombre entier</b>.<br>L'attribut n'a pas été modifiée.</h2>");
			}
		}
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
