package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.MEPTL.commandes;
import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesAnalyseStyle;
import analyseWriter.list.listeNodeFormatageDirectDeWriter;
import cXML.node;

public class actEvaluerStyleTouslesNodesFalse extends AbstractAction{

	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "N'évaluer pas le style." );
        putValue( Action.SHORT_DESCRIPTION, "N'évaluer pas le style:name de ce node dans le fichier de l'étudiant" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")));
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		if(nod.getNomElt().equals("structurepage")) {
			for(int i = 0 ; i < nod.getNodes().size();i++) {
				if(nod.getNodes().get(i).getNomElt().equals("page")) {
					supprimeAttribut(nod.getNodes().get(i));
				}
			}
		}
		
		
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
		
	}
	
	private void supprimeAttribut(node nodePage) {
		for(int i = 0 ; i < nodePage.getNodes().size();i++) {
			if(listeDesNodesAnalyseStyle.isAnalyseStyle(nodePage.getNodes().get(i))) {
				nodePage.getNodes().get(i).supprimeAttribut("analyseStyle");
				
				//***************************************************************************************************************
				//** Place l'attribut EvaluerATraversAnalyseStyle=false au style qui doit être évaluer à travers d'analyseStyle **
				//** S'il y a des attributs évaluer avec ‼ alors change par ‽                                                   **
				//***************************************************************************************************************
				node nodStyle = commandes.sujet.retourneFirstNodeByNameAndAttributValueExactStrict("style:style", "style:name", nodePage.getNodes().get(i).getAttributs().get("text:style-name"));
				if(nodStyle!=null) {
					nodStyle.getAttributs().put("EvaluerATraversAnalyseStyle", "false");
					nodStyle.evaluerAllChildFalse();
					if(!listeNodeFormatageDirectDeWriter.isFormatageDirect(nodStyle)) {
						nodStyle.changeLesCodesEvaluateursVersCodeEvaluateurDirect();
					}
				}
				
				
			}
		}
	}

}
