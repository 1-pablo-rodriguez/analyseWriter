package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableColumnModel;

import analyseWriter.MEPTL.commandes;
import analyseWriter.baseEvaluations.AssociationListeEtudiants;
import analyseWriter.baseListesEtudiants.EmailValidator;
import analyseWriter.baseListesEtudiants.chargeListeEtudiants;
import analyseWriter.baseListesEtudiants.ecritureBaseListesEtudiants;
import analyseWriter.baseListesEtudiants.idValidator;
import analyseWriter.baseListesEtudiants.myTableBaseListesEtudiants;
import analyseWriter.baseListesEtudiants.myTableStudent;
import analyseWriter.baseListesEtudiants.nameStudentValidator;
import cXML.node;
import net.miginfocom.swing.MigLayout;


public class baseDonneesListesEtudiants extends JFrame{

	private static final long serialVersionUID = 1L;
	private static baseDonneesListesEtudiants instance;
	public static boolean isDispose = true;
	private static JTable table;
	private static JTable tableStudent;
	private static myTableBaseListesEtudiants model = new myTableBaseListesEtudiants();
	private static myTableStudent modelStudent = new myTableStudent();
	private final JButton btnFermer = new JButton("<html><p>Femer</p></html>");
	private JButton btnAddListeEtudiants = new JButton();
	private JButton btnRemoveListe = new JButton("<html><p>Supprimer une liste</p></html>");
	private JButton btnPasDeListe = new JButton();
	private JButton btnAddNewStudent = new JButton("<html><p>Ajouter un nouvel étudiant</p></html>");
    static JLabel lblNomListe = new JLabel("Pas de liste sélectionnée.");
	JScrollPane scrollPaneTable = new JScrollPane();
	JScrollPane scrollPaneBoutons = new JScrollPane();
	private static int  indexSelect=-1;
	static ListSelectionModel lsm = null;
	static ListSelectionModel rowSMTable = null;
	
	public baseDonneesListesEtudiants() {
		super();
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setLocationRelativeTo( null );
	    setSize(1600,900);
	    int screenWidth = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getWidth();
		int screenHeight = (int) java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds().getHeight();
		setLocation(( (screenWidth) - getWidth()) / 2, (screenHeight - getHeight()) / 2);
		
		ImageIcon img = new ImageIcon(getClass().getResource("/resources/evalwriter.png") );
		setIconImage(img.getImage());
		setTitle(commandes.Titre + " - La base de données des listes des étudiants");
		
		JPanel panelHaut = new JPanel();
		getContentPane().add(panelHaut, BorderLayout.NORTH);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(baseDonneesListesEtudiants.class.getResource("/resources/accueilBaseListesEtudiants.png")));
		panelHaut.add(lblNewLabel);
		
		JPanel panelBas = new JPanel();
		getContentPane().add(panelBas, BorderLayout.SOUTH);
		
		JPanel panelGauche = new JPanel();
		panelGauche.setLayout(new MigLayout("", "[:300px:400px,fill]", "[53px][][][][39.00][][][][][30.00][20px:n][][][]"));
		scrollPaneBoutons = new JScrollPane(panelGauche);
		getContentPane().add(scrollPaneBoutons, BorderLayout.WEST);
		
		
		model.addOrUpdate();
		table = new JTable(model);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		TableColumnModel columnModel = table.getColumnModel();
		int minWidthColumn01 = 150;
		int maxWidthColumn02 = 180;
		columnModel.getColumn(0).setPreferredWidth(minWidthColumn01);
		columnModel.getColumn(0).setMaxWidth(maxWidthColumn02);
	    columnModel.getColumn(1).setPreferredWidth(minWidthColumn01);
	    columnModel.getColumn(1).setMaxWidth(maxWidthColumn02);
	    columnModel.getColumn(2).setPreferredWidth(minWidthColumn01);
	    columnModel.getColumn(2).setMaxWidth(maxWidthColumn02);
	     
	    table.setFont(new Font("Tahoma", Font.BOLD, 16));
	    
	 	
	 	
	 	//*Détection de la ligne sélectionnée
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
	    rowSMTable = table.getSelectionModel();
	    
	    // Ajout du label d'instruction
        JPanel panelCentre = new JPanel();
        panelCentre.setLayout(new BorderLayout());

