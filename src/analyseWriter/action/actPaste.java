package analyseWriter.action;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import analyseWriter.MEPTL.commandes;
import cXML.node;


public class actPaste extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Coller" );
        putValue( Action.SMALL_ICON, new ImageIcon( getClass().getResource("/resources/paste.png") ) );
        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_V );
        putValue( Action.SHORT_DESCRIPTION, "Coller (CTRL+V)" );
        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_V, InputEvent.CTRL_DOWN_MASK) ); 
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		 String initial = "";

                 Clipboard c = Toolkit.getDefaultToolkit().getSystemClipboard();
                 String paste;
				try {
					paste = "<!-- ? -->" + c.getContents(null).getTransferData(DataFlavor.stringFlavor).toString().replace("\t","").replace("\r", "").replace("\n", "");
	                 if (!paste.equals(initial)) {
	                	 node nodCopy = new node(paste);
	                	 
	                	 if(!nodCopy.getNomElt().isEmpty()) {
	                		 TreePath path = analyseWriter.fenetres.create.getTree().getSelectionPath();
	                		 
	                      	 node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
	                      	 DefaultMutableTreeNode nodeMu = analyseWriter.fenetres.create.getSelectNode();
	                      	   
	                      	 MiseInformationDansLeNodeCopierColler(nodCopy,nod);
	                      	 nod.getNodes().add(nodCopy);
	                      	 actNewFichierAnalyse.placeIsDoublonInStructure(commandes.sujet.retourneFirstEnfantsByName("structurepage"));
	                      	 actNewFichierAnalyse.placeIsDoublonInStructure(commandes.sujet.retourneFirstEnfantsByName("style:style"));
	                      	 actNewFichierAnalyse.placeIsDoublonInStructure(commandes.sujet.retourneFirstEnfantsByName("page"));
	                      	 
	                      	 
	                      	 DefaultMutableTreeNode node1 = new DefaultMutableTreeNode(nodCopy);
	                      	 nodeMu.add(node1);
	                      	   
	                      	 nodeMu = addNodeMutable(nodCopy,node1);
	                      	   
	                      	 DefaultTreeModel model = (DefaultTreeModel) analyseWriter.fenetres.create.getTree().getModel();
	                      	 DefaultMutableTreeNode root = (DefaultMutableTreeNode) model.getRoot();
	                      	 model.reload(root);
	                      	   
	                      	 analyseWriter.fenetres.create.getTree().setSelectionPath(path);
	                      	 analyseWriter.fenetres.create.getTree().expandPath(path);
	                      	   
	                	 }else {
							JOptionPane.showMessageDialog(null, "Le collage n'est pas réalisé.");
						}

	                 }
				} catch (UnsupportedFlavorException | IOException e1) {
					JOptionPane.showConfirmDialog(null, e1.toString());
					e1.printStackTrace();
				}
        
                 try {
                	 Thread.sleep(40);
                 } catch (InterruptedException ex) {
                 }

	}
	
	/**
	 * 
	 * @param nodePaste
	 * @param nodeParent
	 * @return
	 */
	private static void MiseInformationDansLeNodeCopierColler(node nodePaste, node nodeParent) {
		if(nodePaste!=null) {

			nodePaste.setParent(nodeParent);
			nodePaste.setLevel(nodeParent.getLevel()+1);
	  		
	      	 for(int i=0;i<nodePaste.getNodes().size();i++) {
	      		 if(nodePaste.getNodes().get(i)!=null) {
	      			MiseInformationDansLeNodeCopierColler(nodePaste.getNodes().get(i), nodePaste);
	      		 }
	      	 }
		}
	}
	

	
	/**
	 * 
	 * @param nod
	 * @param parent
	 * @return
	 */
	private static DefaultMutableTreeNode addNodeMutable(node nod, DefaultMutableTreeNode parent) {
		if(nod!=null) {
			DefaultMutableTreeNode node1 = null;
			
			for(int i = 0 ; i < nod.getNodes().size(); i++) {
				// Le node setting ne doit pas s'afficher dans le JTree
				if(!nod.getNodes().get(i).getNomElt().equals("setting")) {
				
					 node1 = new DefaultMutableTreeNode(nod.getNodes().get(i));
					 addNodeMutable(nod.getNodes().get(i), node1);
					 parent.add(node1);


				}
			}
		}
		return parent;
	}

}
