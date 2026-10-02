import java.util.Scanner;
public class HR012Java1DArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of array: ");
        int n = scanner.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " array elements:");
        for (int i = 0; i < n; i++){
            a[i]= scanner.nextInt();
        }

        System.out.println("Array elements:");
        for (int i = 0; i < n; i++){
            System.out.println(a[i]);
        }
        scanner.close();

    }
}
