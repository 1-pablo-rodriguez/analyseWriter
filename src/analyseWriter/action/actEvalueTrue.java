package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.fenetres.create;
import analyseWriter.list.listeNodeFormatageDirectDeWriter;
import cXML.node;

public class actEvalueTrue extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
		putValue( Action.NAME, "Evaluer true" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evaluertruemini.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer ce node (SHIFT+E)" ); 
        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_E, KeyEvent.SHIFT_DOWN_MASK) );      
       }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		nod.evaluerTrue();

		//Ajoute addmenu au node de niveau 1.
		if(nod.getLevel()==1) nod.addMenu(true);
		
		
		//Change les évaluateurs pour les nodes style:style
		if(nod.getNomElt().equals("style:style")) {
			// Change les évaluateurs ‼ en ‽
			
			String value = nod.getAttributs().get("EvaluerATraversAnalyseStyle");

			if(value==null){
				
				if(!listeNodeFormatageDirectDeWriter.isFormatageDirect(nod)) {
					nod.changeLesCodesEvaluateursVersCodeEvaluateurDirect();
				}else {
					nod.changeLesCodesEvaluateursVersCodeATraversAnalyseStyle();
				}
				
			}else {
				// Change les évaluateurs ‽ en ‼
				if(nod.getAttributs().get("EvaluerATraversAnalyseStyle").equals("true")) {
					nod.changeLesCodesEvaluateursVersCodeATraversAnalyseStyle();
				}else {
					// Change les évaluateurs ‼ en ‽
					nod.changeLesCodesEvaluateursVersCodeEvaluateurDirect();
				}
			}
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
