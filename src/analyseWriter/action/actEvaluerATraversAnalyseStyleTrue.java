package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.fenetres.CustomInputDialogActivateStyleDansLaStructure;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvaluerATraversAnalyseStyleTrue extends AbstractAction{
	{
        putValue( Action.NAME, "Evaluer le style dans la structure." );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer le style:name de ce node dans la struture du fichier de l'étudiant"); 
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/atraversanalysestylemini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		CustomInputDialogActivateStyleDansLaStructure.showCustominputDialog(nod);
		 TreePath path = analyseWriter.fenetres.create.getTree().getSelectionPath();
		 DefaultTreeModel model = (DefaultTreeModel) analyseWriter.fenetres.create.getTree().getModel();
      	 DefaultMutableTreeNode root = (DefaultMutableTreeNode) model.getRoot();
      	 model.reload(root);
      	 analyseWriter.fenetres.create.getTree().setSelectionPath(path);
      	 analyseWriter.fenetres.create.getTree().expandPath(path);
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
