package cineboxtest;
import cinebox.*; 

public class CritiqueTest {
    private Critique critique;

    // Setup
    public void setup() {
        Utilisateur auteur = new Utilisateur("alice", "alice@mail.com");
        Film film = new Film("Inception", 2010, "Christopher Nolan", "Science-fiction", "Un voyage au coeur d’un trou noir", 148);
        critique = new Critique(3, "Pas mal", auteur, film);
    }

    // Tests editCommentaire

    public void testEditCommentaireValide() {
        setup();
        critique.editCommentaire("Excellent film !");
        assert critique.getCommentaire().equals("Excellent film !") 
            : "editCommentaire doit mettre à jour avec un texte valide";
    }

    public void testEditCommentaireNull() {
        setup();
        critique.editCommentaire(null);
        assert critique.getCommentaire().equals("Pas mal") 
            : "editCommentaire ne doit pas modifier avec un texte null";
    }

    public void testEditCommentaireVide() {
        setup();
        critique.editCommentaire("");
        assert critique.getCommentaire().equals("Pas mal") 
            : "editCommentaire ne doit pas modifier avec un texte vide";
    }

    // Tests setNbEtoiles

    public void testSetNbEtoilesValide() {
        setup();
        critique.setNbEtoiles(5);
        assert critique.getNbEtoiles() == 5 
            : "setNbEtoiles doit accepter une valeur entre 1 et 5";
    }

    public void testSetNbEtoilesTropGrand() {
        setup();
        critique.setNbEtoiles(6);
        assert critique.getNbEtoiles() == 3 
            : "setNbEtoiles ne doit pas modifier si la valeur est > 5";
    }

    public void testSetNbEtoilesTropPetit() {
        setup();
        critique.setNbEtoiles(0);
        assert critique.getNbEtoiles() == 3 
            : "setNbEtoiles ne doit pas modifier si la valeur est < 1";
    }

    public static void main(String[] args) {
        CritiqueTest test = new CritiqueTest();

        test.testEditCommentaireValide();
        test.testEditCommentaireNull();
        test.testEditCommentaireVide();
        test.testSetNbEtoilesValide();
        test.testSetNbEtoilesTropGrand();
        test.testSetNbEtoilesTropPetit();

        System.out.println("Tous les tests de la classe Critique sont passés");
    }
}