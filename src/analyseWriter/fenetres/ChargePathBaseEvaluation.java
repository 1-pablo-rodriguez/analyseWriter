package analyseWriter.fenetres;

import java.awt.Component;
import java.awt.Dimension;
import java.io.IOException;
import java.nio.file.Path;

import javax.swing.ImageIcon;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

import analyseWriter.baseEvaluations.IndexBaseEvaluation;
import analyseWriter.baseEvaluations.recupeNodeBaseEvaluations;

public class ChargePathBaseEvaluation extends JFileChooser {
    private static final long serialVersionUID = 1L;
    public static boolean erreurLecture;

    public ChargePathBaseEvaluation(Boolean fusionWithDefaut) {
        erreurLecture = true;
        setDialogTitle("Sélectionner la base de données des évaluations.");
        setFileFilter(new FileNameExtensionFilter("Base de données des évaluations", "xml"));
        setPreferredSize(new Dimension(550, 420));
        if (showOpenDialog(null) != APPROVE_OPTION) {
            return;
        }

        Path source = getSelectedFile().toPath().toAbsolutePath().normalize();
        if (!fusionWithDefaut) {
            erreurLecture = !new recupeNodeBaseEvaluations(source.getParent().toString(),
                    source.getFileName().toString()).isChargee();
            return;
        }

        try {
            Path destination = IndexBaseEvaluation.fichierParDefaut();
            IndexBaseEvaluation.initialiser(destination);
            int nombre = IndexBaseEvaluation.importer(source, destination);
            erreurLecture = !new recupeNodeBaseEvaluations(destination.getParent().toString(),
                    destination.getFileName().toString()).isChargee();
            if (!erreurLecture) {
                JOptionPane.showMessageDialog(null, "Nombre d’évaluations importées dans la base par défaut : " + nombre);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "L’importation de la base a échoué.\n" + e.getMessage(),
                    "Base des évaluations", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    protected JDialog createDialog(Component parent) {
        JDialog dialog = super.createDialog(parent);
        dialog.setIconImage(new ImageIcon(getClass().getResource("/resources/evalwriter.png")).getImage());
        return dialog;
    }

    public static boolean isErreurLecture() {
        return erreurLecture;
    }
}
