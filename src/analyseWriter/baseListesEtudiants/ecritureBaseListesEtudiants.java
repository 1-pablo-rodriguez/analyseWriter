package analyseWriter.baseListesEtudiants;

import java.io.IOException;
import java.nio.file.Path;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import cXML.node;

public class ecritureBaseListesEtudiants {
	private static boolean erreur = false;

	public ecritureBaseListesEtudiants(node csv) {
		erreur = false;
		Path index = IndexBaseEtudiants.fichierParDefaut();
		try {
			IndexBaseEtudiants.enregistrer(index, csv);
			commandes.listesEtudiants = IndexBaseEtudiants.lire(index);
			commandes.nodeCSV = csv;
			commandes.fourniCSV = true;
			JOptionPane.showMessageDialog(null, "La liste « "
					+ IndexBaseEtudiants.decoderAttribut(csv.getAttributs().get("nameListStudent"))
					+ " » a été enregistrée dans la base des étudiants.");
		} catch (IOException e) {
			signalerErreur(e);
		}
	}

	public static void supprimerListe(node entree) {
		erreur = false;
		Path index = IndexBaseEtudiants.fichierParDefaut();
		try {
			node selection = commandes.nodeCSV == null ? null :
					IndexBaseEtudiants.chercherParNom(commandes.listesEtudiants,
							commandes.nodeCSV.getAttributs().get("nameListStudent"));
			boolean supprimerSelection = selection != null
					&& entree.getAttributs().get("id").equals(selection.getAttributs().get("id"));
			IndexBaseEtudiants.supprimer(index, entree);
			commandes.listesEtudiants = IndexBaseEtudiants.lire(index);
			if (supprimerSelection) {
				commandes.nodeCSV = null;
				commandes.fourniCSV = false;
			}
		} catch (IOException e) {
			signalerErreur(e);
		}
	}

	private static void signalerErreur(IOException e) {
		erreur = true;
		JOptionPane.showMessageDialog(null, "Impossible de modifier la base des étudiants.\n"
				+ e.getMessage(), "Base des étudiants", JOptionPane.ERROR_MESSAGE);
	}

	public static boolean isErreur() {
		return erreur;
	}
}
