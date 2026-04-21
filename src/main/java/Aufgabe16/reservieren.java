package Aufgabe16;

import java.util.Scanner;
import java.util.ArrayList;

public class reservieren {
    public String fortsetzen = "";
    Scanner scanner = new Scanner(System.in);
    algemeinkino kinoVerwaltung = new algemeinkino();
    ArrayList<String> buchungsListe = new ArrayList<>();

    public void startReservierung(char[][] saal) {
        System.out.println("Möchten Sie eine Reservierung vornehmen? (J/N)");
        String antwort = scanner.next().toUpperCase();

        if (antwort.equals("J")) {
            prozessAusfuehren(saal);
        } else if (antwort.equals("N")) {
            System.out.println("Vielen Dank für Ihr Interesse.");
            System.exit(0);
        } else {
            System.out.println("Ungültige Eingabe. Programm wird beendet.");
            System.exit(0);
        }
    }

    public boolean maximalreservirungsmöglichkeit(char[][] saal, int reihe, int sitz) {
        int count = 1;
        int links = sitz - 1;
        while (links >= 0 && saal[reihe][links] == 'R') {
            count++;
            links--;
        }
        int rechts = sitz + 1;
        while (rechts < saal[reihe].length && saal[reihe][rechts] == 'R') {
            count++;
            rechts++;
        }
        if (count > 3) {
            System.out.println("Sicherheitsrichtlinie: Maximal 3 Plätze nebeneinander erlaubt.");
            return false;
        }
        return true;
    }

    public void prozessAusfuehren(char[][] saal) {
        do {
            kinoVerwaltung.zeigeSaalplan(saal);

            while (true) {
                System.out.println("Geben Sie die Reihe ein (A-N):");
                String reiheInput = scanner.next().toUpperCase();
                String gueltigeReihen = "ABCDEFGHIJKLMN";

                if (gueltigeReihen.contains(reiheInput) && reiheInput.length() == 1) {
                    int reihenIndex = reiheInput.charAt(0) - 'A';

                    System.out.println("Geben Sie die Sitznummer ein (1-9):");
                    String sitzInput = scanner.next();
                    String gueltigeSitze = "123456789";

                    if (gueltigeSitze.contains(sitzInput) && sitzInput.length() == 1) {
                        int sitzIndex = Integer.parseInt(sitzInput) - 1;

                        if (saal[reihenIndex][sitzIndex] == 'R') {
                            System.out.println("Dieser Platz ist bereits reserviert.");
                        } else {
                            if (maximalreservirungsmöglichkeit(saal, reihenIndex, sitzIndex)) {
                                saal[reihenIndex][sitzIndex] = 'R';
                                String ticket = reiheInput + sitzInput;
                                buchungsListe.add(ticket);
                                System.out.println("Platz " + ticket + " wurde erfolgreich vorgemerkt.");
                                break;
                            }
                        }
                    } else {
                        System.out.println("Eingabe ist nicht gestattet (1-9 erwartet).");
                    }
                } else {
                    System.out.println("Eingabe ungültig (A-N erwartet).");
                }
            }

            System.out.println("Möchten Sie weitere Plätze buchen? (JA/NEIN)");
            fortsetzen = scanner.next().toLowerCase();

        } while (fortsetzen.equals("ja"));

        Zahlungsbetrag();
        Quittung(saal);
    }

    public void Quittung(char[][] saal) {
        String erlaubtejn = "JN";
        System.out.println("Möchten Sie eine Quittung erstellen? (J/N)");
        String quittung = scanner.next().toUpperCase();

        if (erlaubtejn.contains(quittung) && quittung.length() == 1) {
            if (quittung.equals("J")) {
                java.time.LocalDate heute = java.time.LocalDate.now();
                java.time.LocalTime zeit = java.time.LocalTime.now();
                java.time.format.DateTimeFormatter dFormat = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy");
                java.time.format.DateTimeFormatter tFormat = java.time.format.DateTimeFormatter.ofPattern("HH:mm");

                System.out.println(
                        "Das ist die folgende rechnung ich freue mich sehr Sie Ihnen die rechnung jetzt zu übereichen");

                System.out.println("\n\n    __________________________________________ ");
                System.out.println("   /                                          \\");
                System.out.println("  |            PREMIUM CINEMA GMBH             |");
                System.out.println("  |          RESERVIERUNGSBESTÄTIGUNG          |");
                System.out.println("  |____________________________________________|");
                System.out.printf("  |  DATUM:    %-31s |%n", heute.format(dFormat));
                System.out.printf("  |  UHRZEIT:  %-27s Uhr |%n", zeit.format(tFormat));
                System.out.println("  |____________________________________________|");
                System.out.println("  |  RESERVIERTE SITZPLÄTZE:                   |");
                System.out.println("  |  ----------------------------------------  |");

                for (String platz : buchungsListe) {
                    System.out.printf("  |  > REIHE: %-2s | SITZ: %-19s |%n",
                            platz.charAt(0), platz.substring(1));
                }

                System.out.println("  |  ----------------------------------------  |");
                System.out.println("  |           IHR EINLASS-ZERTIFIKAT           |");
                System.out.println("  |      ▄▄▄▄▄▄▄  ▄  ▄▄ ▄▄  ▄▄▄▄▄▄▄            |");
                System.out.println("  |      █ ▄▄▄ █ ▀█▄▀██  █  █ ▄▄▄ █            |");
                System.out.println("  |      █ ███ █ █ ▀ █▀  █  █ ███ █            |");
                System.out.println("  |      █▄▄▄▄▄█ █ █ ▀ █ ▀  █▄▄▄▄▄█            |");
                System.out.println("  |      ▄▄▄ ▄▄▄▄▀▀▄█▄▀█ ▄█▄▄▄ ▄▄▄             |");
                System.out.println("  |      █▄▄▄▄▄█ ▀▀  ▀▀▀ ▀  ▀▀ █▄█             |");
                System.out.println("  |____________________________________________|");
                System.out.println("   \\__________________________________________/");
            } else {
                System.out.println("Vielen Dank für Ihre Reservierung.");
            }
        } else {
            System.out.println("Es tut uns leid, es kam zu einem Eingabefehler.");
        }

        kinoVerwaltung.benutzeransichtreset(saal, buchungsListe);
        kinoVerwaltung.zeigeSaalplan(saal);
    }

    public void Zahlungsbetrag() {

        System.out.println("Wie viele Plätze haben Sie vorgemerkt");
        int plaezeanzahl = scanner.nextInt();
        int zuzahlen = 20 * plaezeanzahl;

        System.out.println("Der für Sie zu zahlöende Betrag beläuft sich auf " + zuzahlen + " Euro");

    }
}