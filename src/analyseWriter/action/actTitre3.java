package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

import cXML.node;

public class actTitre3 extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Titre 3 (SHIFT+3)" );
        putValue( Action.SHORT_DESCRIPTION, "Titre 3 dans le feedback" ); 
        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_3, KeyEvent.SHIFT_DOWN_MASK) ); 
        
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		String titre = "";
		if(nod.getAttributs().get("titre3")!=null) {
			titre =  nod.getAttributs().get("titre3");
		}
		
		
		JTextField xField = new JTextField(30);
		xField.setText(titre);
		JPanel myPanel = new JPanel();
		myPanel.add(new JLabel("Titre :"));
		myPanel.add(Box.createHorizontalStrut(2)); // a spacer
		myPanel.add(xField);


		 int result = JOptionPane.showConfirmDialog(null, myPanel, "Saisissez votre titre 3 ", JOptionPane.OK_CANCEL_OPTION);
		 if (result == JOptionPane.OK_OPTION) {
				nod.titre3(xField.getText());
			  	analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
		}
		
//		String a = JOptionPane.showInputDialog(null,"Quel est le titre?",titre);
// 	   	nod.titre3(a);
// 	   fenetres.create.getTextNodeSelect().refreshAffichage(nod);	
	}

}
