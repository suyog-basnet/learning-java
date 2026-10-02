import java.util.Scanner;
public class Ch18EnhancedSwitches {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a day of the week: ");
        String day = scanner.nextLine();
        switch (day) {
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> 
                System.out.println("It is a weekday");
            case "Saturday", "Sunday" ->   
                System.out.println("It is a weekend");
            default -> 
                System.out.println(day + " is not a day");
        }
        scanner.close();

    }
}