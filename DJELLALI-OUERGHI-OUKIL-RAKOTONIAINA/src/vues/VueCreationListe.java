package vues;

import javax.swing.*;
import java.awt.*;
import modeles.ListeMedia;
import modeles.Utilisateur;

/**
 * Dialogue de création d'une nouvelle liste de médias.
 * @author Djellali Leïla
 */
public class VueCreationListe extends JDialog {
    private JTextField tfNom;
    private JButton btnCreer;

    public VueCreationListe(VueListes parent, Utilisateur user) {
        setTitle("Créer une liste");
        setSize(320, 160);
        setResizable(false);
        setLocationRelativeTo(parent);
        setModal(true);
        setLayout(new BorderLayout(10, 10));

        tfNom = new JTextField();
        btnCreer = new JButton("Créer");

        add(new JLabel("Nom de la liste :"), BorderLayout.NORTH);
        add(tfNom, BorderLayout.CENTER);
        add(btnCreer, BorderLayout.SOUTH);

        btnCreer.addActionListener(e -> {
            String nom = tfNom.getText().trim();
            if (!nom.isEmpty()) {
                ListeMedia nouvelle = new ListeMedia(nom, false);
                user.getMesListes().add(nouvelle);
                parent.ajouterListe(nouvelle);
                dispose();
            }
        });

        setVisible(true);
    }
}