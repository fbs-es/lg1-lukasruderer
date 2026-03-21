package fbs.lg1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComputerPlayerTest {

    private ComputerPlayer computer;

    @BeforeEach
    void setUp() {
        computer = new ComputerPlayer();
    }

    @Test
    void testInitialGuessIsInRange() {
        computer.makeGuess();
        int guess = computer.getGuess();
        assertTrue(guess >= 0 && guess <= 99);
    }

    @Test
    void testHigherFeedbackIncreasesGuess() {
        computer.makeGuess();
        int firstGuess = computer.getGuess();
        computer.updateRange("h");
        computer.makeGuess();
        int newGuess = computer.getGuess();
        assertTrue(newGuess > firstGuess);
    }

    @Test
    void testLowerFeedbackDecreasesGuess() {
        computer.makeGuess();
        int firstGuess = computer.getGuess();
        computer.updateRange("n");
        computer.makeGuess();
        int newGuess = computer.getGuess();
        assertTrue(newGuess < firstGuess);
    }

    @Test
    void testInvalidFeedbackDoesNotCrash() {
        computer.makeGuess();
        int guessBefore = computer.getGuess();
        computer.updateRange("invalid");
        computer.makeGuess();
        int guessAfter = computer.getGuess();
        assertTrue(guessAfter >= 0 && guessAfter <= 99);
    }
}