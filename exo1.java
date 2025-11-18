import java.util.InputMismatchException;
import java.util.Scanner;

public class Exo1ArrayAccess {
    public static void main(String[] args) {
        int[] tabint = new int[] { 2, 6, 5, 9, 8, 10, 54, 21, 55 };
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez un indice entre 0 et " + (tabint.length - 1) + " : ");

        try {
            int indice = sc.nextInt();

            // Vérification manuelle des bornes
            if (indice < 0 || indice >= tabint.length) {
                throw new IndexOutOfBoundsException("Indice hors limites du tableau !");
            }

            System.out.println("Valeur à l’indice " + indice + " : " + tabint[indice]);
        }
        catch (InputMismatchException e) {
            System.out.println("Erreur : veuillez entrer un nombre entier !");
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}