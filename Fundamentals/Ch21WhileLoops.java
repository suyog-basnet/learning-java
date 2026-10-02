import java.util.Scanner;
public class Ch21WhileLoops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String name = "a";
        while (name.isEmpty()) {
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
        }
        System.out.println("Hello " + name);

        String response = "";

        while(!response.equals("Q")){
            System.out.print("Enter a command (type Q to quit): ");
            response = scanner.nextLine().toUpperCase();
            if(response.equals("Q")){
                System.out.println("Quitting...");
            }
            else{
                System.out.println("You entered: " + response);
            }
        }

        int number = 0;
        do {
            System.out.print("Enter a number between 1 and 10: ");
            number = scanner.nextInt();
        }while(number < 1 || number > 10);

        System.out.println("You picked: " + number);
        
        scanner.close();

    }
}
