import java.util.Scanner;

public class Aufgabe8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Gewicht des Pakets in kg ");
        double gewicht = scanner.nextDouble();

        System.out.print("Länge in c: ");
        double laenge = scanner.nextDouble();

        System.out.print("Breite in cm ");
        double breite = scanner.nextDouble();

        System.out.print("Höhe in cm ");
        double hoehe = scanner.nextDouble();

        System.out.print("Enthält Gefahrgut ");
        boolean gefahrgut = scanner.nextBoolean();

        System.out.print("Enthält zerbrechlichen Inhalt?  ");
        boolean zerbrechlich = scanner.nextBoolean();

        double maxLaenge = 120;
        double maxBreite = 60;
        double maxHoehe = 60;

        if (gefahrgut) {
            System.out.println("Annahme verweigert Gefahrgut darf nicht transportiert werden!");
        }

        else if (gewicht > 31.5 || laenge > maxLaenge || breite > maxBreite || hoehe > maxHoehe) {
            System.out.println("Sperrgut: Bitte Paket am Schalter abgeben.");
        }

        else {
            System.out.println("Paket angenommen. Versandbestätigung wird gedruckt.");
            if (zerbrechlich) {
                System.out.println("Interner Vermerk: Vorsicht, zerbrechlich!");
            }
        }

        scanner.close();
    }
}