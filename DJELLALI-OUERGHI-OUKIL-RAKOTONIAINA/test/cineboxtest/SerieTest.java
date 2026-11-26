package cineboxtest;
import cinebox.Serie;
import cinebox.Episode;

public class SerieTest {
	private Serie serie;

    public static void main(String[] args) {
        SerieTest test = new SerieTest();

        test.ajouteEpisode_EntreeValide_NombreAjt();
        System.out.println("-------------------------------------------------");
        test.ajouteEpisode_EntreeNull_AucunAjt();
        System.out.println("-------------------------------------------------");
        test.calculMoyenneScore_AppelNormal_PasDErreur();
        System.out.println("-------------------------------------------------");
        test.calculMoyenneNotes_EntreesValides_ValeurCorrecte();
        System.out.println("-------------------------------------------------");

        System.out.println("TOUS LES TESTS SDE LA CLASSE SERIE SONT PASSES");
    }

    private void setup() {
        serie = new Serie("Breaking Bad", 2008, "Gilligan", "Drama", "Synopsis", 5);
       
    }
    
    

    private void ajouteEpisode_EntreeValide_NombreAjt() {
        setup();

        Episode e1 = new Episode(1, 1, "Episode 1", 50);
        Episode e2 = new Episode(1, 2, "Episode 2", 48);

        serie.ajouteEpisode(e1);
        serie.ajouteEpisode(e2);

        assert(serie.getNbEpisode() == 2);
        System.out.println("le test ajouteEpisode_EntreeValide_NombreAjt est passé");
    }

    private void ajouteEpisode_EntreeNull_AucunAjt() {
        setup();

        serie.ajouteEpisode(null);

        assert(serie.getNbEpisode() == 0);
        System.out.println("ajouteEpisode_EntreeNull_AucunAjt est passé");
    }

    private void calculMoyenneScore_AppelNormal_PasDErreur() {
        setup();

        serie.calculMoyenneScore();

        assert(serie != null);
        System.out.println("calculMoyenneScore_AppelNormal_PasDErreur est passé");
    }

    private void calculMoyenneNotes_EntreesValides_ValeurCorrecte() {
        setup();

        serie.ajouterNote(2.0);
        serie.ajouterNote(4.0);

        assert(serie.getNoteMoyenne() == 3.0);
        System.out.println("calculMoyenneNotes_EntreesValides_ValeurCorrecte est passé");
    }
}