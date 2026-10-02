import java.util.Scanner;
import java.util.Arrays;
public class HR011JavaVarargs {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[6];
        for (int i = 0; i < numbers.length; i++){
            System.out.print("Enter a number: ");
            numbers[i] = scanner.nextInt();
        }

        for(int i = 1; i < numbers.length; i++){
            add(Arrays.copyOf(numbers, i + 1));
        }

        scanner.close();
    }

   static void add(int... numbers) {
    int sum = 0;

    for (int i = 0; i < numbers.length; i++) {
        sum += numbers[i];

        if (i < numbers.length - 1) {
            System.out.print(numbers[i] + " + ");
        } else {
            System.out.print(numbers[i] + " = ");
        }
    }

    System.out.println(sum);
}
}
