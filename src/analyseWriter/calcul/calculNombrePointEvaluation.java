package analyseWriter.calcul;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JOptionPane;

import analyseWriter.MEPTL.commandes;
import analyseWriter.list.listMethodeEvaluationAnalyseWriter;
import cXML.node;

public class calculNombrePointEvaluation {

	/**
	 * Ensemble des points dans les différents node principaux.
	 * @return
	 */
	public static ArrayList<String> calculPointDansToutExercice(){
		ArrayList<String> ListeNodeEvaluer =  new ArrayList<String>();;
		for(int i = 0 ; i < commandes.sujet.getNodes().size();i++) {
			if(!commandes.sujet.getNodes().get(i).getNomElt().equals("setting")) {
				ListeNodeEvaluer.add(commandes.sujet.getNodes().get(i).getNomElt() + " " +
						String.valueOf(calculNombreDepoint(commandes.sujet.getNodes().get(i), 0)) + " " +
						String.valueOf(commandes.sujet.getNodes().get(i).getAttributs().get("poids")));
			}
		}
		return ListeNodeEvaluer;
	}
	
	
	public static int calculNombreDepoint(node nod, int point) {
		
		if(nod.getAttributs().get("evaluer")!=null) if(nod.getAttributs().get("evaluer").equals("true")){
			
			if(nod.getAttributs().get("allContent")!=null) {
				  Pattern pt = Pattern.compile("[0-9]{1,}$");
			      Matcher match= pt.matcher(nod.getAttributs().get("allContent"));
			        if(match.find()) {
			        	String s= match.group();
			        	try {
							point = point + Integer.valueOf(s);
						} catch (Exception e) {
							JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut allContent");
						}
			        } 
			}
		
			if(nod.getAttributs().get("evalNameInitialCreator")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNameInitialCreator"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNameInitialCreator");
				}
			}
			
