package cineboxtest;
import cinebox.Film;
import cinebox.Media;


public class MediaTest {

    public static void main(String[] args) {
        System.out.println("---------Tests unitaires: Classe Media---------");

        try {
        	
        	//cas normaux
        	
            testInitialisationFilm();
            testAjoutNoteUnique();
            testCalculMoyennePrecision();
            
            // cas limites/erreurs
            
            calculMoyenneNotes_ListeVide_RetourneZero();
            ajouterNote_NoteNegative_LanceException();
            ajouterNote_NoteTropHaute_LanceException();

            System.out.println("\n Resultat: Tests réussis.");
            
        	} 
        catch (AssertionError e)
        {
            System.err.println("\n Echec des tests : " + e.getMessage());
        }
    }

  
  //--------- test 1: un film qui n'a pas de notes
    private static void testInitialisationFilm() 
    {
        Film f = new Film("Interstellar", 2014, "Nolan", "SF", "Voyage spatial", 169);
        
        
        assert (f.getNoteMoyenne() == 0.0) : "Note attendue: 0.0";
        
        // Verification liste note vide
        assert (f.getNotes().isEmpty()) : "La liste des notes doit être vide à la création";
        
        System.out.println("  > testInitialisationFilm : OK");
    }


  //--------- test 2: Ajout d'une note , change la taille de la liste et de la moyenne
    private static void testAjoutNoteUnique() 
    {
        Film f = new Film("Test", 2024, "R", "G", "S", 120);     
        f.ajouterNote(5.0);
        assert (f.getNotes().size() == 1) : "La liste devrait contenir 1 note";
        
        assert (f.getNoteMoyenne() == 5.0) : "La moyenne devrait être de 5.0";
        
        System.out.println("  > testAjoutNoteUnique : OK");
    }

 
  //--------- test 3: Moyenne calculée 
    private static void testCalculMoyennePrecision() 
    {
        Film f = new Film("Calcul", 2024, "R", "G", "S", 90);
        f.ajouterNote(4.0);
        f.ajouterNote(5.0);
        
        // Calcul attendu : (4+5)/2 = 4.5
        double resultat = f.getNoteMoyenne();
        
        assert (resultat == 4.5) : "Erreur. Resultat attendu : 4.5, Resultat obtenu : " + resultat;
        
        System.out.println("  > testCalculMoyennePrecision : OK");
    }
    
  
//--------- test 4: limite: Moyenne divisée par 0
     
       private static void calculMoyenneNotes_ListeVide_RetourneZero() 
       {
           Media m = new Media("Vide", 2024,"R","G","S");
            
           double resultat = m.calculMoyenneNotes();
            
           assert (resultat == 0.0) : "Une liste vide doit retourner une moyenne de 0.0";
           System.out.println("  > calculMoyenneNotes_ListeVide_RetourneZero : OK");
       }

//--------- test 5: erreur: Note < 0
      
       private static void ajouterNote_NoteNegative_LanceException() 
       {
           Media m = new Media("Erreur", 2024,"R","G","S");  
            try {
                m.ajouterNote(-1.0); // erreur expected
                assert false : "L'exception n'a pas été lancée pour une note négative.";
            } 
            catch (IllegalArgumentException e) {
            	//test reussi si exception catched
                System.out.println("  > ajouterNote_NoteNegative_LanceException : OK (" + e.getMessage() + ")");
            }
        }

        
//--------- test6: erreur: Note > 5
      
        private static void ajouterNote_NoteTropHaute_LanceException() {
            Media m = new Media ("Erreur", 2024, "R","G","S");
            
            try {
                m.ajouterNote(6.0); // note trop haute 
                assert false : "L'exception n'a pas été lancée pour une note > 5.";
            } catch (IllegalArgumentException e) {
                System.out.println("  > ajouterNote_NoteTropHaute_LanceException : OK (" + e.getMessage() + ")");
            }
        }
    }
