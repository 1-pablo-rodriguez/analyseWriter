package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.create;
import analyseWriter.list.listeDesNodesInfos;
import cXML.node;

public class actInsereInformationMultipleTrue extends AbstractAction{
	{
        putValue( Action.NAME, "true" );
        putValue( Action.SHORT_DESCRIPTION, "true" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/truemini.png")));
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		
		for(int i = 0 ; i < nod.getNodes().size();i++) {
			if(listeDesNodesInfos.isInfo(nod.getNodes().get(i))) {
				String content = nod.getNodes().get(i).retourneLesContenusEnfants("");
				if(!content.isEmpty()) if(content.replaceAll(" ", "").length()==0) content=content.replaceAll(" ", "");
				if(content.length()>300) content = content.substring(0, 299);
				content = nod.getNodes().get(i).getNomElt() + " : " + content;
				nod.getNodes().get(i).getAttributs().put("information", content);
			}
		}

		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
