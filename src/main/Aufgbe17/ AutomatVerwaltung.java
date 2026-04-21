import java.util.HashMap;
import java.util.Map;

public class AutomatVerwaltung {

    private Map<Getraenk, Integer> getraenkeBestand;
    private Map<Muenze, Integer> muenzKasse;

    public AutomatVerwaltung() {
        getraenkeBestand = new HashMap<>();
        muenzKasse = new HashMap<>();
    }

    // Getränk hinzufügen
    public void fuegeGetraenkHinzu(Getraenk g, int anzahl) {
        getraenkeBestand.put(g, anzahl);
    }

    // --- Füngt Münzen hinzu (wie auf Screenshot 3)---
    public void fuegeMuenzenHinzu(Muenze m, int anzahl) {
        muenzKasse.put(m, muenzKasse.getOrDefault(m, 0) + anzahl);
    }

    // Bestand anzeigen
    public void zeigeBestand() {
        System.out.println("=== Getränke ===");
        for (Map.Entry<Getraenk, Integer> entry : getraenkeBestand.entrySet()) {
            System.out.println(entry.getKey() + " | Anzahl: " + entry.getValue());
        }

        System.out.println("\n=== Münzen ===");
        for (Map.Entry<Muenze, Integer> entry : muenzKasse.entrySet()) {
            System.out.println(entry.getKey().getBeschreibung() + " | Anzahl: " + entry.getValue());
        }
    }
}