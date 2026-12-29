package analyseWriter.baseListesEtudiants;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import analyseWriter.MEPTL.commandes;
import cXML.node;

/**
 * 
 * @author pabr6
 *
 */
public class myTableStudent extends AbstractTableModel{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String[][] listes = new String[0][3]; 
	private List<String> columNames = new ArrayList<>(Arrays.asList(new String[] {"Nom","prénom", "identifiant","email"}));
	@Override
	public int getRowCount() {
		return listes.length;
	}

	@Override
	public int getColumnCount() {
		return columNames.size();
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		return listes[rowIndex][columnIndex];
	}

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		listes[rowIndex][columnIndex] = (String) aValue;
		fireTableCellUpdated(rowIndex, columnIndex);
	}
	
	public String getColumnName(int column) {
        return columNames.get(column);
    }
	
	public String getNameListe(int rowIndex){
		return listes[rowIndex][0];
	}
	
	public void addOrUpdate() {
		node liste = commandes.nodeCSV;
		int nombre = liste == null ? 0 : liste.getNodes().size();
		listes = new String[nombre][columNames.size()];
		if (liste != null) {
			node csv = commandes.sujet == null ? null : commandes.sujet.retourneFirstEnfantsByName("csv");
			node importMoodle = csv == null ? null : csv.retourneFirstEnfantsByName("import_moodle");
			String[] roles = {"name", "firstname", "id", "email"};
			String[] defauts = {commandes.defaut_nameStudent, commandes.defaut_firstnameStudent,
					commandes.defaut_nameid, commandes.defaut_nameemail};
			for (int colonne = 0; colonne < roles.length; colonne++) {
				String champ = IndexBaseEtudiants.valeurAttribut(liste, roles[colonne],
						IndexBaseEtudiants.valeurAttribut(importMoodle, roles[colonne], defauts[colonne]));
				for (int ligne = 0; ligne < nombre; ligne++) {
					String valeur = liste.getNodes().get(ligne).getAttributs().get(champ);
					listes[ligne][colonne] = IndexBaseEtudiants.decoderAttribut(valeur);
				}
			}
		}
		fireTableDataChanged();
	}

	public void removeRow(int row) {
		node liste = commandes.nodeCSV;
		if (liste == null || row < 0 || row >= liste.getNodes().size()) return;
		node retire = liste.getNodes().remove(row);
		new ecritureBaseListesEtudiants(liste);
		if (ecritureBaseListesEtudiants.isErreur()) liste.getNodes().add(row, retire);
		addOrUpdate();
	}
}
