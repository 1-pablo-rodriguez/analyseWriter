package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.MEPTL.commandes;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvaluerTousLesStylesParagraphesFalse extends AbstractAction{
	{
        putValue( Action.NAME, "Supprime la méthode analyseStyle de tous les paragraphes ou les titres." );
        putValue( Action.SHORT_DESCRIPTION, "Retire analyseStyle de tous les nodes text:p ou text:h" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/falsemini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		TreePath path = analyseWriter.fenetres.create.getTree().getSelectionPath();
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		
		
		boolean retire =false;
		if(JOptionPane.showConfirmDialog(null,"Voulez-vous aussi retirer de tous les styles du node \"style:paragraph\"\n"
				+ "la méthode \"EvaluerATraversAnalyseStyle=true\"?", "Avertissement", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE)==JOptionPane.YES_OPTION) {
			retire=true;
		}
		
		
		for(int i =0 ; i < nod.getNodes().size(); i++) {
			if(nod.getNodes().get(i).getNomElt().equals("text:p")||nod.getNodes().get(i).getNomElt().equals("text:h")) {
				nod.getNodes().get(i).getAttributs().put("analyseStyle", "false");
				
				//***************************************************************************************************************
				//** Place l'attribut EvaluerATraversAnalyseStyle=true au style qui doit être évaluer à travers d'analyseStyle **
				//** S'il y a des attributs évaluer avec ‽ alors change par ‼                                                   **
				//***************************************************************************************************************

				if(retire) {
					node nodStyle = commandes.sujet.retourneFirstNodeByNameAndAttributValueExactStrict("style:style", "style:name", nod.getNodes().get(i).getAttributs().get("text:style-name"));
					if(nodStyle!=null) {
						nodStyle.getAttributs().put("EvaluerATraversAnalyseStyle", "false");
						nodStyle.changeLesCodesEvaluateursVersCodeEvaluateurDirect();;
					}
				}

			}
		}
		   
     	 DefaultTreeModel model = (DefaultTreeModel) analyseWriter.fenetres.create.getTree().getModel();
     	 DefaultMutableTreeNode root = (DefaultMutableTreeNode) model.getRoot();
     	 model.reload(root);
     	   
     	 analyseWriter.fenetres.create.getTree().setSelectionPath(path);
     	 analyseWriter.fenetres.create.getTree().expandPath(path);
		
		analyseWriter.fenetres.create.getTree().repaint();
		
	}

}
