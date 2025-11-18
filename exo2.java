import java.util.InputMismatchException;
import java.util.Scanner;

public class Exo2Calculatrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Demande de l'opérateur
            System.out.print("Entrez un opérateur (+, -, *, /) : ");
            char op = sc.next().charAt(0);

            // Vérification de l'opérateur
            if (op != '+' && op != '-' && op != '*' && op != '/') {
                throw new IllegalArgumentException("Opérateur invalide !");
            }

            // Saisie des deux nombres
            System.out.print("Entrez le premier nombre : ");
            double a = sc.nextDouble();
            System.out.print("Entrez le deuxième nombre : ");
            double b = sc.nextDouble();

            // Gestion de la division par zéro
            if (op == '/' && b == 0) {
                throw new ArithmeticException("Division par zéro !");
            }

            // Calcul selon l’opérateur
            double resultat = 0;
            switch (op) {
                case '+': resultat = a + b; break;
                case '-': resultat = a - b; break;
                case '*': resultat = a * b; break;
                case '/': resultat = a / b; break;
            }

            System.out.println("Résultat = " + resultat);
        } 
        catch (InputMismatchException e) {
            System.out.println("Erreur : vous devez entrer un nombre !");
        } 
        catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        } 
        catch (ArithmeticException e) {
            System.out.println("Erreur : " + e.getMessage());
        } 
        finally {
            sc.close();
        }
    }
}