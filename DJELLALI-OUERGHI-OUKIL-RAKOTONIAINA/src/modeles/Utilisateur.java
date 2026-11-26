package modeles;

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

public class Utilisateur implements Serializable {

    private static final long serialVersionUID = 1L;

    private String pseudo;
    private String mail;
    private String photoProfil;
    private int nbFilmsVus;
    private int nbSeriesVues;
    private List<ListeMedia> mesListes;
    private List<Utilisateur> abonnements;
	

	public Utilisateur(String pseudo, String mail) {
		this.pseudo = pseudo;
		this.mail = mail;
		this.photoProfil = "";
		this.nbFilmsVus = 0;
		this.nbSeriesVues = 0;
        this.abonnements = new ArrayList<>();
        this.mesListes = new ArrayList<>();
	}

	public String getPseudo() { return this.pseudo; }

	public void setPseudo(String pseudo) {
		this.pseudo = pseudo;
	}

	public String getMail() {
		return this.mail;
	}

	/**
	 * 
	 * @param mail
	 */
	public void setMail(String mail) {
		this.mail = mail;
	}

	public List<ListeMedia> getMesListes() {
		return this.mesListes;
	}

	public List<Utilisateur> getAbonnements() {
		return this.abonnements;
	}

	public String getPhotoProfil() {
		return this.photoProfil;
	}

	/**
	 * 
	 * @param photoProfil
	 */
	public void setPhotoProfil(String photoProfil) {
		this.photoProfil = photoProfil;
	}

	public int getNbFilmsVus() {
		return this.nbFilmsVus;
	}

	
	public void setNbFilmsVus(int nbFilmsVus) {
		this.nbFilmsVus = nbFilmsVus;
	}

	public int getNbSeriesVues() {
		return this.nbSeriesVues;
	}

	
	public void setNbSeriesVues(int nbSeriesVues) {
		this.nbSeriesVues = nbSeriesVues;
	}

	
	public void sAbonner(Utilisateur u) {
		// TODO - implement Utilisateur.sAbonner
		if (u != null && !this.abonnements.contains(u) && u != this) {
			this.abonnements.add(u);
		}
	}

	
	public void seDesabonner(Utilisateur u) {
		// TODO - implement Utilisateur.seDesabonner
		this.abonnements.remove(u);
	}
	
	@Override
	public String toString() {
	    return pseudo; 
	}

}