			if(nod.getAttributs().get("evalNameCreator")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNameCreator"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNameCreator");
				}
			}
			
			// méthode evalNameNode
			if(nod.getAttributs().get("evalNameNode")!=null) {
				point = determinePointAvecMethodePouvantEtreDansStyleStyle(nod, "evalNameNode", point);
			}
			
			// méthode evalNamePage
			if(nod.getAttributs().get("evalNamePage")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNamePage"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNamePage");
				}
			}
			
			if(nod.getAttributs().get("evalNumeroPage")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNumeroPage"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNumeroPage");
				}
			}
			
			if(nod.getAttributs().get("evalNumeroAbsoluePage")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNumeroAbsoluePage"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNumeroAbsoluePage");
				}
			}
			
			if(nod.getAttributs().get("evalEntetePasActive")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalEntetePasActive"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalEntetePasActive");
				}
			}
			
			if(nod.getAttributs().get("evalPiedPageActive")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalPiedPageActive"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalEntetePasActive");
				}
			}
			
			if(nod.getAttributs().get("evalPlacement")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalPlacement"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalPlacement");
				}
			}
			
			if(nod.getAttributs().get("evalNameLegacyStyle")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNameLegacyStyle"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalPlacement");
				}
			}
			
			if(nod.getAttributs().get("evalFirstChild")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalFirstChild"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalFirstChild");
				}
			}
			
			if(nod.getAttributs().get("evalLastChild")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalLastChild"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalLastChild");
				}
			}
			
			if(nod.getAttributs().get("evalAncrageNumeroAbsoluePage")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalAncrageNumeroAbsoluePage"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalAncrageNumeroAbsoluePage");
				}
			}
			
			if(nod.getAttributs().get("evalFormatageDirect")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalFormatageDirect"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalFormatageDirect");
				}
			}
			
			if(nod.getAttributs().get("evalSautPageColonne")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalSautPageColonne"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalSautPageColonne");
				}
			}
			
			if(nod.getAttributs().get("evalPasParagrapheVide")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalPasParagrapheVide"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalPasParagrapheVide");
				}
			}
			
			// méthode evalLegacyStyleParentPresent
			if(nod.getAttributs().get("evalLegacyStyleParentPresent")!=null) {
				point = determinePointAvecMethodePouvantEtreDansStyleStyle(nod, "evalLegacyStyleParentPresent", point);
			}
			
			if(nod.getAttributs().get("evalNombreDePageMaxi")!=null) {
				try {
					String valeur =  nod.getAttributs().get("evalNombreDePageMaxi");
					String A =  valeur.substring(valeur.lastIndexOf("page")+4, valeur.length());
					point = point + Integer.valueOf(A);
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNombreDePageMaxi");
				}
			}
			
			if(nod.getAttributs().get("evalNombreDePageMini")!=null) {
				try {
					String valeur =  nod.getAttributs().get("evalNombreDePageMini");
					String A =  valeur.substring(valeur.lastIndexOf("page")+4, valeur.length());
					point = point + Integer.valueOf(A);
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNombreDePageMini");
				}
			}
			
			if(nod.getAttributs().get("evalnombreparagraphe")!=null) {
				try {
					String valeur =  nod.getAttributs().get("evalnombreparagraphe");
					valeur = valeur.replace("evalnombreparagraphe_", "");
					valeur = valeur.replaceAll(":[0-9]{1,}", "");
					point = point + Integer.valueOf(valeur);
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNombreDePageMini");
				}
			}
			
			if(nod.getAttributs().get("evalNameSequence")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalNameSequence"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNameSequence");
				}
			}
			
			if(nod.getAttributs().get("evalTABAlignementAGauche")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalTABAlignementAGauche"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNameSequence");
				}
			}
			
			if(nod.getAttributs().get("evalTABStyleLeaderDefault")!=null) {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get("evalTABStyleLeaderDefault"));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut evalNameSequence");
				}
			}
			
			//***********************************************
			//** Les points par la méthode analyseStyle ***** 
			//***********************************************
			if(nod.getAttributs().get("analyseStyle")!=null) {
				if(nod.getAttributs().get("analyseStyle").equals("true")) {
					String nomDuStyle = nod.getAttributs().get("text:style-name");
					node nodeStyleStyle = commandes.sujet.retourneFirstNodeByNameAndAttributValueExactStrict("style:style", "style:name", nomDuStyle);
					if(nodeStyleStyle.getAttributs().get("EvaluerATraversAnalyseStyle")!=null) {
						if(nodeStyleStyle.getAttributs().get("EvaluerATraversAnalyseStyle").equals("true")) {
							point = calculNombreDePointDeAnalyseStyle(nodeStyleStyle, point);
						}
					}
				}
			}
			
			
			Enumeration<String> key = nod.getAttributs().keys();
			while(key.hasMoreElements()) {
				String k = key.nextElement();
				if(nod.getAttributs().get(k).contains("‽")) {
					Pattern pt = Pattern.compile("[0-9]{1,}$");
				      Matcher match= pt.matcher(nod.getAttributs().get(k));
				        if(match.find()) {
				        	String s= match.group();
				        	try {
								point = point + Integer.valueOf(s);
							} catch (Exception e) {
								JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut "+ k);
							}
				        } 
				}
			}


			
			
			for(int i = 0 ; i < nod.getNodes().size();i++) {
				if(nod.getNodes().get(i)!=null) {
					if(!nod.getNodes().get(i).getNomElt().equals("style:default-style")) {
						point = calculNombreDepoint(nod.getNodes().get(i), point);
					}
				}
			}
			
		}
		return point;
		
		
	}
	

	// détermine le point si la méthode peut être dans un node style:style pouvant être évaluer au travers d'analyseStyle.
	private static Integer determinePointAvecMethodePouvantEtreDansStyleStyle(node nod, String nameAttribut,Integer point) {
		node nodeStyleStyle = nod.retourneParentByNameNode("style:style");
		if(nodeStyleStyle!=null) {
			if(nodeStyleStyle.getAttributs().get("EvaluerATraversAnalyseStyle")!=null) {
				if(nodeStyleStyle.getAttributs().get("EvaluerATraversAnalyseStyle").equals("false")) {
					try {
						point = point + Integer.valueOf(nod.getAttributs().get(nameAttribut));
					} catch (Exception e) {
						JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut " + nameAttribut);
					}
				}
			}else {
				try {
					point = point + Integer.valueOf(nod.getAttributs().get(nameAttribut));
				} catch (Exception e) {
					JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut " + nameAttribut);
				}
			}
		}else {
			try {
				point = point + Integer.valueOf(nod.getAttributs().get(nameAttribut));
			} catch (Exception e) {
				JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut " + nameAttribut);
			}
		}
		
		return point;
	}
	
	
	/**
	 * Calcul les points d'un style évalué par la méthode analyseStyle.<br>
	 * @param nod
	 * @param point
	 * @return
	 */
	private static int calculNombreDePointDeAnalyseStyle(node nod, int point) {
		if(nod!=null) {
			if(nod.getAttributs().get("evaluer")!=null) if(nod.getAttributs().get("evaluer").equals("true")){

				Enumeration<String> key = nod.getAttributs().keys();
				while(key.hasMoreElements()) {
					String k = key.nextElement();
					if(nod.getAttributs().get(k).contains("‼")) {
						Pattern pt = Pattern.compile("[0-9]{1,}$");
					      Matcher match= pt.matcher(nod.getAttributs().get(k));
					        if(match.find()) {
					        	String s= match.group();
					        	try {
									point = point + Integer.valueOf(s);
								} catch (Exception e) {
									JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut "+ k);
								}
					        } 
					}
					
					if(listMethodeEvaluationAnalyseWriter.isMethodeEvaluationAnalyseWriterAvecPoint(k)) {
						point = point + Integer.valueOf(nod.getAttributs().get(k));
					}
				}
				
				if(nod.getNodes().size()>0) {
					for(int i = 0 ; i < nod.getNodes().size();i++) {
						point =  calculNombreDePointDeAnalyseStyle(nod.getNodes().get(i), point);
					}
				}
				
			}
		}
		return point;
	}
		
		/**
		 * Calcul les points d'un style évalué par la méthode analyseStyle et qui hérite du node nod.<br>
		 * @param nod
		 * @param point
		 * @return
		 */
		@SuppressWarnings("unused")
		private static int calculNombreDePointDepuisUnStyleDeAnalyseStyle(node nod, int point) {
	
			Enumeration<String> key = nod.getAttributs().keys();
			while(key.hasMoreElements()) {
				String k = key.nextElement();
				if(nod.getAttributs().get(k).contains("‼")||nod.getAttributs().get(k).contains("‽")) {
					Pattern pt = Pattern.compile("[0-9]{1,}$");
				      Matcher match= pt.matcher(nod.getAttributs().get(k));
				        if(match.find()) {
				        	String s= match.group();
				        	try {
								point = point + Integer.valueOf(s);
							} catch (Exception e) {
								JOptionPane.showInternalMessageDialog(null, "Erreur dans la valeur de l'attribut "+ k);
							}
				        } 
				}
				
				if(listMethodeEvaluationAnalyseWriter.isMethodeEvaluationAnalyseWriterAvecPoint(k)) {
					point = point + Integer.valueOf(nod.getAttributs().get(k));
				}
			}
			
			if(nod.getNodes().size()>0) {
				for(int i = 0 ; i < nod.getNodes().size();i++) {
					point =  calculNombreDePointDepuisUnStyleDeAnalyseStyle(nod.getNodes().get(i), point);
				}
			}
			
			return point;

	}
	
}
