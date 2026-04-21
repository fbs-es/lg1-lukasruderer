import java.util.Scanner;

public class zahlungsmethode {
    Scanner scanner = new Scanner(System.in);
    zahlungsmethode zm = new zahlungsmethode();

    public void Zahlungsbetrag() {

        System.out.println("Wie viele Plätze haben Sie vorgemerkt");
        int plaezeanzahl = scanner.nextInt();
        int zuzahlen = 20 * plaezeanzahl;

        System.out.println("Der für Sie zu zahlöende Betrag beläuft sich auf " + zuzahlen + " Euro");

    }
}
