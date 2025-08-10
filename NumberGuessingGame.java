import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    static Random random = new Random();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Number Guessing Game..\n");

        do {
            int[] difficultySettings = DifficultyLevel.chooseDifficulty(scanner);
            PlayGame.playGame(scanner, random, difficultySettings[0], difficultySettings[1]);
        } while (PlayGame.playAgain(scanner));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}