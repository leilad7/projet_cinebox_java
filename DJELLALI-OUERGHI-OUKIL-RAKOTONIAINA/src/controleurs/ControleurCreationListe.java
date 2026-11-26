package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modeles.Utilisateur;
import vues.VueCreationListe;
import vues.VueListes;

/**
 * Contrôleur pour l'ouverture de la boîte de dialogue de création de liste.
 * @author Ouerghi Soulaiman
 */
public class ControleurCreationListe implements ActionListener {
    private final VueListes parent;
    private final Utilisateur utilisateur;

    public ControleurCreationListe(VueListes parent, Utilisateur utilisateur) {
        this.parent = parent;
        this.utilisateur = utilisateur;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        new VueCreationListe(parent, utilisateur);
    }
}
