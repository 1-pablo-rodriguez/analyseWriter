package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.MEPTL.commandes;
import analyseWriter.baseListesEtudiants.recupeNodeBaseListesEtudiants;
import analyseWriter.fenetres.baseDonneesListesEtudiants;
import analyseWriter.fenetres.create;

public class actOpenBaseListesEtudiants extends AbstractAction{

	private static final long serialVersionUID = 1L;
	{
        putValue( Action.NAME, "Ouvrir la base de données des listes des étudiants" );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/baselisteetudiantmini.png")) );
        putValue( Action.LARGE_ICON_KEY, new ImageIcon(create.class.getResource("/resources/baselisteetudiant.png")) );
        putValue( Action.SHORT_DESCRIPTION, "Ouvrir la base de données des listes des étudiants" );
    }
	@Override
	public void actionPerformed(ActionEvent e) {
		new recupeNodeBaseListesEtudiants();
		if(commandes.listesEtudiants!=null) {
			int index = -1;
			if(commandes.nodeCSV!=null) if(!commandes.nodeCSV.isVide()) if(commandes.nodeCSV.getAttributs().get("nameListStudent")!=null) {
				String nameList = commandes.nodeCSV.getAttributs().get("nameListStudent");
				for(int i = 0 ;  i < commandes.listesEtudiants.getNodes().size(); i++) {
					if(commandes.listesEtudiants.getNodes().get(i).getAttributs().get("nameListStudent").equals(nameList)) {
						index = i;
					}
				}
			}
			baseDonneesListesEtudiants.getInstance(index);
		}
	}
}
