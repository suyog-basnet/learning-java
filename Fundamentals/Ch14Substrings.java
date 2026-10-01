import java.util.Scanner;
public class Ch14Substrings {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your email address: ");
        String email = scanner.nextLine();

        if (email.contains("@")) {
            // String username = email.substring(0, 6); // hard coded index not flexible
            // String domain = email.substring(7);
            String username = email.substring(0, email.indexOf("@"));
            String domain = email.substring(email.indexOf("@") + 1);
            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
        } else {
            System.out.println("Invalid email address! Email must contain '@' character.");
        }


        scanner.close();

    }
}
