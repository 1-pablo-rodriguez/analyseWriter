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
public class myTableBaseListesEtudiants extends AbstractTableModel{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String[][] listes = new String[0][2]; 
	private List<String> columNames = new ArrayList<>(Arrays.asList(new String[] {"Nom de la liste","Année", "Nombre d'étudiant"}));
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
		new recupeNodeBaseListesEtudiants();
		int nombreListes = commandes.listesEtudiants == null ? 0 : commandes.listesEtudiants.getNodes().size();
		listes = new String[nombreListes][columNames.size()];
		for (int i = 0; i < nombreListes; i++) {
			node entree = commandes.listesEtudiants.getNodes().get(i);
			listes[i][0] = IndexBaseEtudiants.decoderAttribut(entree.getAttributs().get("nameListStudent"));
			listes[i][1] = IndexBaseEtudiants.decoderAttribut(entree.getAttributs().get("Year"));
			listes[i][2] = entree.getAttributs().get("nombreEtudiants");
		}
		fireTableDataChanged();
    }
	
	
}
