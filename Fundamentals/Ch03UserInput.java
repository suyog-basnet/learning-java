import java.util.Scanner;

public class Ch03UserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();


        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble();

        System.out.println("Are you a student? (true/ false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Hello, " + name + "!");

        System.out.println("Your GPA is " + gpa);

        if (isStudent) {
            System.out.println("You are a student.");
        } else {
            System.out.println("You are not a student.");
        }

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume the newline character left by nextInt()
        System.out.print("Enter your favorite color: ");
        String color = scanner.nextLine();

        System.out.println("You are " + age + " years old.");
        System.out.println("Your favorite color is " + color + ".");
        
        double width = 0.0;
        double height = 0.0;
        double area = 0;

        System.out.print("Enter the width of the rectangle: ");
        width = scanner.nextDouble();
        System.out.print("Enter the height of the rectangle: ");
        height = scanner.nextDouble();

        area = width * height;
        System.out.println("The area of the rectangle is: " + area + "cm²");

        scanner.close();
        
    }
}
