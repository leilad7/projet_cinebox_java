package cineboxtest;
import cinebox.*;

public class UtilisateurTest {
    private Utilisateur alice;
    private Utilisateur bob;

    // Setup
    public void setup() {
        alice = new Utilisateur("alice", "alice@mail.com");
        bob   = new Utilisateur("bob",   "bob@mail.com");
    }

    // Tests sAbonner

    public void testSAbonnerValide() {
        setup();
        alice.sAbonner(bob);
        assert alice.getAbonnements().contains(bob) 
            : "alice doit être abonnée à bob";
    }

    public void testSAbonnerNull() {
        setup();
        alice.sAbonner(null);
        assert alice.getAbonnements().isEmpty() 
            : "sAbonner(null) ne doit rien ajouter";
    }

    public void testSAbonnerSoiMeme() {
        setup();
        alice.sAbonner(alice);
        assert alice.getAbonnements().isEmpty() 
            : "un utilisateur ne peut pas s'abonner à lui-même";
    }

    public void testSAbonnerDejaAbonne() {
        setup();
        alice.sAbonner(bob);
        alice.sAbonner(bob);
        assert alice.getAbonnements().size() == 1 
            : "sAbonner 2 fois au même utilisateur ne doit pas créer de doublon";
    }

    // Tests seDesabonner

    public void testSeDesabonner() {
        setup();
        alice.sAbonner(bob);
        alice.seDesabonner(bob);
        assert !alice.getAbonnements().contains(bob) 
            : "alice ne doit plus être abonnée à bob après désabonnement";
    }

    public void testSeDesabonnerNonAbonne() {
        setup();
        alice.seDesabonner(bob); // bob n’était pas abonné
        assert alice.getAbonnements().isEmpty() 
            : "seDesabonner sur un non-abonné ne doit pas planter";
    }

    public static void main(String[] args) {
        UtilisateurTest test = new UtilisateurTest();

        test.testSAbonnerValide();
        test.testSAbonnerNull();
        test.testSAbonnerSoiMeme();
        test.testSAbonnerDejaAbonne();
        test.testSeDesabonner();
        test.testSeDesabonnerNonAbonne();

        System.out.println("Tous les tests de la classe Utilisateur sont passés");
    }
}