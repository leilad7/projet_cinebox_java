package modeles;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Classe utilitaire pour sérialiser et charger les données de l'application.
 * @author Rakotoniaina Anjaratiana
 */
public class GestionnairePersistance {

    private GestionnairePersistance() {
        // utility class
    }

    public static boolean sauvegarder(String nomFichier, Object objet) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
            out.writeObject(objet);
            return true;
        } catch (IOException e) {
            System.err.println("[GestionnairePersistance] Impossible de sauvegarder : " + e.getMessage());
            return false;
        }
    }

    public static Object charger(String nomFichier) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomFichier))) {
            return in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[GestionnairePersistance] Impossible de charger : " + e.getMessage());
            return null;
        }
    }
}
