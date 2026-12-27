package analyseWriter.baseListesEtudiants;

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
import java.text.ParseException;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import cXML.Run;
import cXML.node;

public class ecritureBaseListesEtudiants {

	
	private static boolean erreur = false;
	
	public ecritureBaseListesEtudiants(node csv) {
		erreur = false;
		
		if(csv==null) {
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
						+ "<p>Le fichier CSV est null.</p></html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			return;
		}
		
		if(csv.isVide()) {
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
						+ "<p>Le fichier CSV est vide.</p></html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			return ;
		}
		
		File file = null;
		String	directoryName = Paths.get("").toAbsolutePath().toString();
		 
		if(commandes.os.contains("Win")) {
			file = new File(directoryName + "\\" + "base_listes_etudiants.xml");
		}else {
			file = new File(directoryName + "/" + "base_listes_etudiants.xml");
		}

		if(!Files.isWritable(file.toPath())) {
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
						+ "<p>"+ file.getAbsolutePath() +"</p><p>Vous devez avoir des droits pour écrire dans ce dossier.</p></html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			return;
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
				
				Pattern p = Pattern.compile("<\\bfileCSV\\b.{1,100}\\bnameListStudent\\b=\\\""+ csv.getAttributs().get("nameListStudent") +"\\\".*?<\\/\\bfileCSV\\b>");
				Matcher m = p.matcher(baseToString);
				
				if(m.find()) {
					//Supprime le node fileCSV pour le remplacer par le nouveau.
					debut = baseToString.substring(0,m.start());
					fin = baseToString.substring(m.end());
					String codeXMLEvaluation = Run.ecritureNode(csv, 0).toString().replace("\t","").replace("\r", "").replace("\n", "").replaceAll(">/{1,}<","><");
					XMLBase = debut + codeXMLEvaluation + fin;
				}else {
					//Ajoute une nouvelle liste (fileCSV) au début de la base
					p = Pattern.compile("<ListesEtudiants.*?>");
					m = p.matcher(baseToString);
					if(m.find()) {
						debut = baseToString.substring(0,m.end());
						fin = baseToString.substring(m.end());
						String codeXMLEvaluation = Run.ecritureNode(csv, 0).toString().replace("\t","").replace("\r", "").replace("\n", "").replaceAll(">/{1,}<","><");
						XMLBase = debut + codeXMLEvaluation + fin;
					}
					
				}
				
				 try {
					 
					// écriture du node
					Path outputFilePath = file.toPath();
					BufferedWriter  fichier = Files.newBufferedWriter(outputFilePath, StandardCharsets.UTF_8);
					fichier.write(XMLBase);
					fichier.close();
					
					JFrame frame = new JFrame();
					JLabel texte = new JLabel("<html><h1>Enregistrement réussi</h1><p>La liste <b>"+csv.getAttributs().get("nameListStudent")+ "</b> a été enregistrée dans la base de données.</p>"
							+ "<p>"+ file.getAbsolutePath() +"</p></html>");
					JOptionPane.showMessageDialog(frame, texte);
				
				 } catch (IOException e) {
					 JFrame frame = new JFrame();
						JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
									+ "<p>"+e.getMessage()+"</p></html>");
						JOptionPane.showMessageDialog(frame, texte);
						erreur=true;
					e.printStackTrace();
				}
				
			}catch (Exception e) {
				
			}
		}
	}

	/**
	 * Mise à jour de la base liste des étudiants.
	 */
	public static void majBaseListesEtudiant() {
		erreur=false;
		
		if(commandes.listesEtudiants==null) {
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>La liste des étudiant est nulle.</h1>"
						+ "</html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			return;
		}
		
		
		File file = null;
		String	directoryName = Paths.get("").toAbsolutePath().toString();
		 
		if(commandes.os.contains("Win")) {
			file = new File(directoryName + "\\" + "base_listes_etudiants.xml");
		}else {
			file = new File(directoryName + "/" + "base_listes_etudiants.xml");
		}

		if(!Files.isWritable(file.toPath())) {
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
						+ "<p>"+ file.getAbsolutePath() +"</p><p>Vous devez avoir des droits pour écrire dans ce dossier.</p></html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			return;
		}
		
		
		// écriture du node
		
		try {
			Path outputFilePath = file.toPath();
			BufferedWriter  fichier = Files.newBufferedWriter(outputFilePath, StandardCharsets.UTF_8);
			Date aujourdhui = new Date();
			commandes.listesEtudiants.getAttributs().put("date", analyseWriter.calcul.formatDateWriter.DateLibreOffice(aujourdhui));
			commandes.listesEtudiants.getAttributs().put("version",commandes.version);
			fichier.write(commandes.listesEtudiants.ecritureXML().toString());
			fichier.close();
		} catch (IOException | ParseException e) {
			// TODO Auto-generated catch block
			JFrame frame = new JFrame();
			JLabel texte = new JLabel("<html><h1>L'écriture n'a pas réussi</h1>"
						+ "<p>"+e.getMessage()+"</p></html>");
			JOptionPane.showMessageDialog(frame, texte);
			erreur=true;
			e.printStackTrace();
		}			
		
	}

	public static boolean isErreur() {
		return erreur;
	}
	

}

