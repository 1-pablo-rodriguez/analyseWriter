package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import analyseWriter.fenetres.baliseStyle;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalAncrageNumeroAbsoluePageEnfantsOui extends AbstractAction{
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer l'ancrage au numéro absolue de tous les nodes enfants" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/truemini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		int point = 0;
		if(nod.getAttributs().get("evalAncrageNumeroAbsoluePage")!=null) {
			point =  Integer.valueOf(nod.getAttributs().get("evalAncrageNumeroAbsoluePage"));
		}
		String a = "";
		a = JOptionPane.showInputDialog(null,"Quel est le nombre de point?",point);
		if(a!=null)if(!a.isBlank()) {
			try {
				point = Integer.valueOf(a);
				if(point<=0) {
					for(int i = 0 ; i < nod.getNodes().size();i++) {
						nod.getNodes().get(i).getAttributs().remove("evalAncrageNumeroAbsoluePage");
					}
					analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
					analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier POSITIF SUPÉRIEUR à zéro.<br>L'attribut <b>evalAncrageNumeroAbsoluePage<b> a été supprimé.</h2>");
				}else {
					for(int i = 0 ; i < nod.getNodes().size();i++) {
						nod.getNodes().get(i).getAttributs().put("evalAncrageNumeroAbsoluePage", String.valueOf(point));	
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
