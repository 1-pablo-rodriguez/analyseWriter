package analyseWriter.action;

import java.awt.event.ActionEvent;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.AbstractAction;
import javax.swing.Action;
import javax.swing.ImageIcon;

import analyseWriter.fenetres.CustomInputDialogSimplePointCaseCoche;
import analyseWriter.fenetres.create;
import cXML.node;

public class actEvalFormatageDirect extends AbstractAction{
	{
        putValue( Action.NAME, "Formatage direct du paragraphe ?" );
        putValue( Action.SHORT_DESCRIPTION, "Evaluer la présence ou l'absence du formatage direct du paragraphe." );
        putValue( Action.SMALL_ICON, new ImageIcon(create.class.getResource("/resources/evalformatagedirectmini.png")) );
    }
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void actionPerformed(ActionEvent e) {
		node nod = (node) analyseWriter.fenetres.create.getSelectNode().getUserObject();
		String namestyle ="";
		String texteInsert = "<p><span style=\"color: red;\">Ce paragraphe ne possède pas de formatage direct.</span></p><br>";
		
		if(nod.getAttributs().get("text:style-name")!=null) {
			namestyle = nod.getAttributs().get("text:style-name");
			Pattern p = Pattern.compile("^P[0-9]{1,}$");
			Matcher m = p.matcher(namestyle);
			if(m.find()) {
				texteInsert = "<p><span style=\"color: red;\">Ce paragraphe possède un formatage direct ayant le style <u>"+namestyle+"</u>.</span></p><br>";
			}else {
				texteInsert = "<p><span style=\"color: red;\">Ce paragraphe ne possède pas un formatage direct.<br>"
						+ "Son style est <u>"+ namestyle +"</u>.</span></p><br>";
			}
		};
		
		CustomInputDialogSimplePointCaseCoche.showCustominputDialog(nod,"evalFormatageDirect",
				"<html><p>Si le node dans le fichier de l'étudiant par comparaison avec ce node,<br>"
				+ "contient une surcharge des formats de paragraphe et/ou de<br>"
				+ "caractères, <i>(style:name=Px)</i>, ou ne contient pas de surcharge au<br>"
				+ "style du paragraphe, alors l'étudiant aura les points ci-dessous.</p><br>"
				+ texteInsert
				+ "<p>Cochez la case pour placer ou supprimer la méthode sur tous les"
				+ "<br>nodes frères.</p><br>"
				+ "<p>Cliquez sur le bouton supprimer pour retirer la méthode<br>"
				+ "d'évaluation evalFormatageDirect.</p></html>",
				 new ImageIcon(create.class.getResource("/resources/evalformatagedirect.png")));
		analyseWriter.fenetres.create.getTextNodeSelect().refreshAffichage(nod);
	}

}
