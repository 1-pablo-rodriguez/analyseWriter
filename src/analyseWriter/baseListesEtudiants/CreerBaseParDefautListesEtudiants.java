package analyseWriter.baseListesEtudiants;

import java.io.IOException;

import analyseWriter.MEPTL.commandes;

public class CreerBaseParDefautListesEtudiants {
	public Boolean isExist() throws IOException {
		commandes.listesEtudiants = IndexBaseEtudiants.lire(IndexBaseEtudiants.fichierParDefaut());
		return !commandes.listesEtudiants.getNodes().isEmpty();
	}
}
