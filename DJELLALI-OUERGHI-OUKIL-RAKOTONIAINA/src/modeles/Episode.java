package modeles;
import java.io.Serializable;
public class Episode implements Serializable{

    private static final long serialVersionUID = 1L;
    
    private int nbSaison;
    private int nbEp;
    private String titreEp;
    private int dureeEp;

    public Episode(int nbSaison, int nbEp, String titreEp, int dureeEp) {
        this.nbSaison = nbSaison;
        this.nbEp = nbEp;
        this.titreEp = titreEp;
        this.dureeEp = dureeEp;
    }

    // getters
    
    public int getNbSaison() 
    { 
    	return nbSaison; 
    }
    
    public int getNbEp() 
    {
    	return nbEp; 
    }
    
    public String getTitreEp() 
    {
    	return titreEp; 
    }
    
    public int getDureeEp()
    {
    	return dureeEp; 
    }
    
    //toString()
    public String toString() {
        return "S" + nbSaison + "E" + nbEp + " : " + titreEp;
    }
}