        JLabel lblInstruction = new JLabel("<html>Cliquez sur une ligne de la table ci-dessous<br>pour sélectionner une liste d'étudiants.</html>");
        lblInstruction.setHorizontalAlignment(SwingConstants.CENTER);
        lblInstruction.setFont(new Font("Tahoma", Font.BOLD, 14));
        panelCentre.add(lblInstruction, BorderLayout.NORTH);
       JScrollPane scrollPaneDroite = new JScrollPane(table);
        panelCentre.add(scrollPaneDroite, BorderLayout.CENTER);
        
        getContentPane().add(panelCentre, BorderLayout.EAST);
	    
	    lblNomListe = new JLabel("Pas de liste sélectionnée.");
	    lblNomListe.setBackground(Color.GREEN);
	    lblNomListe.setHorizontalAlignment(SwingConstants.CENTER);
	    lblNomListe.setForeground(Color.RED);
	    lblNomListe.setFont(new Font("Tahoma", Font.BOLD, 16));
	    panelGauche.add(lblNomListe, "cell 0 0");
	    if(commandes.nodeCSV!=null) if(!commandes.nodeCSV.isVide()) {
	    	if(commandes.nodeCSV.getAttributs().get("nameListStudent")!=null) {
	    		lblNomListe.setText("Liste : " + commandes.nodeCSV.getAttributs().get("nameListStudent"));
	    	}
	    }
	    
	    btnAddListeEtudiants.setFont(new Font("Tahoma", Font.BOLD, 13));
	    btnAddListeEtudiants.setHorizontalAlignment(SwingConstants.LEFT);
	    btnAddListeEtudiants.setText("<html><p>Ajouter une liste ou des étudiants<br>à une liste depuis un fichier CSV</p></html>");
	    btnAddListeEtudiants.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/addStudentbaselisteetudiant.png")));
	    panelGauche.add(btnAddListeEtudiants, "cell 0 1");
    
	    
	    btnPasDeListe.setFont(new Font("Tahoma", Font.BOLD, 13));
	    btnPasDeListe.setHorizontalAlignment(SwingConstants.LEFT);
	    btnPasDeListe = new JButton("<html>Ne pas sélectionner de liste</html>");
	    btnPasDeListe.setFont(new Font("Tahoma", Font.BOLD, 13));
	    btnPasDeListe.setHorizontalAlignment(SwingConstants.LEFT);
	    btnPasDeListe.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/nolistestudent.png")));
	    panelGauche.add(btnPasDeListe, "cell 0 2");
	    
	    btnAddNewStudent.setFont(new Font("Tahoma", Font.BOLD, 13));
	    btnAddNewStudent.setHorizontalAlignment(SwingConstants.LEFT);
	    btnAddNewStudent.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/addnewstudent.png")));
	    panelGauche.add(btnAddNewStudent, "cell 0 3");
	    
	    btnRemoveListe.setHorizontalAlignment(SwingConstants.LEFT);
	    btnRemoveListe.setFont(new Font("Tahoma", Font.BOLD, 13));
	    btnRemoveListe.setHorizontalAlignment(SwingConstants.LEFT);
	    btnRemoveListe.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/removeListe.png")));
	    btnRemoveListe.setText("Supprime une liste");
	    panelGauche.add(btnRemoveListe, "cell 0 5");
	    
	    btnFermer.setIcon(new ImageIcon(baseDonneesEvaluations.class.getResource("/resources/quitteliste.png")));
	    btnFermer.setHorizontalAlignment(SwingConstants.LEFT);
	    btnFermer.setFont(new Font("Tahoma", Font.BOLD, 15));
	    panelGauche.add(btnFermer, "cell 0 6,growx,aligny top");
	    
	    
	    modelStudent.addOrUpdate();
		tableStudent = new JTable(modelStudent);
		tableStudent.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
		TableColumnModel columnModelStudent = tableStudent.getColumnModel();
		int minWidthColumn1 = 180;
		int maxWidthColumn2 = 250;
		columnModelStudent.getColumn(0).setPreferredWidth(minWidthColumn1);
		columnModelStudent.getColumn(0).setMaxWidth(maxWidthColumn2);
		columnModelStudent.getColumn(1).setPreferredWidth(minWidthColumn1);
		columnModelStudent.getColumn(1).setMaxWidth(maxWidthColumn2);
		columnModelStudent.getColumn(2).setPreferredWidth(minWidthColumn1-60);
		columnModelStudent.getColumn(2).setMaxWidth(maxWidthColumn2);
		columnModelStudent.getColumn(3).setPreferredWidth(minWidthColumn1+100);
		columnModelStudent.getColumn(3).setMaxWidth(maxWidthColumn2);
	     
