package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Enumeration;

import javax.swing.FocusManager;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import analyseWriter.MEPTL.commandes;
import analyseWriter.list.listeAttributWriterPasEvaluableAvecCodeEvaluateur;
import analyseWriter.list.listeAttributWriterValeurPasModifiable;
import analyseWriter.list.listeAttributsAnalyseWriter;
import analyseWriter.list.listeNodeFormatageDirectDeWriter;
import cXML.node;
import net.miginfocom.swing.MigLayout;


public class attributs extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	JScrollPane scrollPaneCentre = new JScrollPane();
	private JPanel panelCentre = new JPanel();
	JButton btnValide = new JButton("Valider les modifications");
	node nod;
	afficheText J;
	int indexSelect=0;

	ArrayList<JLabel> Leslabels = new ArrayList<JLabel>();
	ArrayList<JTextField> Lesvaleurs = new ArrayList<JTextField>();
	ArrayList<JCheckBox> Lesevaluer = new ArrayList<JCheckBox>();
	ArrayList<JTextField> Lespoints = new ArrayList<JTextField>();
	ArrayList<String> KeysAttribut = new ArrayList<String>();
	ArrayList<String> KeysRemove = new ArrayList<String>();
	ArrayList<JButton> LesBoutonsSuppr = new ArrayList<JButton>();
	
	/**
	 * Create the frame.
	 */
	public attributs(node nod, afficheText J) {
		this.nod=nod;
		this.J=J;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 806, 669);
		int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
		

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		setIconImage(img.getImage());
		setTitle(commandes.Titre + " - Les attributs de Writer");
		
		JPanel panelGauche = new JPanel();
		contentPane.add(panelGauche, BorderLayout.WEST);
		
		JPanel panelHaut = new JPanel();
		contentPane.add(panelHaut, BorderLayout.NORTH);
		
		JLabel lblNomNode = new JLabel(nod.getNomElt());
		lblNomNode.setFont(new Font("Tahoma", Font.BOLD, 14));
		panelHaut.add(lblNomNode);
		
		JPanel panelBas = new JPanel();
		contentPane.add(panelBas, BorderLayout.SOUTH);
		panelBas.setLayout(new FlowLayout(FlowLayout.RIGHT, 5, 5));
		
		JButton btnNewButton = new JButton("Verifier les codes d'évaluation");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		
		JButton btnAddAttribut = new JButton("Ajoute un attribut au node");
		btnAddAttribut.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nameAttribut="";
				nameAttribut = JOptionPane.showInputDialog(null,"Quel est le nom de l'attribut ?","");
				if(nameAttribut!=null)if(!nameAttribut.isBlank()) {
					nameAttribut = nameAttribut.replaceAll("\\s+", "");

					String key = nameAttribut;
					JTextField txtFielPoints = new JTextField("0");
					JTextField txtFielValue = new JTextField("");
					JLabel lbKeys = new JLabel(nameAttribut);
					JCheckBox checkEval = new JCheckBox();
					txtFielValue.addMouseListener(new MyMouseListener());
					txtFielPoints.setColumns(3);
					checkEval.setSelected(false);
					
					Leslabels.add(lbKeys);
					Lesvaleurs.add(txtFielValue);
					Lespoints.add(txtFielPoints);
					Lesevaluer.add(checkEval);
					KeysAttribut.add(nameAttribut);
					
					JButton Btn = new JButton("");
					Btn.setIcon(new ImageIcon(create.class.getResource("/resources/supprimeAttributmini.png")));
					LesBoutonsSuppr.add(Btn);
					Btn.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							Leslabels.remove(lbKeys);
							Lespoints.remove(txtFielPoints);
							Lesvaleurs.remove(txtFielValue);
							Lesevaluer.remove(checkEval);
							LesBoutonsSuppr.remove(Btn);
							KeysAttribut.remove(key);
							KeysRemove.add(key);
							
							panelCentre.removeAll();
							refresh();
						}
					});
					
					panelCentre.removeAll();
					refresh();
				}
			}
		});
		
		JButton btndeverouilleValeurs = new JButton("Déverouille les valeurs");
		btndeverouilleValeurs.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				for(int i = 0 ; i<Leslabels.size();i++) {
					if(listeAttributWriterValeurPasModifiable.isNotModifiable(Leslabels.get(i).getText()))  {Lesvaleurs.get(i).setEnabled(true);LesBoutonsSuppr.get(i).setEnabled(false);}
					if(listeAttributWriterPasEvaluableAvecCodeEvaluateur.isNotEvaluable(Leslabels.get(i).getText()))  {Lesevaluer.get(i).setEnabled(true);Lespoints.get(i).setEnabled(false);}
					// Important
					//exception avec text:section et son attribut text:name qui doit être évaluable
					if(nod.getNomElt().equals("text:section") && Leslabels.get(i).getText().equals("text:name")) {Lesvaleurs.get(i).setEnabled(true);Lesevaluer.get(i).setEnabled(true);Lespoints.get(i).setEnabled(true);}
				}
			}
		});
		panelBas.add(btndeverouilleValeurs);
		
		panelBas.add(btnAddAttribut);
		panelBas.add(btnNewButton);
		
		
		btnValide = new JButton("Valider les modifications");
		btnValide.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnValide.setForeground(Color.RED);
		panelBas.add(btnValide);
		
		JPanel panelDroite = new JPanel();
		contentPane.add(panelDroite, BorderLayout.EAST);
		JButton btnIntervalle = new JButton("Intervalle");
		btnIntervalle.setToolTipText("Intervalle entre deux valeurs numériques.");
		btnIntervalle.setIcon(new ImageIcon(attributs.class.getResource("/resources/intervallemini.png")));
		btnIntervalle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "→" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		panelDroite.setLayout(new GridLayout(12, 1, 0, 0));
	
		panelDroite.add(btnIntervalle);
		
		JButton btnTextClean = new JButton("Text clean");
		btnTextClean.setToolTipText("<html>Texte nettoyé de tous les caractères spéciaux, chiffres et ignore la casse (équivalent à allContent=\"environ\").<br>Cette fonction ne peut pas être combinée avec les autres fonctions ci-dessous.<br>Ce n'est pas un opérateur OU contrairement à l'opérateur ↕.<br>La tolérance de texte (90% de similitude avec le texte de la consigne) paramètre dans les setting. (exemple : ¢‽2) </html>");
		btnTextClean.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				Lesvaleurs.get(indexSelect).setText(Lesvaleurs.get(indexSelect).getText() + "¢");
			}
		});
		btnTextClean.setIcon(new ImageIcon(attributs.class.getResource("/resources/textcleanmini.png")));
		panelDroite.add(btnTextClean);
		
		JButton btnOuStrict = new JButton("OU Strict");
		btnOuStrict.setToolTipText("<html>Fonction OU texte exact (sans traitement).<br>Cette fonction ne peut pas être combinée avec les autres fonctions OU.<br>Cette fonction peut être combinée avec la fonction ET.</html>");
		btnOuStrict.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "¦" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		btnOuStrict.setIcon(new ImageIcon(attributs.class.getResource("/resources/oustrictmini.png")));
		panelDroite.add(btnOuStrict);
		
		JButton btnOuStrictSEps = new JButton("OU Strict s.esp");
		btnOuStrictSEps.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "≡" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		btnOuStrictSEps.setIcon(new ImageIcon(attributs.class.getResource("/resources/oustrictsepsmini.png")));
		btnOuStrictSEps.setToolTipText("<html>Fonction OU texte exact sans les espaces.<br>Cette fonction ne peut pas être combinée avec les autres fonctions OU.</html>");
		panelDroite.add(btnOuStrictSEps);
		
		JButton btnOUEnviron = new JButton("OU Environ");
		btnOUEnviron.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "↑" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		btnOUEnviron.setIcon(new ImageIcon(attributs.class.getResource("/resources/ouenvironmini.png")));
		btnOUEnviron.setToolTipText("<html>Fonction OU, texte nettoyé des caractères spéciaux, chiffres, ignore la CASE MAIS SANS SIMILITUDE de texte. <br>Cette fonction ne peut pas être combinée avec les autres fonctions OU.</html>");
		panelDroite.add(btnOUEnviron);
		
		JButton btnOUEnvironSimilitude = new JButton("OU Env. Sim.");
		btnOUEnvironSimilitude.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "↕" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		btnOUEnvironSimilitude.setToolTipText("<html>Fonction OU texte nettoyé des caractères spéciaux, chiffres et similitude de texte. <br>Cette fonction ne peut pas être combinée avec les autres fonctions OU.<br>La tolérance de texte (79% de similitude avec le texte de la consigne) paramètre dans les setting.</html>");
		btnOUEnvironSimilitude.setIcon(new ImageIcon(attributs.class.getResource("/resources/ouenvironsimilitudemini.png")));
		panelDroite.add(btnOUEnvironSimilitude);
		
		JButton btnET = new JButton("ET contient text");
		btnET.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				String newValue = Lesvaleurs.get(indexSelect).getText().substring(0, j) + "×" + Lesvaleurs.get(indexSelect).getText().substring(j, Lesvaleurs.get(indexSelect).getText().length());
				Lesvaleurs.get(indexSelect).setText(newValue);
			}
		});
		btnET.setToolTipText("<html>Fonction ET contient le texte.<br>Ensemble des textes qui doivent être contenu dans la valeur de l'attribut ou le contenu du node.</html>");
		btnET.setIcon(new ImageIcon(attributs.class.getResource("/resources/etmini.png")));
		panelDroite.add(btnET);
		
		JButton btnTouText = new JButton("Tout text");
		btnTouText.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int j = Lesvaleurs.get(indexSelect).getCaretPosition();
				System.out.println("position du cursor "+ j);
				Lesvaleurs.get(indexSelect).setText(Lesvaleurs.get(indexSelect).getText() + "†");
			}
		});
		btnTouText.setIcon(new ImageIcon(attributs.class.getResource("/resources/toutextmini.png")));
		btnTouText.setToolTipText("<html>N'importe quel texte mais pas null, ou pas la valeur none ou pas vide.<br>Toutes les autres fonctions sont ignorées.</html>");
		panelDroite.add(btnTouText);
		
		contentPane.add(scrollPaneCentre, BorderLayout.CENTER);
		
		scrollPaneCentre.setViewportView(panelCentre);
		panelCentre.setLayout(new MigLayout("gap rel 0", "[40px:n,fill][50px:n][100px:n,grow][40px:n][32px:n]", "[::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px][::20px]"));
		
		JLabel lblNewLabel0 = new JLabel("Supprime");
		lblNewLabel0.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel0, "cell 0 0");
		
		JLabel lblNewLabel = new JLabel("Nom attribut");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel, "cell 1 0");
		
		JLabel lblNewLabel_1 = new JLabel("Valeurs");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_1, "flowx,cell 2 0");
		
		JLabel lblNewLabel_2 = new JLabel("Evaluer");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_2, "cell 3 0");
		
		JLabel lblNewLabel_3 = new JLabel("Point(s)");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_3, "cell 4 0,alignx left");
		
		
		Enumeration<String> key = nod.getAttributs().keys();
		while(key.hasMoreElements()) {

			String k = key.nextElement();
			if(!listeAttributsAnalyseWriter.isAttributAnalyseWriter(k)) {
				String value = nod.getAttributs().get(k);
				String point = "0";
				JCheckBox checkEval = new JCheckBox();
				boolean evaluer = false;
				if(value.contains("‽")||value.contains("‼")) {
					evaluer=true;
					if(value.contains("‽")) {
						point = value.substring(value.lastIndexOf("‽")+1,value.length());
						value = value.substring(0,value.lastIndexOf("‽"));
					}
					if(value.contains("‼")) {
						point = value.substring(value.lastIndexOf("‼")+1,value.length());
						value = value.substring(0,value.lastIndexOf("‼"));
					}
				}
				
				JTextField txtFielPoints = new JTextField(point);
				JTextField txtFielValue = new JTextField(value);
				JLabel lbKeys = new JLabel(k);
				
				txtFielValue.addMouseListener(new MyMouseListener());
				txtFielPoints.setColumns(3);
				checkEval.setSelected(evaluer);
				
				Leslabels.add(lbKeys);
				Lesvaleurs.add(txtFielValue);
				Lespoints.add(txtFielPoints);
				Lesevaluer.add(checkEval);
				KeysAttribut.add(k);
				
				JButton Btn = new JButton("");
				Btn.setIcon(new ImageIcon(create.class.getResource("/resources/supprimeAttributmini.png")));
				LesBoutonsSuppr.add(Btn);
				Btn.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						Leslabels.remove(lbKeys);
						Lespoints.remove(txtFielPoints);
						Lesvaleurs.remove(txtFielValue);
						Lesevaluer.remove(checkEval);
						LesBoutonsSuppr.remove(Btn);
						KeysAttribut.remove(k);
						KeysRemove.add(k);
						
						panelCentre.removeAll();
						refresh();
					}
				});
			}
		}
		
		//Placement dans le panel des informations
		for(int i = 0 ; i<Leslabels.size();i++) {
			Leslabels.get(i).setFont(new Font("Tahoma", Font.BOLD, 11));
			Lesvaleurs.get(i).setColumns(10);
			panelCentre.add(LesBoutonsSuppr.get(i), "cell 0 "+i+1);
			panelCentre.add(Leslabels.get(i), "cell 1 "+i+1);
			panelCentre.add(Lesvaleurs.get(i), "cell 2 "+i+1 + ",grow");
			panelCentre.add(Lesevaluer.get(i), "cell 3 "+i+1);
			panelCentre.add(Lespoints.get(i), "cell 4 " + i+1 +",alignx left,growy");
		}
		
		//Enabled false les valeurs ne peuvent pas être modifiées.
		//Enabled false les evaluer si pas evaluable.
		for(int i = 0 ; i<Leslabels.size();i++) {
			if(listeAttributWriterValeurPasModifiable.isNotModifiable(Leslabels.get(i).getText()))  {Lesvaleurs.get(i).setEnabled(false);LesBoutonsSuppr.get(i).setEnabled(false);}
			if(listeAttributWriterPasEvaluableAvecCodeEvaluateur.isNotEvaluable(Leslabels.get(i).getText()))  {Lesevaluer.get(i).setEnabled(false);Lespoints.get(i).setEnabled(false);}
			// Important
			//exception avec text:section et son attribut text:name qui doit être évaluable
			if(nod.getNomElt().equals("text:section") && Leslabels.get(i).getText().equals("text:name")) {Lesvaleurs.get(i).setEnabled(true);Lesevaluer.get(i).setEnabled(true);Lespoints.get(i).setEnabled(true);}
		}

		//*******************
		//** Bouton valide **
		//*******************
		btnValide.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String codeEvaluateur = "‽";
				
				// Le code evaluateur ‼ que dans les nodes des styles de paragraphe
				if(nod.chemin().contains("style:paragraph")) {
					node nodStyleParent = nod.retourneParentAyantLAttribut("style:name");
					
					if(nodStyleParent!=null) {
						
						if(nodStyleParent.getAttributs().get("EvaluerATraversAnalyseStyle")!=null) {
							if(nodStyleParent.getAttributs().get("EvaluerATraversAnalyseStyle").equals("true")) {
								codeEvaluateur = "‼";
							}
						}
						// Style de node formatage directe commence par P1, P2, P3, etc.. ou T1, T2, T3, etc..
						if(listeNodeFormatageDirectDeWriter.isFormatageDirect(nod)) codeEvaluateur = "‼";
					}
				}
				
			
				for(int i = 0 ; i<KeysAttribut.size();i++) {
					
					String value = Lesvaleurs.get(i).getText();
					value = value.replaceAll("\\<|\\>|\\\"", "");
					if(value.contains("‽")) value = value.substring(0,value.lastIndexOf("‽"));
					if(value.contains("‼")) value = value.substring(0,value.lastIndexOf("‼"));
					
					String point = "0";
					if(Lesevaluer.get(i).isSelected()) {
						value = value + codeEvaluateur;
						int pointNumeric = 0;
						try {
							pointNumeric = Integer.valueOf(Lespoints.get(i).getText());
							point = String.valueOf(pointNumeric);
						} catch (Exception e2) {
							JOptionPane.showMessageDialog(null, "La valeur pour l'attribut " + Leslabels.get(i) + " n'est pas un entier");
						}
					}
					
					if(Lesevaluer.get(i).isSelected()) value = value + point;
					
					
					nod.getAttributs().put(Leslabels.get(i).getText(), value);
					
					
					
				}
				
				for(int j = 0 ; j < KeysRemove.size();j++) {
					nod.supprimeAttribut(KeysRemove.get(j));
				}
				J.refreshAffichage(nod);
			
				dispose();
				
			}
		});
		
		
	      addMouseListener((MouseListener) new MouseAdapter() { 
	          public void mousePressed(MouseEvent me) { 
	            System.out.println(me); 
	            Component focusOwner = FocusManager.getCurrentManager().getFocusOwner();
	            System.out.println(focusOwner.getName());
	          } 
	        }); 
		
		
		this.setVisible(true);
	}


	private void refresh() {
	
		JLabel lblNewLabel0 = new JLabel("Supprime");
		lblNewLabel0.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel0, "cell 0 0");
		
		JLabel lblNewLabel = new JLabel("Nom attribut");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel, "cell 1 0");
		
		JLabel lblNewLabel_1 = new JLabel("Valeurs");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_1, "flowx,cell 2 0");
		
		JLabel lblNewLabel_2 = new JLabel("Evaluer");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_2, "cell 3 0");
		
		JLabel lblNewLabel_3 = new JLabel("Point(s)");
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		panelCentre.add(lblNewLabel_3, "cell 4 0,alignx left");
	
		
		//Placement dans le panel des informations
		for(int i = 0 ; i<KeysAttribut.size();i++) {
			Leslabels.get(i).setFont(new Font("Tahoma", Font.BOLD, 11));
			Lesvaleurs.get(i).setColumns(10);
			panelCentre.add(LesBoutonsSuppr.get(i), "cell 0 "+i+1);
			panelCentre.add(Leslabels.get(i), "cell 1 "+i+1+ ",grow");
			panelCentre.add(Lesvaleurs.get(i), "cell 2 "+i+1 + ",grow");
			panelCentre.add(Lesevaluer.get(i), "cell 3 "+i+1);
			panelCentre.add(Lespoints.get(i), "cell 4 " + i+1 +",alignx left,growy");
		}
	
		//Enabled false les valeurs ne peuvent pas être modifiées.
		//Enabled false les evaluer si pas evaluable.
		for(int i = 0 ; i<Leslabels.size();i++) {
			if(listeAttributWriterValeurPasModifiable.isNotModifiable(Leslabels.get(i).getText()))  {Lesvaleurs.get(i).setEnabled(false);}
			if(listeAttributWriterPasEvaluableAvecCodeEvaluateur.isNotEvaluable(Leslabels.get(i).getText()))  {Lesevaluer.get(i).setEnabled(false);Lespoints.get(i).setEnabled(false);}
			// Important
			//exception avec text:section et son attribut text:name qui doit être évaluable
			if(nod.getNomElt().equals("text:section") && Leslabels.get(i).getText().equals("text:name")) {Lesvaleurs.get(i).setEnabled(true);Lesevaluer.get(i).setEnabled(true);Lespoints.get(i).setEnabled(true);}
		}
		
		panelCentre.repaint();
		scrollPaneCentre.setViewportView(panelCentre); 
		scrollPaneCentre.revalidate();

	}
	

	class MyMouseListener extends MouseAdapter {
	    public void mouseClicked(MouseEvent evt) {
	        if (evt.getClickCount() == 3) {
	            System.out.println("triple-click");
	        } else if (evt.getClickCount() == 2) {
	            System.out.println("double-click");
	        }
	        else if (evt.getClickCount() == 1) {
	            System.out.println("click");
	        }
	        Component focusOwner = FocusManager.getCurrentManager().getFocusOwner();
            indexSelect = Lesvaleurs.indexOf(focusOwner);
            System.out.println("indexSelect = " + indexSelect);
	    }
	}




}
