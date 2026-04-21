public class Main {
    public static void main(String[] args) {

        AutomatVerwaltung automat = new AutomatVerwaltung();

    
        Getraenk cola = new Getraenk("Cola", "Kaltgetränk", 150, 5);
        Getraenk wasser = new Getraenk("Wasser", "Still", 100, 5);

        automat.fuegeGetraenkHinzu(cola, 10);
        automat.fuegeGetraenkHinzu(wasser, 20);

        
        automat.fuegeMuenzenHinzu(Muenze.EIN_EURO, 10);
        automat.fuegeMuenzenHinzu(Muenze.ZWEI_EURO, 5);

        automat.zeigeBestand();
    }
}