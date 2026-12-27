package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import analyseWriter.fenetres.baliseStyle;
import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesAnalyseStyle;
import cXML.node;

public class actEvaluerNomDuStyleHeriteTousLesNodesTrue extends AbstractAction{
	{
        putValue( Action.NAME, "Oui, combien de point?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le nom du style hérité. Si pas d'héritage alors évalue celui du nom de ce style.\n"
        		+ "Interreant pour les formatages directs."); 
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
		
		String a = JOptionPane.showInputDialog(null,"Quel est le nombre de point?",point);
 	   
		if(!a.isEmpty()) {
			try {
				point = Integer.valueOf(a);
				if(point<=0) {
					nod.getAttributs().put("evalNameNode", String.valueOf(0));
					analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
					analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier POSITIF supérieur à zéro.<br>Cependant,la valeur a été modifiée.<br>evalNameLegacyStyle=0.</h2>");
				}else {
					String pointString = String.valueOf(point);
					if(nod.getNomElt().equals("page")) {
						ajouteAttribut(nod,pointString);
					}
					if(nod.getNomElt().equals("structurepage")) {
						for(int i = 0 ; i < nod.getNodes().size(); i++) {
							if(nod.getNodes().get(i).getNomElt().equals("page")) {
								ajouteAttribut(nod.getNodes().get(i),pointString);
							}
						}
					}
				}
			} catch (Exception e2) {
				analyseWriter.fenetres.create.getTextNodeSelect().setText(baliseStyle.balise());
				analyseWriter.fenetres.create.getTextNodeSelect().setText("<h2>Erreur la valeur doit être un nombre entier.<br>L'attribut n'a pas été modifiée.</h2>");
			}
		}
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}
		
	private void ajouteAttribut(node nodePage, String pointString) {
		for(int i = 0 ; i < nodePage.getNodes().size(); i++) {
			if(listeDesNodesAnalyseStyle.isAnalyseStyle(nodePage.getNodes().get(i))) {
				nodePage.getNodes().get(i).getAttributs().put("evalNameLegacyStyle", pointString);	
			}
		}
	}
	
}
