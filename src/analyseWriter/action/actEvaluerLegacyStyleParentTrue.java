package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import analyseWriter.fenetres.baliseStyle;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvaluerLegacyStyleParentTrue extends AbstractAction{
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer la présence ou l'absence du style Parent."); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/truemini.png")));
    }
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		int point = 0;
		if(nod.getAttributs().get("evalLegacyStyleParentPresent")!=null) {
			point =  Integer.valueOf(nod.getAttributs().get("evalLegacyStyleParentPresent"));
		}
		
		String a = JOptionPane.showInputDialog(null,"Quel est le nombre de point?",point);
 	   
		if(a!=null) if(!a.isEmpty()) {
			try {
				point = Integer.valueOf(a);
				if(point<=0) {
					nod.getAttributs().put("evalLegacyStyleParentPresent", String.valueOf(0));
					analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
					analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier POSITIF supérieur à zéro.<br>Cependant,la valeur a été modifiée.<br>evalNameLegacyStyle=0.</h2>");
				}else {
					nod.getAttributs().put("evalLegacyStyleParentPresent", String.valueOf(point));	
				}
			} catch (Exception e2) {
				analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
				analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier.<br>L'attribut n'a pas été modifiée.</h2>");
			}
		}
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		
	}

}
