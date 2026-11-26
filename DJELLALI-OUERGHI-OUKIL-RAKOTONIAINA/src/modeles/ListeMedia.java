package modeles;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class ListeMedia implements Serializable {

    private static final long serialVersionUID = 1L;

    // Attributs
    private String nomListe;
    private boolean estDefaultListe; 
    private List<Media> contenu;
    private transient List<ObservateurListe> observateurs = new ArrayList<>();

    // Constructeur
    
    public ListeMedia(String nom, boolean estDefault) {
        this.nomListe = nom;
        this.estDefaultListe = estDefault;
        
        //initialisation de la liste
        this.contenu = new ArrayList<>();
        this.observateurs = new ArrayList<>();
    }

    public void ajouterObservateur(ObservateurListe observateur) {
        if (observateur != null && !observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    public void supprimerObservateur(ObservateurListe observateur) {
        observateurs.remove(observateur);
    }

    private void notifierObservateurs() {
        for (ObservateurListe observateur : observateurs) {
            observateur.listeModifiee(this);
        }
    }

    // methode ajouter media
    
    public void ajouterMedia(Media m) {
        if (m != null && !this.contenu.contains(m)) {
            this.contenu.add(m);
            notifierObservateurs();
        }
    }

    // methode supprimer media
   
    public void supprimerMedia(Media m) {
        if (this.contenu.remove(m)) {
            notifierObservateurs();
        }
    }

    //renomme la liste sauf celle par défaut
    
    public void renommerListe(String nouveauNom) {
        if (!this.estDefaultListe) {
            this.nomListe = nouveauNom;
        } else {
            System.out.println("Impossible de renommer la liste par défaut.");
        }
    }

    //----getters

    public String getNomListe() {
        return nomListe;
    }

    public List<Media> getContenu() {
        return contenu;
    }

    public boolean isDefault() {
        return estDefaultListe;
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        this.observateurs = new ArrayList<>();
    }

    //Methode toString()  
    
    public String toString() {
        return "Liste [" + nomListe + "] contient " + contenu.size() + " médias.";
    }
}