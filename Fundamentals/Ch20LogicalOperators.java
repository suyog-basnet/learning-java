import java.util.Scanner;
public class Ch20LogicalOperators {
   public static void main(String[] args) {

        // && = AND
        // || = OR
        // !  = NOT

        double temp = 35;
        boolean isSunny = true;
        
        if(temp <= 30 && temp >= 0 && isSunny){
            System.out.println("The weather is GOOD 😀");
            System.out.println("It is SUNNY outside 🌞");
        }
        else if(temp <= 30 && temp >= 0 && !isSunny){
            System.out.println("The weather is GOOD 😀");
            System.out.println("It is CLOUDY outside ☁️");
        }
        else if(temp > 30 || temp < 0){
            System.out.println("The weather is BAD 😩");
        }

        Scanner scanner = new Scanner(System.in);
        String username;
        System.out.print("Enter username: ");
        username = scanner.nextLine();
        if (username.length() <4 || username.length() > 12){
            System.out.println("Username must be between 4-12 characters");
        }
        else if(username.contains("_") || username.contains(" ")){
            System.out.println("Username must not contain underscores or spaces");
        }
        else{
            System.out.println("Welcome " + username);
        }


        scanner.close();

    }
}
