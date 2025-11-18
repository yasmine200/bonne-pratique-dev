import java.util.Scanner;

public class CalculatriceDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("MA CALCULATRICE À DIVISION");

        // Le programme demande à l'utilisateur de saisir 2 nombres
        System.out.println("Veuillez saisir un nombre :");
        int leftOperande = sc.nextInt();

        System.out.println("Veuillez saisir un autre nombre :");
        int rightOperande = sc.nextInt();

        double resultDiv = 0.0;

        // Vérifier que le diviseur n'est pas 0
        if (rightOperande != 0) {
            // On convertit en double pour éviter la division entière
            resultDiv = (double) leftOperande / rightOperande;
            System.out.println("Résultat de la division : " + resultDiv);
        } else {
            System.out.println("Erreur : division par zéro impossible !");
        }

        sc.close();
    }
}