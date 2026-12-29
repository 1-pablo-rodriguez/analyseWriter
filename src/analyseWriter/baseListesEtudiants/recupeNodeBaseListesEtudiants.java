package analyseWriter.baseListesEtudiants;

import java.io.IOException;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;

public class recupeNodeBaseListesEtudiants {
	public recupeNodeBaseListesEtudiants() {
		try {
			commandes.listesEtudiants = IndexBaseEtudiants.lire(IndexBaseEtudiants.fichierParDefaut());
		} catch (IOException e) {
			commandes.listesEtudiants = null;
			JOptionPane.showMessageDialog(null, "Impossible d’ouvrir la base des étudiants.\n"
					+ e.getMessage(), "Base des étudiants", JOptionPane.ERROR_MESSAGE);
		}
	}
}
