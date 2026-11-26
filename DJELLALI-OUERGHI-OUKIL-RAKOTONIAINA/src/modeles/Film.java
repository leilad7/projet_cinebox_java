package modeles;
	import java.io.Serializable;
	
public class Film extends Media implements Serializable {

    private static final long serialVersionUID = 1L;

    //attributs
    private int dureeFilm; // Durée en minutes

    // constructeur
 
    public Film(String titre, int annee, String realisateur, String genre, String synopsis, int dureeFilm) {
        
        super(titre, annee, realisateur, genre, synopsis);
        this.dureeFilm = dureeFilm;
    }

    //methode abstraite de media
    @Override
    public void calculMoyenneScore() {
        System.out.println("Calcul du score moyen pour le film : " + getTitre());
    }

    // getter & setter
    public int getDureeFilm() {
        return dureeFilm;
    }

    public void setDureeFilm(int dureeFilm) {
        this.dureeFilm = dureeFilm;
    }

    // methode toString()
    
    public String toString() {
        return "[FILM] " + getTitre() + " (" + getAnnee() + ") - " + dureeFilm + " min";
    }
}