import java.time.LocalDate;
import java.util.Scanner;

public class Exo3DateDDMMYYYY {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Entrez une date au format JJMMAAAA : ");
        String saisie = sc.next();

        try {
            DateDDMMYYYY d = new DateDDMMYYYY(saisie);
            d.affiche();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            System.out.println("Utilisation de la date du jour.");
            DateDDMMYYYY d = new DateDDMMYYYY(); // date courante
            d.affiche();
        } finally {
            sc.close();
        }
    }
}

class InvalidDateException extends Exception {
    public InvalidDateException(String message) {
        super(message);
    }
}

class DateDDMMYYYY {
    private int jour, mois, annee;

    // Constructeur sans argument -> date du jour
    public DateDDMMYYYY() {
        LocalDate now = LocalDate.now();
        this.jour = now.getDayOfMonth();
        this.mois = now.getMonthValue();
        this.annee = now.getYear();
    }

    // Constructeur avec vérification du format
    public DateDDMMYYYY(String date) throws InvalidDateException {
        if (date == null || date.length() != 8 || !date.chars().allMatch(Character::isDigit)) {
            throw new InvalidDateException("Format incorrect (JJMMAAAA attendu)");
        }

        int jj = Integer.parseInt(date.substring(0, 2));
        int mm = Integer.parseInt(date.substring(2, 4));
        int aaaa = Integer.parseInt(date.substring(4, 8));

        if (mm < 1 || mm > 12) throw new InvalidDateException("Mois invalide : " + mm);

        int[] joursMois = {31, (estBissextile(aaaa) ? 29 : 28), 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (jj < 1 || jj > joursMois[mm - 1]) throw new InvalidDateException("Jour invalide : " + jj);

        this.jour = jj;
        this.mois = mm;
        this.annee = aaaa;
    }

    // Règle simplifiée : une année divisible par 4 est bissextile
    private boolean estBissextile(int annee) {
        return annee % 4 == 0;
    }

    public void affiche() {
        System.out.printf("%02d/%02d/%04d%n", jour, mois, annee);
    }
}