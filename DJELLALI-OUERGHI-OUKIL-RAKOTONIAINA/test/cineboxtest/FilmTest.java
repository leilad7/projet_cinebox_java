package cineboxtest;
import cinebox.Film;

public class FilmTest {
	private Film film;
	
	
	public static void main(String[] args) {
		FilmTest test = new FilmTest();

        test.calculMoyenneScore_AppelNormal_PasDErreur(); //verifier que moyenne crash pas
        System.out.println("-------------------------------------------------");
        test.calculMoyenneNotes_EntreesValides(); //verifie que la moyenne est correcte
        System.out.println("-------------------------------------------------");
        test.calculMoyenneNotes_AucuneNote_RenvoieZero(); //gere le cas où la liste est vide(pas de films )
        System.out.println("-------------------------------------------------");
        
        System.out.println("TOUS LES TESTS DE LA CLASSE FILM SONT PASSES");}

    private void init() {
        film = new Film("paprika", 2006, "Kon", "Sci-Fi", "Synopsis", 90);
    }

    private void calculMoyenneScore_AppelNormal_PasDErreur() {
        init();

        film.calculMoyenneScore();

        assert(film != null);
        System.out.println("le test calculMoyenneScore_AppelNormal_PasDErreur est passé");
    }

    private void calculMoyenneNotes_EntreesValides() {
    	init();
        film.ajouterNote(4.0);
        film.ajouterNote(5.0);
        film.ajouterNote(3.0);

        assert(film.getNoteMoyenne() == 4.0);
        System.out.println("calculMoyenneNotes_EntreesValides est passé");
    }

    private void calculMoyenneNotes_AucuneNote_RenvoieZero() {
        init();

        assert(film.getNoteMoyenne() == 0.0);
        System.out.println("calculMoyenneNotes_AucuneNote_RenvoieZero est pssé");
    }
}