import java.util.Random;
import java.util.Scanner;

public class SimpleGuessGame {
    int secretNumber;

    // Constructor to set the random number when the object is created
    public SimpleGuessGame() {
        Random rand = new Random();
        secretNumber = rand.nextInt(100) + 1; // Picks a number from 1 to 100
    }

    // Method to play the game
    public void play() {
        Scanner sc = new Scanner(System.in);
        int guess = 0;

        System.out.println("Guess a number between 1 and 100:");

        while (guess != secretNumber) {
            guess = sc.nextInt();

            if (guess < secretNumber) {
                System.out.println("Too low! Try again:");
            } else if (guess > secretNumber) {
                System.out.println("Too high! Try again:");
            } else {
                System.out.println("You got it!");
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
        // Creating the object automatically calls the constructor
        SimpleGuessGame game = new SimpleGuessGame();
        game.play();
    }
}
