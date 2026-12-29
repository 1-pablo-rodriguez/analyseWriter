package analyseWriter.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.MEPTL.commandes;
import analyseWriter.baseListesEtudiants.IndexBaseEtudiants;
import cXML.node;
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
			String nom = IndexBaseEtudiants.valeurAttribut(commandes.nodeCSV, "nameListStudent", null);
			node entree = IndexBaseEtudiants.chercherParNom(commandes.listesEtudiants, nom);
			int index = commandes.listesEtudiants.getNodes().indexOf(entree);
			baseDonneesListesEtudiants.getInstance(index);
		}
	}
}
