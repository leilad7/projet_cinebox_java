package controleurs;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import vues.VuePrincipale;

/**
 * Contrôleur pour retourner au catalogue depuis une fiche détail.
 * @author Ouerghi Soulaiman
 */
public class ControleurRetourCatalogue implements ActionListener {

    private final VuePrincipale parent;

    public ControleurRetourCatalogue(VuePrincipale parent) {
        this.parent = parent;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        parent.retournerAuCatalogue();
    }
}
