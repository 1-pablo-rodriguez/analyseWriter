package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

import analyseWriter.fenetres.create;

public class actTutoriels extends AbstractAction {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	{
        putValue( Action.NAME, "Tutoriels" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/tutorielmini.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Tutoriels" );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		 try { 
	         String url = "https://www.youtube.com/@analysewriter7611";
	         java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
	       }
	       catch (java.io.IOException e1) {
	    	   JOptionPane.showMessageDialog(null, e1.toString());
	       }
	}

}
