package analyseWriter.baseListesEtudiants;

import analyseWriter.MEPTL.commandes;

public class chargeListeEtudiants {

	public static void chargeDansleNodeCSVListeEtudiants(Integer index) {
		if(commandes.listesEtudiants!=null) {
			if(commandes.listesEtudiants.getNodes().size()>index && index >= 0 ) {
				commandes.nodeCSV = commandes.listesEtudiants.getNodes().get(index);
				commandes.fourniCSV=true;
			}else {
				commandes.nodeCSV = null;
				commandes.fourniCSV=false;
			}
		}
	}
	
	public static void chargeDansLeNodeCSVListeEtudiants(String nameListe) {
		if(commandes.listesEtudiants!=null) {
			if(commandes.listesEtudiants.getNodes().size()>0) {
				commandes.nodeCSV = commandes.listesEtudiants.retourneFirstNodeByNameAndAttributValueExactStrict("fileCSV", "nameListStudent", nameListe);
				if(commandes.nodeCSV!=null) {
					commandes.fourniCSV=true;
				}else {
					commandes.fourniCSV=false;
				}
			}
		}
	}
	
}
