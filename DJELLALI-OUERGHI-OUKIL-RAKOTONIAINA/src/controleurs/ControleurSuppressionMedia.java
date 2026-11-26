package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vues.VueListes;

/**
 * Contrôleur pour supprimer le média sélectionné d'une liste.
 * @author Ouerghi Soulaiman
 */
public class ControleurSuppressionMedia implements ActionListener {
    private final VueListes parent;

    public ControleurSuppressionMedia(VueListes parent) {
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        parent.supprimerMediaSelectionnee();
    }
}
