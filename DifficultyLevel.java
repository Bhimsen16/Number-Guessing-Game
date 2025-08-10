import java.util.Scanner;

public class DifficultyLevel {
    public static int[] chooseDifficulty(Scanner scanner) {
        int choice;
        int maxRange = 100, maxAttempts = 7; // default medium

        System.out.println("Modes: ");
        System.out.println("1. Easy -> 1-50 | 10 Attempts Max");
        System.out.println("2. Medium -> 1-100 | 7 Attempts Max");
        System.out.println("3. Hard -> 1-200 | 5 Attempts Max");
        
        System.out.print("\nChoose difficulty: ");
        choice = scanner.nextInt();

        switch (choice) {
            case 1 -> {
                // logic for Easy difficulty
                maxRange = 50;
                maxAttempts = 10;
            }

            case 2 -> {
                // logic for Medium difficulty
                maxRange = 100;
                maxAttempts = 7;
            }

            case 3 -> {
                // logic for Hard difficulty
                maxRange = 200;
                maxAttempts = 5;
            }

            default -> {
                // Handle invalid input
                System.out.println("Invalid Choice! Choose either 1, 2 or 3.");
            }
        }
        System.out.println("\nGuess a number between 1 and " + maxRange);

        return new int[] { maxRange, maxAttempts };
    }
}
