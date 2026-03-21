package fbs.lg1;

import java.util.Scanner;

public class Game {

    private ComputerPlayer computer = new ComputerPlayer();
    private Scanner scanner = new Scanner(System.in);
    private int targetNumber;

    public void start() {
        targetNumber = (int) (Math.random() * 100);
        System.out.println("Willkommen zum Zahlenraten!");
        String feedback = "";
        while (!feedback.equals("win")) {
            computer.makeGuess();
            System.out.print("h / n / win? ");
            feedback = scanner.nextLine();
            computer.updateRange(feedback);
        }
        System.out.println("Computer hat die Zahl erraten!");
    }
}