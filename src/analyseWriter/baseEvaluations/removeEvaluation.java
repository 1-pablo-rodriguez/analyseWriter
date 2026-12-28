package analyseWriter.baseEvaluations;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import cXML.node;

public class removeEvaluation {

	public removeEvaluation(node evaluation) {
		Path index = IndexBaseEvaluation.fichierActif();
		if (IndexBaseEvaluation.estIndex(index)) {
			try {
				Path archive = IndexBaseEvaluation.retirer(index, evaluation);
				JOptionPane.showMessageDialog(null, "L’évaluation a été retirée de l’index.\nFichier archivé : " + archive);
			} catch (IOException e) {
				JOptionPane.showMessageDialog(null, "Impossible de retirer l’évaluation.\n" + e.getMessage(),
						"Base des évaluations", JOptionPane.ERROR_MESSAGE);
			}
			return;
		}
		String directoryName = "";
		
		
		File file = null;
		if(commandes.PathBaseEvaluationDefaut) {
			directoryName = Paths.get("").toAbsolutePath().toString();
		}else {
			directoryName = commandes.PathBaseEvaluations;
		}
		 
		if(commandes.os.contains("Win")) {
			file = new File(directoryName + "\\" + commandes.NameBaseEvaluations);
		}else {
			file = new File(directoryName + "/" + commandes.NameBaseEvaluations);
		}
			
		
		String debut="";
		String fin="";
		String XMLBase="";
		
		if(file!=null) {
			//Lecture de la base de données
			BufferedReader br;
			try {
				br = new BufferedReader(
				        new InputStreamReader(
				            new FileInputStream(file.getAbsoluteFile()), "UTF-8"));
				String line;
				StringBuilder targetString = new StringBuilder();
				while ((line = br.readLine()) != null) {
					targetString.append(line);
				}
				String baseToString = targetString.toString().replace("\t","").replace("\r", "").replace("\n", "").replaceAll(">/{1,}<","><");
				
				Pattern p = Pattern.compile("<\\bevaluation\\b.{1,800}\\bdate\\b=\\\""+ evaluation.getAttributs().get("date") +"\\\".*?<\\/\\bevaluation\\b>");
				Matcher m = p.matcher(baseToString);
				

				
				if(m.find()) {
					//Supprime le node évluation pour le remplacer par le nouveau.
					debut = baseToString.substring(0,m.start());
					fin = baseToString.substring(m.end());
					XMLBase = debut + fin;
				}

				
				 try {					 
					// écriture du node
					Path outputFilePath = file.toPath();
					if (Files.isWritable(outputFilePath)) {
						BufferedWriter  fichier = Files.newBufferedWriter(outputFilePath, StandardCharsets.UTF_8);
						fichier.write(XMLBase);
						fichier.close();
						
						JFrame frame = new JFrame();
						JLabel texte = new JLabel("<html><h1>Suppression réussi</h1><p>L'évaluation <b>"+evaluation.getAttributs().get("name")+ "</b> a été supprimée dans la base de données.</p>"
								+ "<p>"+ file.getAbsolutePath() +"</p></html>");
						JOptionPane.showMessageDialog(frame, texte);
					}else {
						JFrame frame = new JFrame();
						JLabel texte = new JLabel("<html><h1>La suppression n'a pas réussi</h1><p>L'évaluation <b>"+evaluation.getAttributs().get("name")+ "</b> n'a pas été supprimée dans la base de données.</p>"
									+ "<p>"+ file.getAbsolutePath() +"</p><p>Vous devez avoir des droits pour écrire dans ce dossier.</p></html>");
						JOptionPane.showMessageDialog(frame, texte);
					}
					
					
				
				 } catch (IOException e) {
					 JFrame frame = new JFrame();
						JLabel texte = new JLabel("<html><h1>La suppression n'a pas réussi</h1><p>L'évaluation <b>"+evaluation.getAttributs().get("name")+ "</b> n'a pas été supprimée dans la base de données.</p>"
									+ "<p>"+ file.getAbsolutePath() +"</p><p>"+e.getMessage()+"</p></html>");
						JOptionPane.showMessageDialog(frame, texte);
					e.printStackTrace();
				}
				
			}catch (Exception e) {
				
			}
		}

	}
}
	

