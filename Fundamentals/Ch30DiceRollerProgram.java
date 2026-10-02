import java.util.Random;
import java.util.Scanner;
public class Ch30DiceRollerProgram {
    public static void main(String[] args) {
        // JAVA Dice Roller Program
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        // Declare variables
        int no, total = 0;

        // Get no of dice from user
        System.out.print("Enter the no of dice to roll: ");
        no = scanner.nextInt();

        // Check if no of dice > 0
        if (no > 0){
        // Roll all the dice
            for(int i = 0; i < no; i++){
                int roll = random.nextInt(1,7);
                printDie(roll);
                System.out.println("You rolled: "+ roll);

                // Get the total
                total += roll;
            }
            System.out.println("Total: "+ total);
        }
        else{
            System.out.println("# of dice must be greater than 0");
        }

        scanner.close();

    }
    // Display ASCII of dice

    static void printDie(int roll) {

    String dice1 = """
         -------
        |       |
        |   •   |
        |       |
         -------
        """;

    String dice2 = """
         -------
        | •     |
        |       |
        |     • |
         -------
        """;

    String dice3 = """
         -------
        | •     |
        |   •   |
        |     • |
         -------
        """;

    String dice4 = """
         -------
        | •   • |
        |       |
        | •   • |
         -------
        """;

    String dice5 = """
         -------
        | •   • |
        |   •   |
        | •   • |
         -------
        """;

    String dice6 = """
         -------
        | •   • |
        | •   • |
        | •   • |
         -------
        """;

    switch (roll) {
        case 1 -> System.out.print(dice1);
        case 2 -> System.out.print(dice2);
        case 3 -> System.out.print(dice3);
        case 4 -> System.out.print(dice4);
        case 5 -> System.out.print(dice5);
        case 6 -> System.out.print(dice6);
        default -> System.out.println("Invalid dice roll");
    }
}

}
