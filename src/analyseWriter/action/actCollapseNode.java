package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;

public class actCollapseNode extends AbstractAction{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Réduire ce node" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/collapsenodemini.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Réduire ce node" ); 
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		analyseWriter.fenetres.create.collapseNode(analyseWriter.fenetres.create.getSelectNode());	
	}

}
