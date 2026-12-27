package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.fenetres.create;
import cXML.node;

public class actEvaluerTousEnfantsTrue extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Evaluer toute la branche" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evaluertouslesenfantsmini.png")) );
        putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/evaluertouslesenfants.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer toute la branche de la racine à la feuille." ); 
       }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		
		if(!nod.getNomElt().equals("fichier")) {
			//Evalue tous les childs et place addmenu=true pour les level=1.
			nod.evaluerTrue();
			nod.evaluerAllChildTrue();
			analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		}
		
		
		 TreePath path = analyseWriter.fenetres.create.getTree().getSelectionPath();
			
		 DefaultTreeModel model = (DefaultTreeModel) analyseWriter.fenetres.create.getTree().getModel();
     	 DefaultMutableTreeNode root = (DefaultMutableTreeNode) model.getRoot();
     	 model.reload(root);
     	   
     	 analyseWriter.fenetres.create.getTree().setSelectionPath(path);
     	 analyseWriter.fenetres.create.getTree().expandPath(path);
		
		
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		
		
	}

}
