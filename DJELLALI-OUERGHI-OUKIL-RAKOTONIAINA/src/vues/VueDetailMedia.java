package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controleurs.ControleurRetourCatalogue;
import modeles.Critique;
import modeles.Media;
import modeles.Film;
import modeles.Serie;
import modeles.Utilisateur;

/**
 * Fiche détaillée du média.
 * @author Oukil Celia
 */
public class VueDetailMedia extends JPanel {

    private VuePrincipale parent; // vue parent des autres vues
    private Utilisateur utilisateurCourant;
    private Media mediaCourant;
    private JLabel lblTitre;
    private JLabel lblMeta;
    private JLabel lblNoteGlobal;
    private JTextArea taSynopsis;
    private JComboBox<Integer> comboVote;
    private JTextArea taAvis;
    private JButton btnRetour;
    private JButton btnEnregistrer;

    public VueDetailMedia(VuePrincipale parentFrame) {
        this.parent = parentFrame;
        this.utilisateurCourant = parentFrame.getUtilisateurCourant();

        setLayout(new BorderLayout(25, 25));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(30, 30, 30, 30));

        // --- 1. EN-TÊTE : Titre et Bouton Retour ---
        
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        btnRetour = new JButton("← Retour au catalogue");
        btnRetour.setFont(new Font("Arial", Font.BOLD, 13));
        btnRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRetour.addActionListener(new ControleurRetourCatalogue(parent));
        header.add(btnRetour, BorderLayout.WEST);

        add(header, BorderLayout.NORTH);

        // --- CONTENU PRINCIPAL : 2 Colonnes ---
        
        JPanel panelDouble = new JPanel(new GridLayout(1, 2, 30, 0));
        panelDouble.setOpaque(false);

        // --- COLONNE DE GAUCHE : Fiche technique du Média (Blanche) ---
        JPanel colGauche = new JPanel();
        colGauche.setLayout(new BoxLayout(colGauche, BoxLayout.Y_AXIS));
        colGauche.setBackground(Color.WHITE);
        colGauche.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 220, 225), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));
//titre du film
        
        lblTitre = new JLabel("Titre du film");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitre.setForeground(new Color(40, 40, 40));

        //description/details des medias

        lblMeta = new JLabel("Réalisateur : -  |  Année : -  |  Genre : -");
        lblMeta.setFont(new Font("Arial", Font.ITALIC, 14));
        lblMeta.setForeground(new Color(110, 110, 110));

        lblNoteGlobal = new JLabel("Note moyenne : - ★");
        lblNoteGlobal.setFont(new Font("Arial", Font.BOLD, 16));
        lblNoteGlobal.setForeground(new Color(220, 170, 0));
//Synopsis
        
        JLabel lblSynoTitle = new JLabel("Synopsis :");
        lblSynoTitle.setFont(new Font("Arial", Font.BOLD, 14));

        taSynopsis = new JTextArea("Texte de description du média.");
        taSynopsis.setLineWrap(true);
        taSynopsis.setWrapStyleWord(true);
        taSynopsis.setEditable(false);
        taSynopsis.setFont(new Font("Arial", Font.PLAIN, 14));
        taSynopsis.setBackground(new Color(248, 248, 248));
        taSynopsis.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollSyno = new JScrollPane(taSynopsis);
        scrollSyno.setPreferredSize(new Dimension(300, 180));

        colGauche.add(lblTitre);
        colGauche.add(Box.createVerticalStrut(5));
        colGauche.add(lblMeta);
        colGauche.add(Box.createVerticalStrut(15));
        colGauche.add(lblNoteGlobal);
        colGauche.add(Box.createVerticalStrut(20));
        colGauche.add(lblSynoTitle);
        colGauche.add(Box.createVerticalStrut(5));
        colGauche.add(scrollSyno);

        panelDouble.add(colGauche);

