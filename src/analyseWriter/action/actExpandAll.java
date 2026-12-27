package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;

public class actExpandAll extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Tout étendre" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/expandallmini.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Tout étendre" ); 
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		analyseWriter.fenetres.create.expandAll();
	}

}
