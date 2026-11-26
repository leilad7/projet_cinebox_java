package modeles;

/**
 * Interface indiquant qu'un élément peut être évalué.
 */
public interface Evaluable {
    void ajouterNote(double note);
    double getNoteMoyenne();
}