	    tableStudent.setFont(new Font("Tahoma", Font.PLAIN, 14));
	   
		
	    scrollPaneTable = new JScrollPane(tableStudent);
	 	getContentPane().add(scrollPaneTable, BorderLayout.CENTER);

	 	
		ListenerAction();
		ListenerTables();
		
	}

	
	public static void selectRow() {
		if(indexSelect>=0 && indexSelect<=table.getRowCount()-1) {
			table.setRowSelectionAllowed(true);
			table.setRowSelectionInterval(indexSelect, indexSelect);
		}
	}

	
	public static baseDonneesListesEtudiants getInstance(int indexRow) {
		if (isDispose) {
	        instance = new baseDonneesListesEtudiants();
	    }else {
	    	model.addOrUpdate();
			table.setModel(model);
			rowSMTable = table.getSelectionModel();
			modelStudent.addOrUpdate();
			tableStudent.setModel(modelStudent);
			
		    if(commandes.nodeCSV!=null) { 
		    	if(!commandes.nodeCSV.isVide()) {
			    	if(commandes.nodeCSV.getAttributs().get("nameListStudent")!=null) {
			    		lblNomListe.setText("Liste : " +commandes.nodeCSV.getAttributs().get("nameListStudent"));
			    	}
		    	}
	    	}else {
	    		lblNomListe.setText("Pas de liste sélectionnée.");
	    	}
	    }
		indexSelect = indexRow;
		if(indexSelect>=0) {
			selectRow();
		}else {
			table.setRowSelectionAllowed(false);
		}
	    instance.setVisible(true);
	    isDispose=false;
	    return instance;
	}
	
	
	/**
	 * Si ReturnEvaluate alors recharge une nouvelle fois la fenêtre evaluate.
	 * @param returnEvaluate
	 */
	public static void ferme(boolean returnEvaluate) {
		if(!isDispose) {
			isDispose=true;
			instance.dispose();
			if(returnEvaluate) evaluate.getInstance();
		}
	}
	
	
	private void ListenerAction() {
		
		/**
		 * Ferme la fenêtre.
		 */
		addWindowListener(new java.awt.event.WindowAdapter() {
		    @Override
		    public void windowClosing(java.awt.event.WindowEvent windowEvent) {
		    	evaluate.getInstance();
				isDispose=true;
		    	dispose();
		    }
		});
		
		/**
		 * Femer la fenêtre.
		 */
		btnFermer.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ferme(true);
			}
		});
		
		/**
		 * Ajoute une liste ou des étudiants à une liste.
		 */
		btnAddListeEtudiants.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				CustomInputDialogListeEtudiant.showCustomDialogInputStudentBase();
				model.addOrUpdate();
				table.setModel(model);
			}
		});
		
		btnPasDeListe.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				AssociationListeEtudiants.deselectionner();
				baseDonneesListesEtudiants.getInstance(-1);
				lblNomListe.setText("Pas de liste sélectionnée.");
			}
		});
		
		btnAddNewStudent.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		    	
		    	if(commandes.nodeCSV == null) {
		    		 JOptionPane.showMessageDialog(null, "Veuillez sélectionner une liste d'étudiant.", "Erreur", JOptionPane.ERROR_MESSAGE);
		    		 return;
		    	}
		    	
		    	
		        // Créer des champs pour entrer les informations de l'étudiant
		        JTextField idField = new JTextField();
		        JTextField nameField = new JTextField();
		        JTextField prenomField = new JTextField();
		        JTextField courrielField = new JTextField();
		        
		        // Créer un panneau pour les champs
		        JPanel panel = new JPanel(new GridLayout(0, 1));
		        panel.add(new JLabel("Nom :"));
		        panel.add(nameField);
		        panel.add(new JLabel("Prenom :"));
		        panel.add(prenomField);
		        panel.add(new JLabel("ID :"));
		        panel.add(idField);
		        panel.add(new JLabel("Courriel :"));
		        panel.add(courrielField);

		        // Afficher la boîte de dialogue
		        int result = JOptionPane.showConfirmDialog(null, panel, "Ajouter un étudiant", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		        
		        if (result == JOptionPane.OK_OPTION) {
		            try {
		                String name = nameField.getText();
		                String prenom = prenomField.getText();
		                String id = idField.getText();
		                String courriel = courrielField.getText();

		                if(!EmailValidator.isValidEmail(courriel)) {
		                    JOptionPane.showMessageDialog(null, "Le courriel n'est pas correct.", "Erreur", JOptionPane.ERROR_MESSAGE);
		                    return;
		                }
		                if(!idValidator.isValidId(id)) {
		                	JOptionPane.showMessageDialog(null, "L'ID n'est pas correct.", "Erreur", JOptionPane.ERROR_MESSAGE);
		                    return;
		                }
		                if(!nameStudentValidator.isValidName(name)) {
		                	JOptionPane.showMessageDialog(null, "Le nom n'est pas correct.", "Erreur", JOptionPane.ERROR_MESSAGE);
		                    return;
		                }
		                if(!nameStudentValidator.isValidName(prenom)) {
		                	JOptionPane.showMessageDialog(null, "Le prenom n'est pas correct.", "Erreur", JOptionPane.ERROR_MESSAGE);
		                    return;
		                }
	                
		                String champNom = "name";
		                String champPrenom = "firstname";
		                String champId = "identification";
		                String champEmail = "adresse";
		                
		               boolean erreur = false;
		                
		                if(commandes.nodeCSV!=null) {
		                	if(commandes.nodeCSV.getAttributs().get("id")!=null) champId = commandes.nodeCSV.getAttributs().get("id");
		                	if(commandes.nodeCSV.getAttributs().get("email")!=null) champEmail = commandes.nodeCSV.getAttributs().get("email");
		                	if(commandes.nodeCSV.getAttributs().get("name")!=null) champNom = commandes.nodeCSV.getAttributs().get("name");
		                	if(commandes.nodeCSV.getAttributs().get("firstname")!=null) champPrenom = commandes.nodeCSV.getAttributs().get("firstname");
		                	if(commandes.nodeCSV.retourneFirstNodeByNameAndAttributValueExactStrict("student", champId, id)!=null) erreur=true;
		                	if(commandes.nodeCSV.retourneFirstNodeByNameAndAttributValueExactStrict("student", champEmail, courriel)!=null) erreur=true;	                	
		                }
		                
		             // Ajouter l'étudiant au modèle de la table
		                if(!erreur) {
		                	node nouvelEtudiant = new node();
		                	nouvelEtudiant.setNomElt("student");
		                	nouvelEtudiant.getAttributs().put(champNom,name);
		                	nouvelEtudiant.getAttributs().put(champPrenom,prenom);
		                	nouvelEtudiant.getAttributs().put(champId,id);
		                	nouvelEtudiant.getAttributs().put(champEmail,courriel);
		                	((myTableStudent) tableStudent.getModel()).addStudent(nouvelEtudiant);
		                	new ecritureBaseListesEtudiants(commandes.nodeCSV);
		                	if(!ecritureBaseListesEtudiants.isErreur()) baseDonneesListesEtudiants.getInstance(indexSelect);
		                }else {
		                	JOptionPane.showMessageDialog(null, "<html>Impossible d'ajouter cet étudiant car l'ID et/ou le courriel"
		                			+ "<br>sont déjà présents.", "Erreur", JOptionPane.ERROR_MESSAGE);
		                }
		               
		                
		            } catch (NumberFormatException ex) {
		                JOptionPane.showMessageDialog(null, "Veuillez entrer des informations valides", "Erreur", JOptionPane.ERROR_MESSAGE);
		            }
		        }
		    }
		});
		
		
		btnRemoveListe.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				
				if(commandes.listesEtudiants == null) {
		   		 	JOptionPane.showMessageDialog(null, "Il n'y a aucune liste d'étudiants chargée en mémoire.", "Erreur", JOptionPane.ERROR_MESSAGE);
		   		 	return;
				}
				 // Créer un champ
		        JTextField nameListeField = new JTextField();
		        
		        // Créer un panneau pour les champs
		        JPanel panel = new JPanel(new GridLayout(0, 1));
		        panel.add(new JLabel("Nom de la liste à supprimé :"));
		        panel.add(nameListeField);
		        
		        // Afficher la boîte de dialogue
		        int result = JOptionPane.showConfirmDialog(null, panel, "Supprime une liste d'étudiants", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		        
		        if (result == JOptionPane.OK_OPTION) {
		        	node nodeRemove = commandes.listesEtudiants.retourneFirstNodeByNameAndAttributValueExactStrict("fileCSV", "nameListStudent", nameListeField.getText());
		        	if(nodeRemove!=null) {
		        		commandes.listesEtudiants.getNodes().remove(nodeRemove);
		        		if(commandes.nodeCSV!=null)if(commandes.nodeCSV.getAttributs().get("nameListStudent").equals(nameListeField.getText())) {
		        			commandes.nodeCSV=null;
		        		}
		        		ecritureBaseListesEtudiants.majBaseListesEtudiant();
		        		if(!ecritureBaseListesEtudiants.isErreur()) baseDonneesListesEtudiants.getInstance(-1);
		        	}else {
		        		JOptionPane.showMessageDialog(null, "La liste n'a pas été trouvée dans la base de données.", "Erreur", JOptionPane.ERROR_MESSAGE);
		        	}
		        }
			}
		});
		
		
	
		
	}
	
	
	private void ListenerTables() {
		
		rowSMTable.addListSelectionListener(new ListSelectionListener() {
			@Override
			public void valueChanged(ListSelectionEvent e) {
				//Ignore extra messages.
	            if (e.getValueIsAdjusting()) return;
	            	lsm = (ListSelectionModel)e.getSource();
	            if (lsm.isSelectionEmpty()) {
	                System.out.println("Aucune ligne sélectionnée.");
	            } else {
	            	indexSelect = lsm.getMinSelectionIndex();
	                System.out.println("La ligne " + indexSelect + " est sélectionnée.");
	            }
			}
	    });
		
		
		
		tableStudent.addMouseListener(new MouseAdapter() {
	        @Override
	        public void mouseClicked(MouseEvent e) {
	            if (e.getClickCount() == 2 && e.getButton() == MouseEvent.BUTTON1) {
	                int row = tableStudent.getSelectedRow();
	                if (row != -1) {
	                    // Récupérer les données de la ligne sélectionnée
	                    int columnCount = tableStudent.getColumnCount();
	                    StringBuilder rowData = new StringBuilder();
	                    for (int column = 0; column < columnCount; column++) {
	                        rowData.append(tableStudent.getColumnName(column)).append(": ")
	                                .append(tableStudent.getValueAt(row, column)).append("\n");
	                    }

	                    // Afficher les données dans une boîte de dialogue et demander la confirmation pour suppression
	                    int response = JOptionPane.showConfirmDialog(
	                            null,
	                            rowData.toString() + "\nVoulez-vous supprimer cet étudiant?",
	                            "Détails de l'étudiant",
	                            JOptionPane.YES_NO_OPTION,
	                            JOptionPane.INFORMATION_MESSAGE
	                    );

	                    // Supprimer l'étudiant si l'utilisateur a confirmé
	                    if (response == JOptionPane.YES_OPTION) {
	                        ((myTableStudent) tableStudent.getModel()).removeRow(row);
	                        baseDonneesListesEtudiants.getInstance(indexSelect);
	                    }
	                }
	            }
	        }
	    });
	    
	    
		
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				 if (e.getClickCount() >0) {
						if (e.getClickCount() > 0 && e.getButton() == MouseEvent.BUTTON1) {
							 System.out.println("un click ou plus");
							 if(lsm!=null)if (!lsm.isSelectionEmpty()) {
									indexSelect = lsm.getMinSelectionIndex();
									chargeListeEtudiants.chargeDansleNodeCSVListeEtudiants(indexSelect);							    
									baseDonneesListesEtudiants.getInstance(indexSelect);
							 }
						}
				 }
			}
		});
	}
}
