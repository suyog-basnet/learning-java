import java.util.Scanner;
import java.util.Random;
public class Ch22NumberGuessingGame {
    public static void main(String[] args) {
        Random random = new Random();
        int min = 1;
        int max = 100;
        int numberToGuess = random.nextInt(min, max + 1);
        int attempts = 0;
        Scanner scanner = new Scanner(System.in);
        int guess;

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.printf("I have selected a number between %d and %d. Can you guess it? \n", min, max);
        
        do{
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            if(guess < numberToGuess){
                System.out.println("Too low! Try again.");
            }
            else if(guess > numberToGuess){
                System.out.println("Too high! Try again.");
            }
            else{
                System.out.println("Congratulations! You've guessed the number " + numberToGuess + " in " + attempts + " attempts.");
            }
        }while(guess != numberToGuess);

        scanner.close();
    }
}
