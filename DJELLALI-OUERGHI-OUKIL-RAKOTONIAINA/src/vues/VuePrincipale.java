package vues;

import modeles.Utilisateur;
import modeles.FactoryMedia;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import modeles.Media;
import java.awt.CardLayout;

/**
 * Fenetre principale de l'appli.
 * @author Oukil Celia
 */
public class VuePrincipale extends JFrame {

    private Utilisateur utilisateurCourant;
    private VueListes vueListes;
    private VueUtilisateurs vueUtilisateurs;

    public static final Color ROSE = new Color(161, 43, 66); // bordeaux navbar
    public static final Color BACKGROUND = new Color(248, 245, 247); // gris/rose tres clair pour le fond

    private CardLayout cardLayout;
    private JPanel panelContenu; 

    private VueCatalogueMedia vueCatalogue;
    private VueDetailMedia vueDetail;

    public VuePrincipale() {
        setTitle("CineBox");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Barre de navigation supérieure
        JPanel navbar = new JPanel(new BorderLayout());
        navbar.setBackground(ROSE);
        navbar.setPreferredSize(new Dimension(getWidth(), 65));
        navbar.setBorder(new EmptyBorder(10, 20, 10, 20));

        // Chargement securise du logo
        java.net.URL logoURL = getClass().getResource("/images/cinebox-logo.png");
        JLabel lblLogo;
        
        if (logoURL != null) {
            ImageIcon logoIcon = new ImageIcon(logoURL);      
            Image imageScaled = logoIcon.getImage().getScaledInstance(130, 40, Image.SCALE_SMOOTH);        
            lblLogo = new JLabel(new ImageIcon(imageScaled));    
        } else {
            // fallback texte si pas d'image
            lblLogo = new JLabel("★ CineBox");
            lblLogo.setFont(new Font("Arial", Font.BOLD, 22));
            lblLogo.setForeground(Color.WHITE);
        }
        navbar.add(lblLogo, BorderLayout.WEST);

        // Boutons du menu
        JPanel menuPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 5));
        menuPanel.setOpaque(false);

        JButton btnAccueil = creerBoutonMenu("Accueil");
        JButton btnCatalogue = creerBoutonMenu("Catalogue");
        JButton btnListes = creerBoutonMenu("Mes Listes");
        JButton btnSocial = creerBoutonMenu("Social");
        JButton btnProfil = creerBoutonMenu("Mon Profil");

        menuPanel.add(btnAccueil);
        menuPanel.add(btnCatalogue);
        menuPanel.add(btnListes);
        menuPanel.add(btnSocial);
        menuPanel.add(btnProfil);

        navbar.add(menuPanel, BorderLayout.EAST);
        add(navbar, BorderLayout.NORTH);

        // Panel principal avec CardLayout
        cardLayout = new CardLayout();
        panelContenu = new JPanel(cardLayout);
        panelContenu.setBackground(BACKGROUND);

        // Recup de l'utilisateur courant de la factory
        utilisateurCourant = FactoryMedia.getTousLesUtilisateurs().get(0);

        // Instanciation des ecrans
        vueCatalogue = new VueCatalogueMedia(this);
        vueDetail = new VueDetailMedia(this);

        vueListes = new VueListes(this, utilisateurCourant);
        vueUtilisateurs = new VueUtilisateurs(FactoryMedia.getTousLesUtilisateurs(), utilisateurCourant);

        // Ajout des ecrans au CardLayout
        panelContenu.add(vueCatalogue, "CATALOGUE");
        panelContenu.add(vueDetail, "DETAIL");
        panelContenu.add(vueListes, "LISTES");
        panelContenu.add(vueUtilisateurs, "SOCIAL");

        // Accueil personnalisé et profil temporaire
        panelContenu.add(creerEcranAccueil(), "ACCUEIL");
        panelContenu.add(creerEcranPlaceholder("Mon Profil"), "PROFIL");

        add(panelContenu, BorderLayout.CENTER);

        // Listeners pour la navigation
        btnAccueil.addActionListener(e -> cardLayout.show(panelContenu, "ACCUEIL"));

        btnCatalogue.addActionListener(e -> {
            vueCatalogue.chargerCartesMedias();
            cardLayout.show(panelContenu, "CATALOGUE");
        });

        btnListes.addActionListener(e -> cardLayout.show(panelContenu, "LISTES"));
        btnSocial.addActionListener(e -> cardLayout.show(panelContenu, "SOCIAL"));
        btnProfil.addActionListener(e -> cardLayout.show(panelContenu, "PROFIL"));

        // Ecran de depart
        cardLayout.show(panelContenu, "ACCUEIL");
    }

    // Helper pour uniformiser le style des boutons du menu
    private JButton creerBoutonMenu(String texte) {
        JButton btn = new JButton(texte);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Panel generique pour les onglets vides
    private JPanel creerEcranPlaceholder(String titre) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);
        JLabel label = new JLabel(titre);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(new Color(100, 100, 100));
        panel.add(label);
        return panel;
    }

    // Ecran d'accueil avec le logo et le slogan
    private JPanel creerEcranAccueil() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(BACKGROUND);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        // Container horizontal pour le logo et le texte
        JPanel panelCentre = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelCentre.setOpaque(false);

        // Logo
        java.net.URL logoURL = getClass().getResource("/images/cinebox-logo.png");
        if (logoURL != null) {
            ImageIcon logoIcon = new ImageIcon(logoURL);
            Image img = logoIcon.getImage().getScaledInstance(150, 45, Image.SCALE_SMOOTH);
            JLabel lblLogoAccueil = new JLabel(new ImageIcon(img));
            panelCentre.add(lblLogoAccueil);
        }

        // Titre de bienvenue
        JLabel lblTitre = new JLabel("Bienvenue sur CineBox !");
        lblTitre.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitre.setForeground(new Color(40, 40, 40));
        panelCentre.add(lblTitre);

        panel.add(panelCentre, gbc);

        // Slogan en dessous
        gbc.gridy = 1;
        JLabel lblSlogan = new JLabel("Suivez vos films. Partagez vos avis.");
        lblSlogan.setFont(new Font("Arial", Font.ITALIC, 16));
        lblSlogan.setForeground(new Color(120, 110, 115));
        panel.add(lblSlogan, gbc);

        return panel;
    }

    // Methode appelee par les autres pour afficher un detail
    public Utilisateur getUtilisateurCourant() {
        return utilisateurCourant;
    }

    public void afficherFicheMedia(Media m) {
        vueDetail.afficherMedia(m);
        cardLayout.show(panelContenu, "DETAIL");
    }

    // Permet le retour au catalogue
    public void retournerAuCatalogue() {
        cardLayout.show(panelContenu, "CATALOGUE");
    }
}