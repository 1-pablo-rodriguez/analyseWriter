package analyseWriter.fenetres.menu.menucontextuel;

import javax.swing.ImageIcon;
import javax.swing.JMenu;

import analyseWriter.action.actAllContent;
import analyseWriter.action.actEvalAncrageNumeroAbsoluePageOui;
import analyseWriter.action.actEvalFirstChildTrue;
import analyseWriter.action.actEvalFormatageDirect;
import analyseWriter.action.actEvalInitialCreator;
import analyseWriter.action.actEvalLastChildTrue;
import analyseWriter.action.actEvalNameNodeOui;
import analyseWriter.action.actEvalNamePageOui;
import analyseWriter.action.actEvalNumeroAbsoluePageOui;
import analyseWriter.action.actEvalNumeroPageOui;
import analyseWriter.action.actEvalPasParagrapheVideOui;
import analyseWriter.action.actEvalPlacementParagrapheOui;
import analyseWriter.action.actEvalSautPageColonneOui;
import analyseWriter.action.actEvaluerNomDuStyleHeriteTrue;
import analyseWriter.action.actEvaluerStyleTrue;
import analyseWriter.action.actevalNameCreator;
import analyseWriter.fenetres.create;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalEnteteActive;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalEntetePasActive;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalLegacyStyleParentPresent;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalNameSequence;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalPiedPageActive;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalPiedPagePasActive;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalTabAlignementGauche;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalTabDefautStyleLeader;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvalTextUserDefined;
import analyseWriter.fenetres.menu.sousmenuEvaluation.mnEvaluerATraversAnalyseStyle;
import analyseWriter.list.listeDesNodesAllContent;
import analyseWriter.list.listeDesNodesAnalyseStyle;
import analyseWriter.list.listeDesNodesAncrable;
import analyseWriter.list.listeDesNodesContenantSaut;
import analyseWriter.list.listeDesNodesEvalPlacement;
import analyseWriter.list.listeDesNodesFormatageDirect;
import analyseWriter.list.listeDesNodesPourEvaluationEntetePage;
import analyseWriter.list.listeDesNodesPourEvaluerPage;
import analyseWriter.list.listeDesNodesPourEvaluerPiedDePage;
import analyseWriter.list.listeDesNodesTabStop;
import analyseWriter.list.listeEvalNameNode;
import cXML.node;

public class MnGroupeMethodeEvaluer {

	public static JMenu menu(node nod) {
		JMenu mnGroupeMethodeEvaluer = new JMenu("Evaluer le node");
		
		//Image pour evaluer le node
		mnGroupeMethodeEvaluer.setIcon( new ImageIcon(create.class.getResource("/resources/evaluatemini.png")));
		
//		// Pour le node structure
//		if(nod.getNomElt().equals("structurepage")) {
//			mnGroupeMethodeEvaluer.addSeparator();
//			mnGroupeMethodeEvaluer.add(mnEvalNombreDePageMaxi.menu());
//			mnGroupeMethodeEvaluer.addSeparator();
//			mnGroupeMethodeEvaluer.add(mnEvalNombreDePageMini.menu());
//		}
		
		// Pour la méthode AllContent
		if(listeDesNodesAllContent.isAllContent(nod) ) {
//			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actAllContent());
		}
		
		// Pour la méthode evalAncrageNumeroAbsoluePage
		if(listeDesNodesAncrable.isAncrable(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalAncrageNumeroAbsoluePageOui());
		}
		
		// Pour la méthode evalFormatageDirect
		if(listeDesNodesFormatageDirect.isFormatageDirect(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalFormatageDirect());
			
		}
		// Pour la méthode evalSautPageColonne
		if(listeDesNodesContenantSaut.isNodesContenantSaut(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalSautPageColonneOui());
		}
		// Pour la méthode evalNameNode
		if(listeEvalNameNode.isNodeEvalNameNode(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalNameNodeOui());
		}
		
		// Pour la méthode analyseStyle et evalNameLegacyStyle
		if(listeDesNodesAnalyseStyle.isAnalyseStyle(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvaluerStyleTrue());
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvaluerNomDuStyleHeriteTrue()); // mnEvalNameLegacyStyle.menu()
		}
		
		// Pour la méthode evalPlacement, evalLastChild, evalFirstChild
		if(listeDesNodesEvalPlacement.isPlacement(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalPlacementParagrapheOui()); //mnEvalPlacementParagraphe.menu()
			if(nod.retourneLeNodeFrereAvant()==null) {
				mnGroupeMethodeEvaluer.addSeparator();
				mnGroupeMethodeEvaluer.add(new actEvalFirstChildTrue()); //mnEvaluerPremierEnfant.menu()
			}
			if(nod.retourneLeNodeFrereApres()==null) {
				mnGroupeMethodeEvaluer.addSeparator();
				mnGroupeMethodeEvaluer.add(new actEvalLastChildTrue()); //mnEvaluerDernierEnfant.menu()
			}
		}	

		// Pour la méthode evalPasParagrapheVide, evalNamePage, evalNumeroPage, evalNumeroAbsoluePage
		if(listeDesNodesPourEvaluerPage.isPage(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalPasParagrapheVideOui()); //mnEvalPasParagrapheVide.menu()
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalNamePageOui()); //mnEvalNamePage.menu()
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalNumeroPageOui()); //mnEvalNumeroPage.menu()
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalNumeroAbsoluePageOui()); //mnEvalNumeroAbsoluePage.menu()
		}
		
		// Pour la méthode evalEnteteActive, evalEntetePasActive
		if(listeDesNodesPourEvaluationEntetePage.isEntete(nod)) {
			mnGroupeMethodeEvaluer.add(mnEvalEnteteActive.menu());
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalEntetePasActive.menu());
		}
		
		// Pour la méthode evalPiedPageActive, evalPiedPagePasActive
		if(listeDesNodesPourEvaluerPiedDePage.isPiedDePage(nod)) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalPiedPageActive.menu());
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalPiedPagePasActive.menu());
		}
		
		// Pour la méthode EvaluerATraversAnalyseStyle
		if(nod.getNomElt().equals("style:style")) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvaluerATraversAnalyseStyle.menu());
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalLegacyStyleParentPresent.menu());
		}
		
		if(nod.getNomElt().equals("meta:initial-creator")) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actEvalInitialCreator());
		}
		if(nod.getNomElt().equals("dc:creator")) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(new actevalNameCreator());
		}

		if(nod.getNomElt().equals("text:sequence-decl")) {
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalNameSequence.menu());
		}

		if(nod.getNomElt().equals("text:user-defined") ) { //nod.getNomElt().equals("meta:user-defined")
			mnGroupeMethodeEvaluer.addSeparator();
			mnGroupeMethodeEvaluer.add(mnEvalTextUserDefined.menu());
		}
		
		
		if(listeDesNodesTabStop.AlignementDefaut(nod)) {
				mnGroupeMethodeEvaluer.addSeparator();
				mnGroupeMethodeEvaluer.add(mnEvalTabAlignementGauche.menu());
		}
		if(listeDesNodesTabStop.RemplissageDefaut(nod)) {
				mnGroupeMethodeEvaluer.addSeparator();
				mnGroupeMethodeEvaluer.add(mnEvalTabDefautStyleLeader.menu());
		}
		
		return mnGroupeMethodeEvaluer;

	}
	
	
}
