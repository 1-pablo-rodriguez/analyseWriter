package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;

public class actTousLesNodesEvaluer2 extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/touslesnodesmini.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Affiche tous les nodes" );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
//		if(fenetres.create.getTglbtnTousLesNodes().isSelected()) {
//			try {
//				
//				commandes.sujetSauvegarde = commandes.sujet.clone();
//				commandes.sujet.supprimeTousLesNodesEvaluerFalseOuNull();
//				commandes.fichierAnalyseValide=false;
//				
//				fenetres.create.getTextNodeSelect().setContentType("text/html");
//				fenetres.create.getTextNodeSelect().setText("<hr><h1>Affiche uniquement les nodes évalués par l'application.</h1><hr>"
//						+ "<br><h2><u>Le chemin vers chaque node évalué est constitué de node évalué.</u><br>"
//						+ "Si vous enregistrez maintenant, vous enregistrez le fichier d'analyse avec <u>uniquement</u> les nodes évalués.</h2>");
//				fenetres.create.getButtonEvaluate().setEnabled(false);
//				fenetres.create.constructionTree();
//			} catch (CloneNotSupportedException e1) {
//				e1.printStackTrace();
//			}
//		}else {
//			try {
//				commandes.sujet = commandes.sujetSauvegarde.clone();
//				fenetres.create.getButtonEvaluate().setEnabled(true);
//			} catch (CloneNotSupportedException e1) {
//				e1.printStackTrace();
//			}
//			fenetres.create.getTextNodeSelect().setContentType("text/html");
//			fenetres.create.getTextNodeSelect().setText("<hr><h1>Affiche tous les nodes évalués ou pas.</h1><hr>");
//			commandes.fichierAnalyseValide=true;
//			fenetres.create.constructionTree();
//		}
	}

}
