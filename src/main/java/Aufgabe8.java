import java.util.Scanner;

public class Aufgabe8 {

    private static final double MAX_GEWICHT = 31.5;
    private static final double MAX_LAENGE = 120;
    private static final double MAX_BREITE = 60;
    private static final double MAX_HOEHE = 60;

    private static final double BEARBEITUNGSGEBUEHR = 2.5;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double gewicht = leseDouble(scanner, "Gewicht des Pakets in kg: ");
        double laenge = leseDouble(scanner, "Länge in cm: ");
        double breite = leseDouble(scanner, "Breite in cm: ");
        double hoehe = leseDouble(scanner, "Höhe in cm: ");
        boolean gefahrgut = leseBoolean(scanner, "Enthält Gefahrgut (true/false): ");
        boolean zerbrechlich = leseBoolean(scanner, "Enthält zerbrechlichen Inhalt (true/false): ");

        if (istGefahrgut(gefahrgut)) {
            System.out.println("Annahme verweigert: Enthält Gefahrgut.");
        } else if (istSperrgut(gewicht, laenge, breite, hoehe)) {
            System.out.println("Sperrgut: Bitte Paket am Schalter abgeben.");
        } else {
            bearbeiteGueltigesPaket(scanner, zerbrechlich);
        }

        scanner.close();
    }

    private static boolean istGefahrgut(boolean gefahrgut) {
        return gefahrgut;
    }

    private static boolean istSperrgut(double gewicht, double laenge, double breite, double hoehe) {
        return gewicht > MAX_GEWICHT ||
                laenge > MAX_LAENGE ||
                breite > MAX_BREITE ||
                hoehe > MAX_HOEHE;
    }

    private static void bearbeiteGueltigesPaket(Scanner scanner, boolean zerbrechlich) {
        System.out.println("Paket angenommen.");

        if (zerbrechlich) {
            System.out.println("Vorsicht, zerbrechlich!");
        }

        Groesse groesse = leseGroesse(scanner);
        int preis = groesse.getPreis();

        preis = ausland(scanner, preis);

        preis = liefermethode(preis, scanner);

        int anzahl = leseInt(scanner, "Wie viele Pakete werden versendet? ");

        double gesamtpreis = berechneGesamtpreis(anzahl, preis);

        System.out.println("💰 Gesamtpreis: " + gesamtpreis + " €");
    }

    public static double berechneGesamtpreis(int anzahl, int basispreis) {

        double gebuehrenGesamt = anzahl * BEARBEITUNGSGEBUEHR;

        double rabatt = berechneRabatt(anzahl);
        double rabattBetrag = gebuehrenGesamt * rabatt;

        double gesamtpreis = (anzahl * basispreis) + gebuehrenGesamt - rabattBetrag;

        System.out.println("Bearbeitungsgebühren: " + gebuehrenGesamt + " €");
        System.out.println("Rabatt: " + (rabatt * 100) + "%");
        System.out.println("Rabattbetrag: " + rabattBetrag + " €");

        return gesamtpreis;
    }

    public static double berechneRabatt(int anzahl) {

        if (anzahl <= 10) {
            return 0.0;
        } else if (anzahl <= 50) {
            return 0.05;
        } else if (anzahl <= 100) {
            return 0.10;
        } else {
            return 0.20;
        }
    }

    public static int ausland(Scanner scanner, int preis) {
        System.out.print("Ausland (A) oder Inland (I): ");
        String land = scanner.next().toUpperCase();

        if (land.equals("A")) {
            preis += 10;
            System.out.println("Auslandszuschlag +10€");
        } else if (land.equals("I")) {
            System.out.println("Kein Zuschlag");
        } else {
            System.out.println("Ungültige Eingabe");
        }

        return preis;
    }

    public static int liefermethode(int preis, Scanner scanner) {

        System.out.print("Express (E) oder Normal (N): ");
        String versand = scanner.next().toUpperCase();

        if (versand.equals("E")) {
            preis += 10;
            System.out.println("Express +10€");

        } else if (versand.equals("N")) {
            System.out.println("Normaler Versand");

        } else {
            System.out.println("Ungültige Eingabe.");
        }

        return preis;
    }

    private static double leseDouble(Scanner scanner, String text) {
        System.out.print(text);
        return scanner.nextDouble();
    }

    private static boolean leseBoolean(Scanner scanner, String text) {
        System.out.print(text);
        return scanner.nextBoolean();
    }

    private static int leseInt(Scanner scanner, String text) {
        System.out.print(text);
        return scanner.nextInt();
    }

    private static Groesse leseGroesse(Scanner scanner) {
        System.out.print("Größe (S, M, L): ");
        String input = scanner.next().toUpperCase();
        return Groesse.valueOf(input);
    }
}

enum Groesse {
    S(5),
    M(10),
    L(15);

    private final int preis;

    Groesse(int preis) {
        this.preis = preis;
    }

    public int getPreis() {
        return preis;
    }
}