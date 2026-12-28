package analyseWriter.baseEvaluations;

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
public class myTableBaseEvaluation  extends AbstractTableModel{
	private List<node> evaluationsAffichees = List.of();
	private String[][] evaluation = new String[0][6]; 
	private List<String> columNames = new ArrayList<>(Arrays.asList(new String[] {"Nom de l'évaluation","Date de création","Date de modification","Titre de l'exercice","Propriété personnalisé Sujet","Nom du fichier d'analyse"}));
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public int getRowCount() {
		return evaluation.length;
	}

	@Override
	public int getColumnCount() {
		return columNames.size();
	}

	@Override
	public String getValueAt(int rowIndex, int columnIndex) {
		return evaluation[rowIndex][columnIndex];
	}
	

	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		evaluation[rowIndex][columnIndex] = (String) aValue;
		fireTableCellUpdated(rowIndex, columnIndex);
	}

	public String getColumnName(int column) {
        return columNames.get(column);
    }
	
	public String getNameEvaluation(int rowIndex){
		return evaluation[rowIndex][0];
	}

	
	public node getEvaluationAffichee(int ligne) {
		return evaluationsAffichees.get(ligne);
	}

	public void addOrUpdate() {
		evaluationsAffichees = commandes.evaluationsBase == null ? List.of()
				: List.copyOf(commandes.evaluationsBase.getNodes());
		evaluation = new String[evaluationsAffichees.size()][columNames.size()];
		for(int i = 0 ; i<evaluationsAffichees.size();i++) {
			node evaluationAffichee = evaluationsAffichees.get(i);
			String dateCreation ="";
			evaluation[i][0] = evaluationAffichee.getAttributs().get("name");
			if(evaluationAffichee.getAttributs().get("date")!=null) {
				dateCreation = analyseWriter.calcul.formatDateWriter.DateEnClairFR(  analyseWriter.calcul.formatDateWriter.DateLibreOffice(evaluationAffichee.getAttributs().get("date") ));
			}
			evaluation[i][1] = dateCreation;
			if(evaluationAffichee.getAttributs().get("dateModification")!=null) {
				evaluation[i][2] =  analyseWriter.calcul.formatDateWriter.DateEnClairFR(  analyseWriter.calcul.formatDateWriter.DateLibreOffice(evaluationAffichee.getAttributs().get("dateModification") ));
			}else {
				evaluation[i][2] =  dateCreation;
			}
			node fichier = evaluationAffichee.retourneFirstEnfantsByName("fichier");
			evaluation[i][3] = fichier.getAttributs().get("titre");
			evaluation[i][4] = fichier.getAttributs().get("metaSujet");
			evaluation[i][5] = fichier.getAttributs().get("analysis_filename");
		}
		fireTableDataChanged();
    }


	
}
