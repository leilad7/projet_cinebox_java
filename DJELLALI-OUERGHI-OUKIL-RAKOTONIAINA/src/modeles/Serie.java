package modeles;

import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class Serie extends Media implements Serializable {

    private static final long serialVersionUID = 1L;

    private int nbSaisons;
    private List<Episode> episodes; 

    // constructeur
 
    public Serie(String titre, int annee, String realisateur, String genre, String synopsis, int nbSaisons) {
        
        super(titre, annee, realisateur, genre, synopsis);         
        this.nbSaisons = nbSaisons;
        this.episodes = new ArrayList<>();
    }

    // Methodes
    public void ajouteEpisode(Episode e) {
        if (e != null) {
            this.episodes.add(e);
        }
    }

    /**
     * Retourne le nombre total d'épisodes actuellement dans la série.
     */
    public int getNbEpisode() {
        return this.episodes.size();
    }

    //Methode héritée de media
    @Override
    public void calculMoyenneScore() {
        System.out.println("Calcul du score pour la série : " + getTitre());
    }

    //  getters & setters
    public int getNbSaisons() {
        return nbSaisons;
    }

    public void setNbSaisons(int nbSaisons) {
        this.nbSaisons = nbSaisons;
    }

    public List<Episode> getEpisodes() {
        return episodes;
    }

    // methode toString()
    
    public String toString() {
        return "[SÉRIE] " + getTitre() + " (" + nbSaisons + " saisons, " + getNbEpisode() + " épisodes)";
    }
}