package analyseWriter.fenetres;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.function.Predicate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.KeyStroke;

import analyseWriter.baseEvaluations.InformationsEvaluation;
import net.miginfocom.swing.MigLayout;

final class FenetreInformationsEvaluation extends JFrame {
    private static final long serialVersionUID = 1L;

    FenetreInformationsEvaluation(JFrame parent, InformationsEvaluation valeurs,
            Predicate<InformationsEvaluation> enregistrer) {
        super("Modifier l’évaluation");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setIconImages(parent.getIconImages());

        JPanel contenu = new JPanel(new BorderLayout(0, 14));
        contenu.setBorder(BorderFactory.createEmptyBorder(18, 20, 16, 20));
        setContentPane(contenu);

        JLabel entete = new JLabel("Propriétés de l’évaluation");
        entete.setFont(entete.getFont().deriveFont(Font.BOLD, 18f));
        contenu.add(entete, BorderLayout.NORTH);

        JPanel formulaire = new JPanel(new MigLayout("insets 0, fillx, gap 12 9", "[right][grow,fill]", ""));
        JTextField nom = champ(formulaire, "Nom de l’évaluation", valeurs.nom());
        JTextField titre = champ(formulaire, "Titre de l’exercice", valeurs.titre());
        JTextField fichier = champ(formulaire, "Fichier d’analyse (.xml)", valeurs.fichierXml());
        JTextField sujet = champ(formulaire, "Propriété personnalisée Sujet", valeurs.sujet());
        contenu.add(formulaire, BorderLayout.CENTER);

        JButton annuler = new JButton("Annuler");
        JButton valider = new JButton("Enregistrer");
        JPanel pied = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        pied.add(annuler);
        pied.add(valider);
        contenu.add(pied, BorderLayout.SOUTH);

        annuler.addActionListener(e -> dispose());
        valider.addActionListener(e -> {
            try {
                var nouvelles = new InformationsEvaluation(nom.getText(), titre.getText(), fichier.getText(),
                        sujet.getText()).valider();
                if (enregistrer.test(nouvelles)) dispose();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), getTitle(),
                        JOptionPane.WARNING_MESSAGE);
            }
        });
        getRootPane().setDefaultButton(valider);
        getRootPane().registerKeyboardAction(e -> dispose(), KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                JComponent.WHEN_IN_FOCUSED_WINDOW);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                nom.requestFocusInWindow();
                nom.selectAll();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                parent.setEnabled(true);
                if (parent.isShowing()) parent.toFront();
            }
        });
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(parent);
    }

    private static JTextField champ(JPanel formulaire, String texte, String valeur) {
        JLabel etiquette = new JLabel(texte);
        JTextField champ = new JTextField(valeur, 30);
        etiquette.setLabelFor(champ);
        formulaire.add(etiquette);
        formulaire.add(champ, "growx, wrap");
        return champ;
    }
}

