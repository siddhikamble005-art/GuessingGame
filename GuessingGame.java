import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String playAgain;

        do {
            int number = rand.nextInt(100) + 1; // 1 to 100
            int guess;
            int attempts = 0;

            System.out.println("I have generated a number between 1 and 100.");

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > number) {
                    System.out.println("Too high!");
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts.");
                }
            } while (guess != number);

            // Ask user if they want to play again
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
