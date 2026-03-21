package fbs.lg1;

import java.util.Random;

public class ComputerPlayer {

    private int cg;
    private int min = 0;
    private int max = 99;

    public void makeGuess() {
        cg = (min + max) / 2;
        System.out.println("Computer ratet: " + cg);
    }

    public int getGuess() {
        return cg;

    }

    public void updateRange(String feedback) {
        switch (feedback.toLowerCase()) {
            case "h":
                min = cg + 1;
                break;
            case "n":
                max = cg - 1;
                break;
            case "win":
                break;
            default:
                System.out.println("Ungültige Eingabe. Bitte h, n oder win eingeben.");
        }
    }
}