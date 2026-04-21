package Aufgabe16;

import java.util.ArrayList;

public class algemeinkino {
    private char[][] saal = new char[14][10];

    algemeinkino(){
        initialisiereSaal();
        reserviereStandardPlaetze();
    }
    public void initialisiereSaal() {
        for (int i = 0; i < this.saal.length; i++) {
            for (int j = 0; j < this.saal[i].length; j++) {
                this.saal[i][j] = 'F';
            }
        }
       
    }

    public void reserviereStandardPlaetze() {  // macht
        int letzteReihe = this.saal.length - 1;
        for (int j = 0; j < this.saal[letzteReihe].length; j++) {
            this.saal[letzteReihe][j] = 'R';
        }
    }

    public void benutzeransichtreset( ArrayList<String> buchungsListe) {
        for (String platz : buchungsListe) {
            int reihe = platz.charAt(0) - 'A';
            int sitz = Integer.parseInt(platz.substring(1)) - 1;
            saal[reihe][sitz] = 'R';
        }
    }

    public void zeigeSaalplan() {
        System.out.print("   ");
        for (int j = 0; j < saal[0].length; j++) {
            System.out.print((j + 1) + " ");
        }
        System.out.println();

        for (int i = 0; i < saal.length; i++) {
            char reihenBuchstabe = (char) ('A' + i);
            System.out.print(reihenBuchstabe + "  ");

            for (int j = 0; j < saal[i].length; j++) {
                System.out.print(saal[i][j] + " ");
            }
            System.out.println();
        }
    }
}