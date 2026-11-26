package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import modeles.Utilisateur;
import vues.VueUtilisateurs;

/**
 * Contrôleur pour l'action d'abonnement à un autre utilisateur.
 * @author Ouerghi Soulaiman
 */
public class ControleurAbonnement implements ActionListener {
    private final Utilisateur courant;
    private final JComboBox<Utilisateur> comboUsers;
    private final VueUtilisateurs parent;

    public ControleurAbonnement(Utilisateur courant, JComboBox<Utilisateur> comboUsers, VueUtilisateurs parent) {
        this.courant = courant;
        this.comboUsers = comboUsers;
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Utilisateur selected = comboUsers.getItemAt(comboUsers.getSelectedIndex());
        if (selected != null) {
            courant.sAbonner(selected);
            parent.actualiserAbonnements();
        }
    }
}