// --- COLONNE DROITE : Donner un avis (Bordeaux/Rose pâle) ---
        JPanel colDroite = new JPanel();
        colDroite.setLayout(new BoxLayout(colDroite, BoxLayout.Y_AXIS));
        colDroite.setBackground(new Color(250, 240, 243)); // Fond rose pale
        colDroite.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 205, 212), 1),
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel lblAvisTitre = new JLabel("Donner mon avis");
        lblAvisTitre.setFont(new Font("Arial", Font.BOLD, 20));
        lblAvisTitre.setForeground(VuePrincipale.ROSE);

        JPanel formNote = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        formNote.setOpaque(false);
        formNote.add(new JLabel("Votre note : "));
        Integer[] notes = {1, 2, 3, 4, 5};
        comboVote = new JComboBox<>(notes);
        comboVote.setPreferredSize(new Dimension(60, 28));
        formNote.add(comboVote);

        JLabel lblSaisieCommentaire = new JLabel("Votre avis (optionnel) :");
        lblSaisieCommentaire.setFont(new Font("Arial", Font.BOLD, 13));

        taAvis = new JTextArea();
        taAvis.setLineWrap(true);
        taAvis.setWrapStyleWord(true);
        taAvis.setFont(new Font("Arial", Font.PLAIN, 13));
        JScrollPane scrollAvis = new JScrollPane(taAvis);
        scrollAvis.setPreferredSize(new Dimension(300, 130));

        btnEnregistrer = new JButton("Enregistrer mon avis");
        btnEnregistrer.setBackground(VuePrincipale.ROSE);
        btnEnregistrer.setForeground(Color.WHITE);
        btnEnregistrer.setFocusPainted(false);
        btnEnregistrer.setFont(new Font("Arial", Font.BOLD, 14));
        btnEnregistrer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnEnregistrer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (mediaCourant == null) {
                    return;
                }

                int note = (Integer) comboVote.getSelectedItem();
                try {
                    mediaCourant.ajouterNote(note);
                    String commentaire = taAvis.getText().trim();
                    if (!commentaire.isEmpty() && utilisateurCourant != null) {
                        mediaCourant.ajouterCritique(new Critique(note, commentaire, utilisateurCourant, mediaCourant));
                    }
                    lblNoteGlobal.setText(String.format("Note globale : %.1f / 5 ★", mediaCourant.getNoteMoyenne()));
                    JOptionPane.showMessageDialog(VueDetailMedia.this, "Votre avis a bien été enregistré.", "Avis enregistré", JOptionPane.INFORMATION_MESSAGE);
                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(VueDetailMedia.this, ex.getMessage(), "Erreur de note", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        //VerticalStrut => crée un composant invisible avec une valeur width fixe en parametre 
        
        colDroite.add(lblAvisTitre);
        colDroite.add(Box.createVerticalStrut(25));
        colDroite.add(formNote);
        colDroite.add(Box.createVerticalStrut(20));
        colDroite.add(lblSaisieCommentaire);
        colDroite.add(Box.createVerticalStrut(5));
        colDroite.add(scrollAvis);
        colDroite.add(Box.createVerticalStrut(25));
        colDroite.add(btnEnregistrer);

        //ajout de la colonne de droite
        panelDouble.add(colDroite);
        add(panelDouble, BorderLayout.CENTER);
    }

    /**
     * Reçoit le média et met à jour l'affichage dynamique.
     */
    public void afficherMedia(Media m) {
        if (m == null) return;

        this.mediaCourant = m;
        lblTitre.setText(m.getTitre());
        taSynopsis.setText(m.getSynopsis());
        lblNoteGlobal.setText(String.format("Note globale : %.1f / 5 ★", m.getNoteMoyenne()));

        if (m instanceof Film) {
            Film f = (Film) m;
            lblMeta.setText("Réalisateur : " + f.getRealisateur() + "  |  Année : " + f.getAnnee() + "  |  Genre : " + f.getGenre() + "  |  Durée : " + f.getDureeFilm() + " min");
        } else if (m instanceof Serie) {
            Serie s = (Serie) m;
            lblMeta.setText("Créateur : " + s.getRealisateur() + "  |  Année : " + s.getAnnee() + "  |  Genre : " + s.getGenre() + "  |  Saisons : " + s.getNbSaisons());
        }

        taAvis.setText("");
        comboVote.setSelectedIndex(4); // 5 étoiles par défaut
    }
}