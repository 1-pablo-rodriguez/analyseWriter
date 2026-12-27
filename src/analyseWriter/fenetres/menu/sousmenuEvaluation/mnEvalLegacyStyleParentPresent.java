package analyseWriter.fenetres.menu.sousmenuEvaluation;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actEvaluerLegacyStyleParentFalse;
import analyseWriter.action.actEvaluerLegacyStyleParentTrue;
import analyseWriter.fenetres.create;

public class mnEvalLegacyStyleParentPresent {
	public static JMenu menu(){
		JMenu mnEvaluerATraversAnalyseStyle = new JMenu("Evaluer la présence ou l'absence du style Parent");
		mnEvaluerATraversAnalyseStyle.setIcon(new ImageIcon(create.class.getResource("/resources/menulegacystyleparentpresentmini.png")));
		mnEvaluerATraversAnalyseStyle.add(new actEvaluerLegacyStyleParentTrue());
		mnEvaluerATraversAnalyseStyle.add( new actEvaluerLegacyStyleParentFalse());
		return mnEvaluerATraversAnalyseStyle;
	}
}
