package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalueFalse extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_E, InputEvent.ALT_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
           putValue( Action.NAME, "Evaluer false" );
           putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evaluerfalsemini.png")) );
           putValue( Action.SHORT_DESCRIPTION, "Ne pas évaluer ce node par l'application." ); 
       }
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		nod.evaluerFalse();
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
//		fenetres.create.getTree().repaint();
		
		
		 TreePath path = analyseWriter.fenetres.create.getTree().getSelectionPath();
			
		 DefaultTreeModel model = (DefaultTreeModel) analyseWriter.fenetres.create.getTree().getModel();
     	 DefaultMutableTreeNode root = (DefaultMutableTreeNode) model.getRoot();
     	 model.reload(root);
     	   
     	 analyseWriter.fenetres.create.getTree().setSelectionPath(path);
     	 analyseWriter.fenetres.create.getTree().expandPath(path);
		
		
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		
	}
	
	

}
