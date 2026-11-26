package application;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import modeles.FactoryMedia;
import vues.VuePrincipale;

/**
 * Début du programme de l'application CineBox.
 * @author Rakotoniaina Anjaratiana
 */
public class ApplicationMedias {
    public static void main(String[] args) {
        System.out.println("[Initialisation des données FactoryMedia...]");
        FactoryMedia.initDonnees();
    
// Lance l'interface et throw une exception si l'application ne se lance pas
        SwingUtilities.invokeLater(() -> {
            try {
                VuePrincipale frame = new VuePrincipale();
                frame.setVisible(true);
                System.out.println("Démarrage de Cinebox...");
            } catch (Exception e) {
                System.err.println("[ERREUR] Impossible de lancer l'application : " + e.getMessage());  
            }
        });
    }
}

