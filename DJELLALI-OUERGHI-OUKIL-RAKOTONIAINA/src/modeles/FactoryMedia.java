package modeles;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

/**
 * Factory de données de l'application CineBox.
 * Elle initialise le catalogue, les utilisateurs et gère la persistance.
 * @author Rakotoniaina Anjaratiana
 */
public class FactoryMedia {

    private static final String DATA_FILE = "cinebox.dat";
    private static List<Media> tousLesMedias = new ArrayList<>();
    private static List<Utilisateur> tousLesUtilisateurs = new ArrayList<>();

    public static void initDonnees() {
        if (chargerDonnees()) {
            System.out.println("[Factory] Données chargées depuis le disque.");
            return;
        }

        tousLesMedias.clear();
        tousLesUtilisateurs.clear();

        creerCatalogue();
        creerUtilisateurs();
        interactions();
        sauvegarderDonnees();
    }

    private static void creerCatalogue() {

        Film f1 = new Film("Inception", 2010, "Christopher Nolan", "SF",
                "Dom Cobb est un voleur expérimenté dans l'art périlleux de l'extraction : sa spécialité consiste à s'approprier les secrets les plus précieux d'un individu, enfouis au plus profond de son subconscient, pendant qu'il rêve et que son esprit est particulièrement vulnérable. Très recherché pour ses talents dans l'univers trouble de l'espionnage industriel, Cobb est aussi devenu un fugitif traqué dans le monde entier. Cependant, une ultime mission pourrait lui permettre de retrouver sa vie d'avant.", 148);

        Film f2 = new Film("Parasite", 2019, "Bong Joon-ho", "Thriller",
                "Les quatre membres de la famille Ki-taek sont proches, mais sont au chômage et ont un avenir sombre. Le fils, Ki-woo, est recommandé par son ami pour un emploi de tuteur bien rémunéré, faisant naître l'espoir d'un revenu régulier. Portant les attentes de toute sa famille, il passe une entrevue. En arrivant chez M. Park, propriétaire d'une société informatique internationale, Ki-woo rencontre Yeon-kyo, la belle demoiselle de la maison. Une série d'incidents imparables les attend.", 132);

        tousLesMedias.add(f1);
        tousLesMedias.add(f2);

        Serie s1 = new Serie("Arcane", 2021, "Christian Linke", "Animation",
                "Les sœurs orphelines Vi et Powder causent des remous dans les rues souterraines de Zaun à la suite d'un braquage dans le très huppé Piltover. Idéaliste, le chercheur Jayce tente de maîtriser la magie par la science malgré les avertissements de son mentor. Le criminel Silco teste une substance puissante.", 1);

        s1.ajouteEpisode(new Episode(1, 1, "Welcome to the Playground", 45));
        s1.ajouteEpisode(new Episode(1, 2, "Some Mysteries Are Better Left Unsolved", 40));

        tousLesMedias.add(s1);
    }

    private static void creerUtilisateurs() {

        Utilisateur u1 = new Utilisateur("Léa_Millet", "lea@mail.com");
        Utilisateur u2 = new Utilisateur("Thomas_Darle", "thomas@mail.com");

        u1.getMesListes().add(new ListeMedia("Films à voir", true));
        u2.getMesListes().add(new ListeMedia("Séries à suivre", true));

        tousLesUtilisateurs.add(u1);
        tousLesUtilisateurs.add(u2);
    }

    // VERSION CORRIGÉE
    private static void interactions() {

        if (tousLesUtilisateurs.size() < 2 || tousLesMedias.isEmpty()) {
            return;
        }

        Utilisateur lea = tousLesUtilisateurs.get(0);
        Utilisateur thomas = tousLesUtilisateurs.get(1);
        Media film1 = tousLesMedias.get(0);

        thomas.sAbonner(lea);

        if (thomas.getMesListes().isEmpty()) {
            thomas.getMesListes().add(new ListeMedia("Mes listes", true));
        }

        ListeMedia maListeVus = thomas.getMesListes().get(0);
        maListeVus.ajouterMedia(film1);

        film1.getNoteMoyenne();
    }

    private static void sauvegarderDonnees() {
        Donnees donnees = new Donnees(tousLesMedias, tousLesUtilisateurs);
        if (GestionnairePersistance.sauvegarder(DATA_FILE, donnees)) {
            System.out.println("[Factory] Données sauvegardées dans " + DATA_FILE + ".");
        } else {
            System.err.println("[Factory] Échec de la sauvegarde des données.");
        }
    }

    private static boolean chargerDonnees() {
        Object objet = GestionnairePersistance.charger(DATA_FILE);
        if (!(objet instanceof Donnees)) {
            return false;
        }

        Donnees donnees = (Donnees) objet;
        tousLesMedias = donnees.medias;
        tousLesUtilisateurs = donnees.utilisateurs;
        return true;
    }

    private static class Donnees implements Serializable {
        private static final long serialVersionUID = 1L;
        private final List<Media> medias;
        private final List<Utilisateur> utilisateurs;

        public Donnees(List<Media> medias, List<Utilisateur> utilisateurs) {
            this.medias = medias;
            this.utilisateurs = utilisateurs;
        }
    }

    public static List<Media> getTousLesMedias() {
        return tousLesMedias;
    }

    public static List<Utilisateur> getTousLesUtilisateurs() {
        return tousLesUtilisateurs;
    }
}

//test