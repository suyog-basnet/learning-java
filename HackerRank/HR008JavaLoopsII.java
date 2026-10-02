import java.util.Scanner;

public class HR008JavaLoopsII {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of queries: ");
        int q = scanner.nextInt();

        for (int i = 0; i < q; i++) {

            System.out.print("Enter a, b, and n for query " + (i + 1) + ": ");
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int n = scanner.nextInt();

            System.out.print("Series: ");

            for (int j = 0; j < n; j++) {
                a = a + (1 << j) * b;
                System.out.print(a + " ");
            }

            System.out.println();
        }

        scanner.close();
    }
}