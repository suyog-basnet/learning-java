import java.util.Scanner;
public class Ch19CalculatorProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double a, b, result = 0;
        char operator;
        System.out.print("Enter first number: ");
        a = scanner.nextDouble();

        System.out.print("Select operation (+, -, *, /, ^): ");
        operator = scanner.next().charAt(0);

        System.out.print("Enter second number: ");
        b = scanner.nextDouble();

        boolean validOperation = true;

        switch (operator) {
            case '+' -> result = a + b;
            case '-' -> result = a - b;
            case '*' -> result = a * b;
            case '^' -> result = Math.pow(a, b);
            case '/' -> {
                if (b != 0) {
                    result = a / b;
                } else {
                    System.out.println("Error: Division by zero");
                    validOperation = false;
                }
            }
            default -> {
                System.out.println("Error: Invalid operator");
                validOperation = false;
            }
        }
        if (validOperation) {
            System.out.println("Result: " + result);
        }
        scanner.close();
    }
}
