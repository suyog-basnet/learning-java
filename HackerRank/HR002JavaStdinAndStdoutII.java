import java.util.Scanner;
public class HR002JavaStdinAndStdoutII {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        double b = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline character left by nextDouble()
        String c = scanner.nextLine();
        System.out.println("String: " + c);
        System.out.println("Double: " + b);
        System.out.println("Int: " + a);

        scanner.close();

    }
}
