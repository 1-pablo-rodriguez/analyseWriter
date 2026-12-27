package analyseWriter.fenetres;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URISyntaxException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.swing.JEditorPane;
import javax.swing.event.HyperlinkEvent;
import javax.swing.text.DefaultCaret;

import analyseWriter.MEPTL.commandes;
import analyseWriter.calcul.calculIntervalleBaremeABCDE;
import analyseWriter.calcul.calculNotesProgression;
import analyseWriter.evaluer.evaluation;
import analyseWriter.list.descriptionNode;
import analyseWriter.list.listeAttributsAnalyseWriter;
import cXML.node;

public class afficheText extends JEditorPane {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	 public afficheText() {
			
		 // Appel du constructeur de la classe parente
	    super();
	
	    // Ajout d'un gestionnaire d'événements pour détecter les clics sur les liens
	    this.addHyperlinkListener(e -> {
	        if (e.getEventType() == HyperlinkEvent.EventType.ACTIVATED) {
	                // Ouvrir le lien dans le navigateur par défaut
	                try {
						Desktop.getDesktop().browse(e.getURL().toURI());
					} catch (IOException e1) {

						e1.printStackTrace();
					} catch (URISyntaxException e1) {
						e1.printStackTrace();
					}
	        }
	    });
	 }
	

	
	/**
	 * Raffraichie l'affichage de la fenête create lorsque selection d'un node.
	 * @param nod
	 */
	public void refreshAffichage(node nod) {
		
		//Important pour l'affichage car affiche le texte toujours au début en haut de l'affichage.
		DefaultCaret caret = (DefaultCaret) this.getCaret();
		caret.setUpdatePolicy(DefaultCaret.NEVER_UPDATE);
		
		if(nod!=null) {
			setContentType("text/html");
			node nodeParent = nod.getParent();
	
			String imageAllContent = "<img src="+afficheText.class.getResource("/resources/allcontentmini.png").toString()+">";
			String imageTitre = "<img src="+afficheText.class.getResource("/resources/titremini.png").toString()+">";
			String imageSaut = "<img src="+afficheText.class.getResource("/resources/sautmini.png").toString()+">";
			String imageaddmenu = "<img src="+afficheText.class.getResource("/resources/addmenumini.png").toString()+">";
			String imagerechercheIndex = "<img src="+afficheText.class.getResource("/resources/rechercheindexmini.png").toString()+">";
			String imagerechercheContenuExact = "<img src="+afficheText.class.getResource("/resources/recherchecontenumini.png").toString()+">";
			String imagereanalyseStyle = "<img src="+afficheText.class.getResource("/resources/evaluerstylemini.png").toString()+">";
			String imagereEvaleNode = "<img src="+afficheText.class.getResource("/resources/evalnodemini.png").toString()+">";
			String imagereRechercheAncragePage= "<img src="+afficheText.class.getResource("/resources/rechercheancragepagemini.png").toString()+">";
			String imagereRecherchePlusProcheVoisin= "<img src="+afficheText.class.getResource("/resources/recherchecontenuplusprochevoisinmini.png").toString()+">";
			String imagerePremierAuteur= "<img src="+afficheText.class.getResource("/resources/auteurcreateurmini.png").toString()+">";
			String imagereDernierEditeur= "<img src="+afficheText.class.getResource("/resources/auteurediteurmini.png").toString()+">";
			String imageAtraversAnalyseStyle= "<img src="+afficheText.class.getResource("/resources/atraversanalysestylemini.png").toString()+">";
			String imageEntetePasActive= "<img src="+afficheText.class.getResource("/resources/entetenonmini.png").toString()+">";
			String imagePiedPagePasActive= "<img src="+afficheText.class.getResource("/resources/piedpagenonmini.png").toString()+">";
			String imageEvalNameSequence= "<img src="+afficheText.class.getResource("/resources/evalnamesequencemini.png").toString()+">";
			String imageEvalNamePage= "<img src="+afficheText.class.getResource("/resources/evalnamepagemini.png").toString()+">";
			String imagePoids= "<img src="+afficheText.class.getResource("/resources/poidsmini.png").toString()+">";
			String imageEvalNumeroPage= "<img src="+afficheText.class.getResource("/resources/evalnumeropagemini.png").toString()+">";
			String imageEvalNumeroAbsoluePage= "<img src="+afficheText.class.getResource("/resources/evalnumeroabsoluepagemini.png").toString()+">";
			String imageEvalTextUserDefined= "<img src="+afficheText.class.getResource("/resources/evaltextuserdefinedmini.png").toString()+">";
			String imageEnteteActive= "<img src="+afficheText.class.getResource("/resources/enteteouimini.png").toString()+">";
			String imagePiedPageActive= "<img src="+afficheText.class.getResource("/resources/piedpageouimini.png").toString()+">";
			String imageOU= "<img src="+afficheText.class.getResource("/resources/oumini.png").toString()+">";
			String imageEvalPlacement= "<img src="+afficheText.class.getResource("/resources/ordreparagraphemini.png").toString()+">";
			String imageMarqueNode= "<img src="+afficheText.class.getResource("/resources/marquenodemini.png").toString()+">";
			String imageEvalNameLegacyStyle= "<img src="+afficheText.class.getResource("/resources/heritagestylemini.png").toString()+">";
			String imageInformation= "<img src="+afficheText.class.getResource("/resources/informationmini.png").toString()+">";
			String imageDernierEnfant= "<img src="+afficheText.class.getResource("/resources/dernierenfantmini.png").toString()+">";
			String imagePremierEnfant= "<img src="+afficheText.class.getResource("/resources/premierenfantmini.png").toString()+">";
			String imageIsDoublon= "<img src="+afficheText.class.getResource("/resources/rechercheDoublonmini.png").toString()+">";
			String imageEvalAncrageNumeroAbsoluPage= "<img src="+afficheText.class.getResource("/resources/evalnumeropageancragemini.png").toString()+">";
			String imageEvalFormatageDirect= "<img src="+afficheText.class.getResource("/resources/evalformatagedirectmini.png").toString()+">";
			String imageEvalSautPageColonne= "<img src="+afficheText.class.getResource("/resources/sautpagecolonnemini.png").toString()+">";
			String imageEvalPasParagrapheVide= "<img src="+afficheText.class.getResource("/resources/evalpasparagraphevidemini.png").toString()+">";
			String imageEvalNombreDePageMaxi= "<img src="+afficheText.class.getResource("/resources/evalnombredepagemaximini.png").toString()+">";
			String imageEvalNombreDePageMini= "<img src="+afficheText.class.getResource("/resources/evalnombredepageminimini.png").toString()+">";
			String imageEvalLegacyStyleParentPresent= "<img src="+afficheText.class.getResource("/resources/menulegacystyleparentpresentmini.png").toString()+">";
			String imageEvalTabAlignGauche= "<img src="+afficheText.class.getResource("/resources/evaltabalgngauchemini.png").toString()+">";
			String imageEvalTabStyleLeader= "<img src="+afficheText.class.getResource("/resources/evaltabstyleleadermini.png").toString()+">";
			String imageEvalnombreparagraphe= "<img src="+afficheText.class.getResource("/resources/evalnombreparagraphemini.png").toString()+">";
			
			
			StringBuilder sb = new StringBuilder();
			
			sb.append(baliseStyle.balise());
			
			if(nodeParent!=null) sb.append("<p class=\"p1\">Node parent = " + nodeParent.getNomElt() + "</p>");
			sb.append("<p class=\"p1\">Niveau = " + nod.getLevel() + "</p><br>");
			sb.append("<hr><br><h1>Nom du node : " + nod.getNomElt() + "</h1>" + descriptionNode.description(nod.getNomElt())+"<br><hr>");
			
			//*********************************************
			//** sous titre pour identifier les éléments **
			//*********************************************
			if(nod.getNomElt().equals("style:style")) {
				sb.append("<h2>Nom du style : " + nod.getAttributs().get("style:name")+ "</h2><br>");
			}
			if(nod.getNomElt().equals("draw:frame")) {
				sb.append("<h2>Nom du frame : " + evaluation.withoutCodeAndPointPourRechercheContenuExact(nod.getAttributs().get("draw:name"))+ "</h2><br>");
			}
			if(nod.getNomElt().equals("style:master-page")) {
				if(nod.getAttributs().get("style:display-name")!=null) {
					sb.append("<h2>Nom du style de page : " + nod.getAttributs().get("style:display-name")+  "</h2><br>");
				}else {
					sb.append("<h2>Nom du style de page : " + nod.getAttributs().get("style:name")+  "</h2><br>");
				}
			}
			if(nod.getNomElt().equals("page")) {
				sb.append("<h2>Numero absolue de la page : " + evaluation.withoutCodeAndPointPourRechercheContenuExact(nod.getAttributs().get("numeroabsolue"))
				+ " - Numerotation de la page : " + evaluation.withoutCodeAndPointPourRechercheContenuExact(nod.getAttributs().get("numero"))+  "</h2><br>");
			}
			
			
			//********************************************************
			//** Le logo d'analyseWriter lorsque le node est évalué **
			//********************************************************
			if(nod.getAttributs().get("evaluer")!=null) if(nod.getAttributs().get("evaluer").equalsIgnoreCase("true")) {
				sb.append("<p><img src="+afficheText.class.getResource("/resources/evalwriter.png").toString()+"> Ce node est évalué.</p>");
			}
			
			if(nod.getAttributs().size()>0) {
				if(nod.getAttributs().size()==1) sb.append("<br><h4><u>L'ATTRIBUT DU NODE</u></h4>");
				if(nod.getAttributs().size()>1) sb.append("<br><h4><u>LES ATTRIBUTS DU NODE</u></h4>");
			}
			
			if(nod.getAttributs().size()<=0) {
				if(nod.getAttributs().size()==1) sb.append("<br><h4><u>PAS D'ATTRIBUT DANS CE NODE</u></h4>");
			}
			
			if(nod.getNomElt().equals("OU")) {
				sb.append("<li class=\"p4\">"+ imageOU + " <b> Méthode OU </b></li>");
			}
			
			Enumeration<String> key = nod.getAttributs().keys();
			List<String> Lesattributsdunode = new ArrayList<String>();
			while(key.hasMoreElements()) {
				String K = key.nextElement();
				Lesattributsdunode.add(K);
			}
			
			//permet le tri par ordre alphabétique des clés du dictionnaire
			Lesattributsdunode = Lesattributsdunode.stream().sorted().collect(Collectors.toList());
			
			//Affichage des informations de l'évaluation du node
			if(nod.getAttributs().get("evaluer")!=null) if(nod.getAttributs().get("evaluer").equals("true")) {
				sb.append("<br>");
				sb.append("<ul>");
				sb.append("<p><b><u>Les attributs d'analyseWriter</u></b></p>");
				for(int i=0; i < Lesattributsdunode.size();i++) {
					if(listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
						if(Lesattributsdunode.get(i).equals("allContent")) {
							Pattern p = Pattern.compile("[1-9]$|[0-9]{2,}$");
							Matcher m = p.matcher(nod.getAttributs().get(Lesattributsdunode.get(i)));
							if(m.find()) {
								sb.append("<li class=\"p4\">"+imageAllContent + "<b> " + Lesattributsdunode.get(i) + "=\"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
							}
						}
						if(Lesattributsdunode.get(i).equals("marquenode")) {
							if(nod.getAttributs().get(Lesattributsdunode.get(i)).length()>0) {
								sb.append("<li class=\"p4\">"+imageMarqueNode + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
							}
						}if(Lesattributsdunode.get(i).equals("information")) {
							if(nod.getAttributs().get(Lesattributsdunode.get(i)).length()>0) {
								sb.append("<li class=\"p4\">"+imageInformation + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
							}
						}
						if(Lesattributsdunode.get(i).equals("titre")||Lesattributsdunode.get(i).equals("titre1")||Lesattributsdunode.get(i).equals("titre2")||Lesattributsdunode.get(i).equals("titre3")) {
							if(nod.getAttributs().get(Lesattributsdunode.get(i)).length()>0) {
								sb.append("<li class=\"p4\">"+imageTitre + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
							}
						}
						if(Lesattributsdunode.get(i).equals("saut") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imageSaut + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("addmenu") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imageaddmenu + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("recherche_index") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imagerechercheIndex + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("recherche_contenu_exact") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imagerechercheContenuExact + "<b> " + Lesattributsdunode.get(i) + "=\"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("analyseStyle") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imagereanalyseStyle + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNameNode") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagereEvaleNode + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("recherche_anchor-page-number") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imagereRechercheAncragePage + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("recherche_contenu_plus_proche_voisin") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imagereRecherchePlusProcheVoisin + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNameInitialCreator") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagerePremierAuteur + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNameCreator") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagereDernierEditeur + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("EvaluerATraversAnalyseStyle") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imageAtraversAnalyseStyle + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalEntetePasActive") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEntetePasActive + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalPiedPagePasActive") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagePiedPagePasActive + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNameSequence") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalNameSequence + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNamePage") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalNamePage + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNumeroPage") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalNumeroPage + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNumeroAbsoluePage") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalNumeroAbsoluePage + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}					
						if(Lesattributsdunode.get(i).equals("poids") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagePoids + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalTextUserDefined") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalTextUserDefined + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalEnteteActive") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEnteteActive + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalPiedPageActive") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagePiedPageActive + "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalPlacement") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalPlacement+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalLastChild") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageDernierEnfant+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalFirstChild") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imagePremierEnfant+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNameLegacyStyle") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalNameLegacyStyle+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("isDoublon") && nod.getAttributs().get(Lesattributsdunode.get(i)).equals("true")) {
							sb.append("<li class=\"p4\">"+imageIsDoublon+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalAncrageNumeroAbsoluePage") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalAncrageNumeroAbsoluPage+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalFormatageDirect") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalFormatageDirect+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalSautPageColonne") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalSautPageColonne+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalPasParagrapheVide") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalPasParagrapheVide+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNombreDePageMaxi") && !nod.getAttributs().get(Lesattributsdunode.get(i)).isEmpty()) {
							sb.append("<li class=\"p4\">"+imageEvalNombreDePageMaxi+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalNombreDePageMini") && !nod.getAttributs().get(Lesattributsdunode.get(i)).isEmpty()) {
							sb.append("<li class=\"p4\">"+imageEvalNombreDePageMini+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalLegacyStyleParentPresent") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalLegacyStyleParentPresent+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalTABAlignementAGauche") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalTabAlignGauche+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalTABStyleLeaderDefault") && !nod.getAttributs().get(Lesattributsdunode.get(i)).equals("0")) {
							sb.append("<li class=\"p4\">"+imageEvalTabStyleLeader+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
						if(Lesattributsdunode.get(i).equals("evalnombreparagraphe")) {
							sb.append("<li class=\"p4\">"+imageEvalnombreparagraphe+ "<b> " + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
					}
				}
				sb.append("</ul>");
				
				sb.append("<br>");
				
				sb.append("<ul>");
				sb.append("<p><b><u>Les attributs de Writer</u></b></p>");
				for(int i=0; i < Lesattributsdunode.size();i++) {
					if(!listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
						if(!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‼")&&!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‽")) {
							sb.append("<li class=\"p2\"><b>" + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}else {
							sb.append("<li class=\"p5\"><b>" + Lesattributsdunode.get(i) + " = <span style=\"color:blue\">\"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</span></b></li>");
						}
					}
				}
				sb.append("</ul>");
			}
			
			//*****************************************
			//** Lorsque evaluer et faux ou null ******
			//*****************************************
			if(nod.getAttributs().get("evaluer")!=null) if(!nod.getAttributs().get("evaluer").equalsIgnoreCase("true")) {
				sb.append("<br>");
				sb.append("<ul>");
				sb.append("<p><b><u>Les attributs d'analyseWriter</u></b></p>");
				for(int i=0; i < Lesattributsdunode.size();i++) {
					if(listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
						sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
					}
				}
				sb.append("</ul>");
				sb.append("<br>");
				sb.append("<ul>");
				sb.append("<p><b><u>Les attributs de Writer</u></b></p>");
				for(int i=0; i < Lesattributsdunode.size();i++) {
					if(!listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
						if(!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‼")&&!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‽")) {
							sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}else {
							sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = <span style=\"color:blue\">\"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</span></b></li>");
						}
					}
				}
				sb.append("</ul>");
			}
			
			
			
