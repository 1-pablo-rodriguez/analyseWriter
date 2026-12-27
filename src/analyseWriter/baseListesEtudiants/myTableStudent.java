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
		if(commandes.nodeCSV==null) {
			listes = new String[0][columNames.size()];
			fireTableRowsInserted(0, 0);
			return;
		}
		if(!commandes.nodeCSV.isVide()) {
		String name = commandes.nodeCSV.getAttributs().get("name");
		String firstname = commandes.nodeCSV.getAttributs().get("firstname");
		String id = commandes.nodeCSV.getAttributs().get("id");
		String email = commandes.nodeCSV.getAttributs().get("email");
		
		node nodeImport = commandes.sujet.retourneFirstEnfantsByName("import_moodle");
		
		if(name==null) name = nodeImport.getAttributs().get("name");
		if(firstname==null) firstname = nodeImport.getAttributs().get("firstname");
		if(id==null) id = nodeImport.getAttributs().get("id");
		if(email==null) email = nodeImport.getAttributs().get("email");
		
		listes = new String[commandes.nodeCSV.getNodes().size()][columNames.size()];
			for(int i = 0 ; i<commandes.nodeCSV.getNodes().size();i++) {
				if(commandes.nodeCSV.getNodes().get(i).getAttributs().get(name)!=null &&
						 commandes.nodeCSV.getNodes().get(i).getAttributs().get(firstname)!=null &&
						 commandes.nodeCSV.getNodes().get(i).getAttributs().get(id)!=null &&
						 commandes.nodeCSV.getNodes().get(i).getAttributs().get(email)!=null) {
					listes[i][0] = commandes.nodeCSV.getNodes().get(i).getAttributs().get(name);
					listes[i][1] = commandes.nodeCSV.getNodes().get(i).getAttributs().get(firstname);
					listes[i][2] = commandes.nodeCSV.getNodes().get(i).getAttributs().get(id);
					listes[i][3] = commandes.nodeCSV.getNodes().get(i).getAttributs().get(email);
				}
			}
			fireTableRowsInserted(0, commandes.nodeCSV.getNodes().size()-1);
		}else {
			listes = new String[0][columNames.size()];
			fireTableRowsInserted(0, 0);
		}
	}

	public void removeRow(int row) {
        if (row >= 0 && row < commandes.nodeCSV.getNodes().size()) {
        	commandes.nodeCSV.getNodes().remove(row);
            fireTableRowsDeleted(row, row);
        }
	}
	
	public void addStudent(node newStudent) {
		if(commandes.nodeCSV!=null) {
			commandes.nodeCSV.getNodes().add(newStudent);
		}
	}
	
	
}
