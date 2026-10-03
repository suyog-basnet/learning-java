import java.util.Scanner;
import java.util.Random;
public class Ch37RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        //Declare variables
        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice, computerChoice;
        String playAgain = "yes";

        while(playAgain.equals("yes")){
            // Get choice from user
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();
            if (!playerChoice.equals("rock") && 
                !playerChoice.equals("paper") && 
                !playerChoice.equals("scissors") ){
                    System.out.println("Invalid choice");
                    continue;
                }

            // Get random choice for the computer
            computerChoice = choices[random.nextInt(3)];
            
            // check win condition
            if(playerChoice.equals(computerChoice)){
                System.out.println("It's a tie!");
            }
            else if((playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                       (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                       (playerChoice.equals("scissors") && computerChoice.equals("paper"))){
                System.out.println("You win!");
            }
            else{
                System.out.println("You lose!");
            }
            // ask to play again
            System.out.print("Play again (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();
            
        }

        // goodbye message
        System.out.println("Thanks for playing!");

        scanner.close();

    }
}
