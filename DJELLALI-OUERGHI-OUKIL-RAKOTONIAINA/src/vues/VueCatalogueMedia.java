package vues;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import modeles.Media;
import modeles.Film;
import modeles.Serie;
import modeles.FactoryMedia;

/**
 * Grille d'affiches du catalogue.
 * @author Oukil Celia
 */
public class VueCatalogueMedia extends JPanel {

    private JTextField tfRecherche;
    private JComboBox<String> comboType;
    private JPanel panelGrille;
    private VuePrincipale parent;

    public VueCatalogueMedia(VuePrincipale parentFrame) {
        this.parent = parentFrame;

        setLayout(new BorderLayout(20, 20));
        setBackground(VuePrincipale.BACKGROUND);
        setBorder(new EmptyBorder(25, 25, 25, 25));

        // Barre de recherche et filtres (en haut)
        JPanel panelNord = new JPanel(new BorderLayout());
        panelNord.setOpaque(false);

        JLabel lblTitre = new JLabel("Catalogue de Médias");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitre.setForeground(new Color(40, 40, 40));
        panelNord.add(lblTitre, BorderLayout.WEST);

        JPanel panelFiltres = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelFiltres.setOpaque(false);

        tfRecherche = new JTextField(22);
        tfRecherche.setFont(new Font("Arial", Font.PLAIN, 14));
        tfRecherche.setToolTipText("Rechercher un titre...");
        tfRecherche.setPreferredSize(new Dimension(200, 32));
        tfRecherche.setBorder(BorderFactory.createLineBorder(new Color(220, 210, 215), 1));

        String[] types = {"Tous les médias", "Films", "Séries"};
        comboType = new JComboBox<>(types);
        comboType.setFont(new Font("Arial", Font.PLAIN, 13));
        comboType.setPreferredSize(new Dimension(130, 32));

        panelFiltres.add(tfRecherche);
        panelFiltres.add(comboType);
        panelNord.add(panelFiltres, BorderLayout.EAST);

        add(panelNord, BorderLayout.NORTH);

        tfRecherche.addActionListener(e -> filtrerMedias());
        comboType.addActionListener(e -> filtrerMedias());

        // Grille pour les cartes de films
        panelGrille = new JPanel(new GridLayout(0, 4, 25, 25));
        panelGrille.setBackground(VuePrincipale.BACKGROUND);

        JScrollPane scrollPane = new JScrollPane(panelGrille);
        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        add(scrollPane, BorderLayout.CENTER);

        chargerCartesMedias();
    }

    // Remplit la grille avec les medias de la factory
    public void chargerCartesMedias() {
        panelGrille.removeAll();

        for (Media m : FactoryMedia.getTousLesMedias()) {
            JPanel card = creerCarteMedia(m);
            panelGrille.add(card);
        }

        panelGrille.revalidate();
        panelGrille.repaint();
    }

    private void filtrerMedias() {
        String recherche = tfRecherche.getText().trim().toLowerCase();
        String filtreType = (String) comboType.getSelectedItem();

        panelGrille.removeAll();
        for (Media m : FactoryMedia.getTousLesMedias()) {
            boolean correspondType = filtreType == null || filtreType.equals("Tous les médias")
                    || (filtreType.equals("Films") && m instanceof Film)
                    || (filtreType.equals("Séries") && m instanceof Serie);

            boolean correspondTexte = recherche.isEmpty() || m.getTitre().toLowerCase().contains(recherche);

            if (correspondType && correspondTexte) {
                panelGrille.add(creerCarteMedia(m));
            }
        }

        panelGrille.revalidate();
        panelGrille.repaint();
    }

    // Cree un bloc visuel pour un film ou une serie
    private JPanel creerCarteMedia(Media m) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE); 
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(230, 220, 225), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        int w = 250;
        int h = 400;

        // Label pour l'affiche
        JLabel lblImg = new JLabel();
        lblImg.setPreferredSize(new Dimension(w, h));
        lblImg.setHorizontalAlignment(SwingConstants.CENTER);
        lblImg.setFont(new Font("Arial", Font.BOLD, 14));

        // Chargement de l'image
        ImageIcon imageAffiche = chargerAfficheMedia(m.getTitre(), w, h);

        if (imageAffiche != null) {
            lblImg.setIcon(imageAffiche);
            lblImg.setOpaque(false);
            lblImg.setText("");
        } else {
            // Affichage texte par defaut si pas d'image
            lblImg.setOpaque(true);
            lblImg.setBackground(VuePrincipale.ROSE);
            lblImg.setForeground(Color.WHITE);
            lblImg.setText("<html><center><b>" + m.getTitre() + "</b></center></html>");
        }

        // Infos textuelles sous l'affiche (titre, note, type)
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 2, 2));
        textPanel.setOpaque(false);

        JLabel lblTitle = new JLabel(m.getTitre());
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));
        lblTitle.setForeground(new Color(50, 50, 50));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        String typeLabel = (m instanceof Film) ? "Film" : "Série";
        JLabel lblDetailMedia = new JLabel(String.format("★ %.1f  |  %s", m.getNoteMoyenne(), typeLabel));
        lblDetailMedia.setFont(new Font("Arial", Font.PLAIN, 12));
        lblDetailMedia.setForeground(new Color(130, 120, 125));
        lblDetailMedia.setHorizontalAlignment(SwingConstants.CENTER);

        textPanel.add(lblTitle);
        textPanel.add(lblDetailMedia);

        card.add(lblImg, BorderLayout.CENTER);
        card.add(textPanel, BorderLayout.SOUTH);

        // Double-clic pour ouvrir les details
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                parent.afficherFicheMedia(m);
            }
        });

        return card;
    }

    // Charge et redimensionne l'affiche .jpg
    private ImageIcon chargerAfficheMedia(String titre, int largeur, int hauteur) {
        String nomFichier = titre.toLowerCase()
                                 .replace(" ", "_")
                                 .replaceAll("[^a-z0-9_]", "") + ".jpg";

        java.net.URL imgURL = getClass().getResource("/images/" + nomFichier);

        if (imgURL != null) {
            ImageIcon icon = new ImageIcon(imgURL);
            Image imageRedimensionnee = icon.getImage().getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);
            return new ImageIcon(imageRedimensionnee);
        }
        
        return null;
    }
}