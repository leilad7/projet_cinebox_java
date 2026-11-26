package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modeles.*;
import java.util.List;

/**
 * Vue de la page des abonnements et des listes des utilisateurs suivis.
 * @author Djellali Leïla
 */

public class VueUtilisateurs extends JPanel {
    private Utilisateur courant;
    private DefaultListModel<Utilisateur> modelAbos;
    private JList<Utilisateur> jListAbos;
    private JComboBox<Utilisateur> comboUsers;
    private JButton btnFollow;
    private DefaultListModel<ListeMedia> modelListes;
    private JList<ListeMedia> jListListes;

    public VueUtilisateurs(List<Utilisateur> users, Utilisateur courant) {
        this.courant = courant;
        setLayout(new BorderLayout(10, 10));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // côté gauche :  abonnements 
        modelAbos = new DefaultListModel<>();
        for (Utilisateur u : courant.getAbonnements()) {modelAbos.addElement(u);}
        jListAbos = new JList<>(modelAbos);
        JScrollPane scrollAbos = new JScrollPane(jListAbos);
        JPanel left = new JPanel(new BorderLayout());
        left.add(new JLabel("Utilisateurs suivis"), BorderLayout.NORTH);
        left.add(scrollAbos, BorderLayout.CENTER);

        // droite : listes user sélectionné
        modelListes = new DefaultListModel<>();
        jListListes = new JList<>(modelListes);
        JPanel right = new JPanel(new BorderLayout());
        right.add(new JLabel("Listes de l'utilisateur"), BorderLayout.NORTH);
        right.add(new JScrollPane(jListListes), BorderLayout.CENTER);

        // barre dutilisateurs à suivre
        DefaultComboBoxModel<Utilisateur> userModel = new DefaultComboBoxModel<>();
        for (Utilisateur u : users) {
            if (!u.equals(courant)) {
                userModel.addElement(u);
            }
        }
        comboUsers = new JComboBox<>(userModel);
        btnFollow = new JButton("Suivre");
        JPanel top = new JPanel(new FlowLayout());
        top.add(comboUsers);
        top.add(btnFollow);

        add(top, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, left, right);
        split.setDividerLocation(300);
        add(split, BorderLayout.CENTER);

        btnFollow.addActionListener(new SuivreUtilisateurListener());
        jListAbos.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                afficherListes(jListAbos.getSelectedValue());
            }
        });
    }

    public void actualiserAbonnements() {
        refreshAbos();
    }

    private void refreshAbos() {
        modelAbos.clear();
        for (Utilisateur u : courant.getAbonnements()) {
            modelAbos.addElement(u);
        }
    }

    private void afficherListes(Utilisateur u) {
        modelListes.clear();
        if (u == null) return;
        for (ListeMedia l : u.getMesListes()) {
            modelListes.addElement(l);
        }
    }

    private class SuivreUtilisateurListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            Utilisateur selectionne = (Utilisateur) comboUsers.getSelectedItem();
            if (selectionne != null) {
                courant.sAbonner(selectionne);
                refreshAbos();
            }
        }
    }
}
