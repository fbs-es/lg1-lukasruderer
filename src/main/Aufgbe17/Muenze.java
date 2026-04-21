public enum Muenze {
    EIN_CENT(1, "1 Cent"),
    ZWEI_CENT(2, "2 Cent"),
    FUENF_CENT(5, "5 Cent"),
    ZEHN_CENT(10, "10 Cent"),
    ZWANZIG_CENT(20, "20 Cent"),
    FUENFZIG_CENT(50, "50 Cent"),
    EIN_EURO(100, "1 Euro"),
    ZWEI_EURO(200, "2 Euro");

    private int wertInCent;
    private String beschreibung;

    Muenze(int wertInCent, String beschreibung) {
        this.wertInCent = wertInCent;
        this.beschreibung = beschreibung;
    }

    public int getWertInCent() {
        return wertInCent;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    // Cent → Euro Format
    public String inEuro() {
        return String.format("%.2f €", wertInCent / 100.0);
    }
}