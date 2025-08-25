import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int rounds = 3; // total number of rounds
        int maxAttempts = 7; // attempts per round
        int totalScore = 0;

        System.out.println("🎯 Welcome to Guess the Number Game!");
        System.out.println("I have a number between 1 and 100. Can you guess it?");

        for (int round = 1; round <= rounds; round++) {
            int numberToGuess = rand.nextInt(100) + 1;
            int attempts = 0;
            boolean guessed = false;

            System.out.println("\n--- Round " + round + " ---");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = sc.nextInt();
                attempts++;

                if (userGuess == numberToGuess) {
                    System.out.println("✅ Correct! You guessed the number in " + attempts + " attempts.");
                    int score = (maxAttempts - attempts + 1) * 10; // more points if guessed quickly
                    System.out.println("You earned " + score + " points.");
                    totalScore += score;
                    guessed = true;
                    break;
                } else if (userGuess < numberToGuess) {
                    System.out.println("🔼 The number is higher.");
                } else {
                    System.out.println("🔽 The number is lower.");
                }
            }

            if (!guessed) {
                System.out.println("❌ Out of attempts! The number was " + numberToGuess);
            }
        }

        System.out.println("\n🏆 Game Over! Your Total Score: " + totalScore);
        sc.close();
    }
}
