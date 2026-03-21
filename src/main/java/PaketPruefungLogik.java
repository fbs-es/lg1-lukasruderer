public class PaketPruefungLogik {

    public static String pruefePaket(double gewicht, double laenge, double breite, double hoehe, boolean gefahrgut,
            boolean zerbrechlich) {
        double maxLaenge = 120;
        double maxBreite = 60;
        double maxHoehe = 60;

        if (gefahrgut) {
            return "ANNAHME_VERWEIGERT";
        } else if (gewicht > 31.5 || laenge > maxLaenge || breite > maxBreite || hoehe > maxHoehe) {
            return "SPERRGUT";
        } else if (zerbrechlich) {
            return "ANGENOMMEN_ZERBRECHLICH";
        } else {
            return "ANGENOMMEN";
        }
    }
}