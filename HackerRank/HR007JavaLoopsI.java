import java.util.Scanner;
public class HR007JavaLoopsI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ener a number");
        int n = scanner.nextInt();

        for (int i = 1; i <= 10; i++){
            System.out.printf("%d x %d = %d\n", n, i, n*i);
        }

        scanner.close();

    }
}