			if(nod.getAttributs().size()>0) {
				if(nod.getAttributs().get("evaluer")==null) {
					sb.append("<br>");
					sb.append("<ul>");
					sb.append("<li class=\"p3\"><b><u>Les attributs d'analyseWriter</u></b></li>");
					for(int i=0; i < Lesattributsdunode.size();i++) {
						if(listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
							sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
						}
					}
					sb.append("</ul>");
					sb.append("<br>");
					sb.append("<ul>");
					sb.append("<li class=\"p3\"><b><u>Les attributs de Writer</u></b></li>");
					for(int i=0; i < Lesattributsdunode.size();i++) {
						if(!listeAttributsAnalyseWriter.isAttributAnalyseWriter(Lesattributsdunode.get(i))) {
							if(!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‼")&&!nod.getAttributs().get(Lesattributsdunode.get(i)).contains("‽")) {
								sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = \"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</b></li>");
							}else {
								sb.append("<li class=\"p3\"><b>" + Lesattributsdunode.get(i) + " = <span style=\"color:blue\">\"" + nod.getAttributs().get(Lesattributsdunode.get(i))+"\"</span></b></li>");
							}
						}
					}
					sb.append("</ul>");
				}
			}

			//**********************************
			//** Affiche le contenu d'un node **
			//**********************************
			if(!nod.getNomElt().equals("fichier")&&!nod.getNomElt().equals("setting")) {
				if(!nod.retourneLesContenusEnfants("").isEmpty()) {
					sb.append("<br><h4><u>Contenu</u></h4>" + nod.retourneLesContenusEnfants2("").replace("&apos;", "&#8217;") + "<br>" ); //+ nod.retourneLesContenusEnfants("")
				}
			}

			
			setText("<html>"+sb.toString()+"</html>");
			

		}else {
			setText("");
		}
					
	}

	/**
	 * Affiche le nombre de point d'un node.
	 * @param nod
	 * @param pointTotalNode
	 */
	public void AfficheTotalPoint(node nod, int pointTotalNode) {
		
		setContentType("text/html");
		node nodeParent = nod.getParent();

		
		StringBuilder sb = new StringBuilder();
		
		sb.append(baliseStyle.balise());

		if(nodeParent!=null) {
			sb.append("<p class=\"p1\">Parent = " + nodeParent.getNomElt() + "</p><br>");
		}
		sb.append("<hr><br><h1>Total des points dans le node : " + nod.getNomElt() + "</h1><br><hr>");

		sb.append("<p class=\"p5\">Uniquement les nodes évalués</p>");
		sb.append("<p class=\"p5\">TOTAL POINT = " + String.valueOf(pointTotalNode) + "</p>");

		setText("<html>"+sb.toString()+"</html>");
	}

	/**
	 * Affiche le nombre de point et la répartition dans les nodes principaux.</br>
	 * @param liste
	 */
	public void afficheListeDesPointsDansToutExercice(ArrayList<String> liste) {
		StringBuilder text = new StringBuilder();
		NumberFormat f = new DecimalFormat("##.00");
		text.append(baliseStyle.balise());
		text.append("<hr><h1><u>INFORMATIONS</u><h1><hr><br>");
		Double NbrPointDansExercice = 0.0;
		
		for(int i = 0 ; i < liste.size(); i++) {
			String[] A = liste.get(i).split(" ");
			
			double NbrPointApresPonderation = 0.0;
			int NbrPointBrut = 0;
			NbrPointBrut = Integer.valueOf(A[1]);
			NbrPointApresPonderation = NbrPointBrut*Double.valueOf(A[2]);
			
			NbrPointDansExercice = NbrPointDansExercice + NbrPointApresPonderation;
			
			if(NbrPointBrut>0) {
				text.append("<p><b><u>Dans le node "+ A[0] + "</u></b>.<br>"
						+ "Le nombre de point brut est de <b>" + A[1] + "</b><br>"
						+ "Le poids est de " + A[2]+ " soit un total de <span class=\"rouge\"><b>" + f.format(NbrPointApresPonderation) + "</b></span></p><br><hr>");
			}

		}
		text.append("<br>");
		text.append("<h3>Le nombre de point total dans l'exercice est de : " + f.format(NbrPointDansExercice) + "</h3>");
		setContentType("text/html");
		setText("<html>"+text.toString()+"</html>");
		
	}
	
	/**
	 * Affiche le chargement du fichier d'analyse.</br>
	 */
	public void afficheChargementFichierAnalyse(){
		String dateEnregistrementFichierAnalyse = "";
		String v = commandes.analyse_version;
		if(v.isEmpty()) v = commandes.version;
		
		StringBuilder text = new StringBuilder();
		text.append(baliseStyle.balise());
		text.append("<h1><u>INFORMATIONS</u>"
				+ "</h1><p>Fichier d'analyse créé avec la version : " + v + "</p>"
				+ "<p>Nom du fichier d'analyse : <b>"+ commandes.sujet.getAttributs().get("analysis_filename") + "</b></p>"
				+ "<p> Nom de l'évaluation : <b><span class=\"red\">"+ commandes.NameEvaluationCharger + "</span></b></p><hr><br>");
		text.append("<h3>Le titre de l'exercice est : <u>" + commandes.analyse_titre+"</u></h3>");
		text.append("<p>Le sujet (metaSujet) est : <b>" + commandes.analyse_metaSujet+"</b></p>");
		text.append("<p>L'auteur de l'exercice est : <b>" + commandes.analyse_auteur+"</b></p>");
		if(commandes.sujet.getAttributs().get("date")!=null) {
			dateEnregistrementFichierAnalyse = analyseWriter.calcul.formatDateWriter.DateEnClairFR(analyseWriter.calcul.formatDateWriter.DateLibreOffice(commandes.sujet.getAttributs().get("date")));
			text.append("<p>Date d'enregistrement du fichier d'analyse : <b>" + dateEnregistrementFichierAnalyse +"</b></p>");
		}
		text.append("<br><hr><br>");
		if(commandes.analyse_baremeABC==true) {
			text.append("<br><p>La notation est sous la forme d'une <b><u>note alphabétique ABCDE</u></b>.</p>");
			text.append("<p>La progression est de <b>" + String.valueOf(commandes.analyse_progression)+ "</b></p>");
			analyseWriter.calcul.calculIntervalleBaremeABCDE C = new calculIntervalleBaremeABCDE(commandes.analyse_progression);
			text.append("<p>" + C.getMessageLigne() + "</p>");
		}else {
			text.append("<p>La notation est sous la forme d'une <b><u>note numérique</u></b>.</p>");
			text.append("<p>Le barème est sur <b>" + String.valueOf(commandes.analyse_notefrom)+ "</b></p>");
			text.append("<p>La progression est de <b>" + String.valueOf(commandes.analyse_progression) + "</b></p>");
			calculNotesProgression C = new calculNotesProgression(commandes.analyse_progression, commandes.analyse_notefrom);
			text.append("<p>" + C.getMessageLigne() + "</p>");
		}
		text.append("<br><hr><br>");
		text.append("<p>La distance de Lenvenhein : " + String.valueOf(commandes.tolerance_text)+ ".</p>");
		text.append("<br><hr><br>");
		text.append("<p>Le nom du fichier d'analyse est : <b>" + commandes.analysis_filename + "</b></p>");
		text.append("<p>Le hash de l'évaluation est : <b>" + commandes.hash + "<b></p>");
		text.append("<br>");
		text.append("<p>Historiques des modifications present : <b>" + commandes.analyse_historiquePresent + "</b></p>");
		text.append("<br>");
		text.append("<p>Verification de la presence metaSujet : <b>" + commandes.analyse_presenceMetaSujet + "</b></p>");
		text.append("<br>");
		text.append("<p>Contrôle la date de création : <b>" + commandes.analyse_controleDateCreation+ "</b></p>");
		text.append("<br>");
		text.append("<p>Contrôle la date minimale des modifications : <b>" + commandes.analyse_controleDateModificationMini+ "</b></p>");
		text.append("<br>");
		text.append("<p>Contrôle le premier auteur doit être celui qui a remis le fichier : <b>" + commandes.analyse_premierAuteurIdentiqueMoodle + "</b></p>");
		text.append("<br>");
		text.append("<p>Contrôle l'auteur initial du fichier : <b>" + commandes.analyse_controle_Initial_Creator + "</b></p>");
		text.append("<br>");
		text.append("<br>");
		text.append("<p>Nombre d'auteur maximum dans l'historique des modifications : <b>" +String.valueOf(commandes.analyse_nombreAuteurMaximum) + "</b></p>");
		text.append("<br>");
		text.append("<p>Vérification du nombre d'auteur maximum dans l'historique : <b>" +String.valueOf(commandes.analyse_verifAuteurMaximum) + "</b></p>");
		text.append("<br>");
		text.append("<p>Interdire la création d'un fichier à partir d'un modèle : <b>" + commandes.analyse_interdireModele + "</b></p>");
		text.append("<br>");
		text.append("<p>Exclure le nom du créateur dans l'analyse des historiques : <b>" + commandes.analyse_exclure_name_creator + "</b></p>");
		text.append("<p>Le nom du créateur à exclure dans l'analyse des historiques est : <b>" + commandes.analyse_auteur_exclure_historique + "</b></p>");
		text.append("<br><hr><br>");
		text.append("<p><b><u>Dossier de l'analyse contenant les fichiers des étudiants, feedbacks et notes</u></b> :</p>");
		text.append("<p class=\"city\"><b>"+commandes.path+"</b></p>");
		text.append("<br><hr><br>");
		text.append("<p><b><u>Fichier d'analyse</u></b> :</p>");
		text.append("<p>Chemin : <span class=\"city\"><b>"+commandes.PathFilenameAnalysis+"</b></span></p>");
		text.append("<p>Nom du fichier : <span class=\"city\"><b>"+commandes.analysis_filename+"</b></span></p>");
		text.append("<p>Date d'enregistrement du fichier d'analyse : <b>" + dateEnregistrementFichierAnalyse +"</b></p>");
		text.append("<br><hr><br>");
		text.append("<p><b><u>La base de données des évaluations</u></b> :</p>");
		text.append("<p>La base de données des évaluations se trouve : <b>" + commandes.PathBaseEvaluations +"</b></p>"
						+ "<p>La base de données se nomme : <b>" + commandes.NameBaseEvaluations +"</b></p>");
		
		
		setContentType("text/html");
		setText(text.toString());
	}

	

	
	
	/**
	 * 
	 * @param TextErreur
	 */
	public void afficheErreur(String TextErreur) {
		setText(TextErreur);
	}
	
}
	
	

