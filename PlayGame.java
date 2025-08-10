import java.util.Random;
import java.util.Scanner;

public class PlayGame {
    static int highScore = Integer.MAX_VALUE; 

    public static void playGame(Scanner scanner, Random random, int maxRange, int maxAttempts) {
        int guess;
        int attempts = 0;
        int numberToGuess = random.nextInt(maxRange) + 1; 

        while (true) { 
            guess = getUserGuess(scanner);
            attempts++;

            if (attempts >= maxAttempts) {
                System.out.println("Out of attempts! The number was " + numberToGuess);
                break;
            }

            if(guess > numberToGuess) {
                System.out.println("Too high! Try again.\n");
            }
            else if(guess < numberToGuess) {
                System.out.println("Too low! Try again.\n");
            }
            else {
                System.out.println("Correct! You guessed in "+attempts+" attempts.\n");
                updateHighScore(attempts);
                break;
            }
        }
    }

    static int getUserGuess(Scanner scanner) {
        while(true) {
            System.out.print("Enter your guess: ");
            if(scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            else {
                System.out.println("Please enter a valid number.");
                scanner.next(); //clears invalid input
            }
            
        }
    }

    static boolean playAgain(Scanner scanner) {
        while (true) {
            System.out.print("\nDo you want to play again? (y/n): ");
            String ans = scanner.next().trim().toLowerCase();
            if (ans.startsWith("y")) {
                return true;
            } else if (ans.startsWith("n")) {
                return false;
            } else {
                System.out.println("Invalid input! Please enter 'y' or 'n'.");
                scanner.nextLine(); // clear input buffer just in case
            }
        }
    }

    static void updateHighScore(int attempts) {
        if(attempts < highScore) {
            highScore = attempts;
            System.out.println("New High Score "+highScore+".");
        }
        else {
            System.out.println("Unable to beat high score! Try again next time.");
        }
    }
}