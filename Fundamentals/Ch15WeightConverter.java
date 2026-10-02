import java.util.Scanner;
public class Ch15WeightConverter {
    public static void main(String[] args) {

        // Weight conversion program
        Scanner scanner = new Scanner(System.in);

        // Declaring variables

        double weight, convertedWeight;
        int choice;


        // welcome message
        System.out.println("Welcome to the Weight Converter Program!");
        System.out.println("Please select the conversion option:");
        System.out.println("1. Convert pounds (lbs) to kilograms (kgs)");
        System.out.println("2. Convert kilograms (kgs) to pounds (lbs)");

        // Prompt user for input
        System.out.print("Enter your choice (1 or 2): ");
        choice = scanner.nextInt();

        // option 1 convert lbs to kgs
        if (choice == 1) {
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            convertedWeight = weight * 0.45359237;
            System.out.printf("%.2f lbs is equal to %.2f kgs%n", weight, convertedWeight);
        }

        // option 2 convert kgs to lbs
        else if (choice == 2) {
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            convertedWeight = weight / 0.45359237;
            System.out.printf("%.2f kgs is equal to %.2f lbs%n", weight, convertedWeight);
        }

        // else print not valid option
        else {
            System.out.println("Invalid option. Please select 1 or 2.");
        }
        scanner.close();
    }
}
