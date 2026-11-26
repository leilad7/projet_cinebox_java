package cineboxtest;

import cinebox.*;

public class ListeMediaTest {

    private ListeMedia liste;
    private Media media1;
    private Media media2;

    public static void main(String[] args) {
        ListeMediaTest test = new ListeMediaTest();

        test.ajouterMedia_Simple();
        test.ajouterMedia_Doublon();
        test.supprimerMedia_Existant();
        test.renommerListe_Autorise();
        test.renommerListe_Default();
        test.isDefault_Test();

        System.out.println("All tests passed.");
    }

    private void setup() {
        liste = new ListeMedia("Ma liste", false);

        media1 = new Media("Film1", 2020, "Real", "Action", "desc");
        media2 = new Media("Film2", 2021, "Real2", "Drama", "desc2");
    }

    // TEST 1
    private void ajouterMedia_Simple() {
        setup();

        liste.ajouterMedia(media1);

        assert(liste.getContenu().contains(media1)) : "Media non ajouté";
        System.out.println("ajouterMedia_Simple passed.");
    }

    // TEST 2
    private void ajouterMedia_Doublon() {
        setup();

        liste.ajouterMedia(media1);
        liste.ajouterMedia(media1);
        liste.ajouterMedia(media2);

        assert(liste.getContenu().size() == 1) : "Doublon ajouté";
        System.out.println("ajouterMedia_Doublon passed.");
    }

    // TEST 3
    private void supprimerMedia_Existant() {
        setup();

        liste.ajouterMedia(media1);
        liste.supprimerMedia(media1);

        assert(!liste.getContenu().contains(media1)) : "Suppression échouée";
        System.out.println("supprimerMedia_Existant passed.");
    }

    // TEST 4
    private void renommerListe_Autorise() {
        setup();

        liste.renommerListe("Nouvelle");

        assert(liste.getNomListe().equals("Nouvelle")) : "Renommage échoué";
        System.out.println("renommerListe_Autorise passed.");
    }

    // TEST 5
    private void renommerListe_Default() {
        liste = new ListeMedia("Default", true);

        liste.renommerListe("Test");

        assert(liste.getNomListe().equals("Default")) : "Liste default modifiée";
        System.out.println("renommerListe_Default passed.");
    }

    // TEST 6
    private void isDefault_Test() {
        setup();

        assert(!liste.isDefault()) : "Erreur isDefault";
        System.out.println("isDefault_Test passed.");
    }
}