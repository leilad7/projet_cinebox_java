package modeles;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public abstract class Media implements Serializable, Evaluable {

    private static final long serialVersionUID = 1L;

    //ATTRIBUTS
    private String titre;
    private String synopsis;
    private String genre;
    private int annee;
    private String realisateur;
    private double noteMoyenne;
    private List<Double> notes = new ArrayList<>();
    private List<Critique> critiques = new ArrayList<>();

    //Constructeur
	
	public Media(String titre, int annee, String realisateur, String genre, String synopsis) {
	    this.titre = titre;        
	    this.annee = annee;        
	    this.realisateur = realisateur;
	    this.genre = genre;
	    this.synopsis = synopsis;
	    this.noteMoyenne = 0.0;
	}
	

	//GETTERS / SETTERS
	
	//Titre
	
	public List<Double> getNotes() {
	    return this.notes;
	}
	
	public String getTitre() {
		return this.titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}
	
	//Synopsis
	public String getSynopsis() {
		return this.synopsis;
	}

	public void setSynopsis(String synopsis) {
		this.synopsis = synopsis;
	}
	
	//Genre
	public String getGenre() {
		return this.genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}
	
	//Annee
	public int getAnnee() {
		return this.annee;
	}

	public void setAnnee(int annee) {
		this.annee = annee;
	}
	
	//Realisateur
	public String getRealisateur() {
		return this.realisateur;
	}

	public void setRealisateur(String realisateur) {
		this.realisateur = realisateur;
	}

	//Note Moyenne
	public void actualiserNoteMoyenne() {
		this.noteMoyenne = calculMoyenneNotes();
	}
	
	public double getNoteMoyenne() {
		actualiserNoteMoyenne();//met à jour la note moyenne
		return this.noteMoyenne;
	}
	
	
	//METHODES
	
	//Ajouter Note
	public void ajouterNote(double note) {
		if (note < 0 || note > 5) {
			throw new IllegalArgumentException("Note invalide");
		}
		this.notes.add(note);
		actualiserNoteMoyenne();
	}

	//Moyenne Note
	public double calculMoyenneNotes() {
		double moy;
		
		if(this.notes.isEmpty()) {
			moy = 0.0;
		}
		
		else {
			double somme = 0;
			
			for (Double note : this.notes){ // boucle sur chaque note
				somme += note;
			}
			
			moy = somme / this.notes.size();
		}
		
		return moy;
	}

    public void ajouterCritique(Critique critique) {
        if (critique != null) {
            this.critiques.add(critique);
        }
    }

    public List<Critique> getCritiques() {
        return new ArrayList<>(critiques);
    }
    

    public abstract void calculMoyenneScore();

}
