import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Pendu {

    public static String randomWorld(List<String> liste) {
        Random rand = new Random();
        return liste.get(rand.nextInt(liste.size()));
    }

    public static String guess(Scanner sc) {
        System.out.print("Devine une lettre : ");
        return sc.nextLine();
    }

    public static boolean find(String mot, String lettre) {
        for (int i = 0; i < mot.length(); i++) {
            if (mot.charAt(i) == lettre.charAt(0)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        List<String> mots = Arrays.asList("pomme", "banane", "cerise", "orange", "fraise");

        String motSecret = randomWorld(mots);

        Scanner sc = new Scanner(System.in);

        String motCache = "";

        for (int i = 0; i < motSecret.length(); i++) {
            motCache += "_";
        }

        int essai = 10;

        String motDejaUtiliser = "";

        while (essai > 0 && motCache.indexOf("_") != -1) {
            System.out.println("\nMot actuel : " + motCache);
            String lettre = guess(sc).toLowerCase();

            motDejaUtiliser += lettre.charAt(0);

            if (find(motSecret, lettre)) {
                String nouveauMotCache = "";
                for (int i = 0; i < motSecret.length(); i++) {
                    if (motSecret.charAt(i) == lettre.charAt(0)) {
                        nouveauMotCache += lettre.charAt(0);
                    } else {
                        nouveauMotCache += motCache.charAt(i);

                    }
                }
                motCache = nouveauMotCache;

                System.out.println("Vous avez trouver une lettre");
                System.out.println("Vous avez deja utiliser " + motDejaUtiliser + " lettres");
            } else {
                essai--;
                System.out.println("faux il te reste " + essai + " essais.");
                System.out.println("Vous avez deja utiliser " + motDejaUtiliser + " lettres");

            }
        }

        if (motCache.indexOf("_") == -1) {
            System.out.println("\nYou win le mot était : " + motSecret);
        } else {
            System.out.println("\nYou losse le mot était : " + motSecret);
        }

        sc.close();
    }
}
