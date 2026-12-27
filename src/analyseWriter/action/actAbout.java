package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.KeyStroke;

import analyseWriter.fenetres.about;
import analyseWriter.fenetres.create;

public class actAbout extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	{
        putValue( Action.NAME, "Informations" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/aproposmini.png")) );
        putValue( Action.MNEMONIC_KEY, KeyEvent.VK_I );
        putValue( Action.SHORT_DESCRIPTION, "Informations (CTRL+I)" );
        putValue( Action.ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_I, InputEvent.CTRL_DOWN_MASK) ); 
    }
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		about.getInstance();
	}
	
	

}
