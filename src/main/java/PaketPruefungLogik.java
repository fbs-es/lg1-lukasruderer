public class PaketPruefungLogik {

    private static final double MAX_GEWICHT = 31.5;
    private static final double MAX_LAENGE = 120;
    private static final double MAX_BREITE = 60;
    private static final double MAX_HOEHE = 60;

    public static String pruefePaket(double gewicht, double laenge, double breite, double hoehe, boolean gefahrgut,
            boolean zerbrechlich) {

        if (gefahrgut) {
            return "ANNAHME_VERWEIGERT";
        }

        if (gewicht > MAX_GEWICHT || laenge > MAX_LAENGE || breite > MAX_BREITE || hoehe > MAX_HOEHE) {
            return "SPERRGUT";
        }

        if (zerbrechlich) {
            return "ANGENOMMEN_ZERBRECHLICH";
        }

        return "ANGENOMMEN";
    }
}