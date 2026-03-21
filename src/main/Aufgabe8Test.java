import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Aufgabe8Test {

    @Test
    void testGefahrgut() {
        assertEquals("ANNAHME_VERWEIGERT", PaketPruefungLogik.pruefePaket(10, 50, 30, 20, true, false));
    }

    @Test
    void testZuSchwer() {
        assertEquals("SPERRGUT", PaketPruefungLogik.pruefePaket(32, 50, 30, 20, false, false));
    }

    @Test
    void testMaesseZuGross() {
        assertEquals("SPERRGUT", PaketPruefungLogik.pruefePaket(10, 130, 30, 20, false, false));
    }

    @Test
    void testZerbrechlich() {
        assertEquals("ANGENOMMEN_ZERBRECHLICH", PaketPruefungLogik.pruefePaket(10, 50, 30, 20, false, true));
    }

    @Test
    void testNormal() {
        assertEquals("ANGENOMMEN", PaketPruefungLogik.pruefePaket(10, 50, 30, 20, false, false));
    }
}