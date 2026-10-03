import java.util.Scanner;
import java.util.Arrays;
public class HR016JavaSubarray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the no of arrays you want to enter: ");
        int n = scanner.nextInt();
        int[] a = new int[n];
        System.out.printf("Enter %d elements of array:\n",n);

        for(int i = 0; i < n; i++){
            a[i] = scanner.nextInt();
        }

int count = 0;

    for (int i = 0; i < n; i++) {
        for (int j = i + 1; j <= n; j++) {
            count += add(Arrays.copyOfRange(a, i, j));
        }
    }
    System.out.println(count);
        scanner.close();

    }
    public static int add(int... numbers){

        int sum = 0;
        for (int number: numbers){
            sum += number;
        }
        if(sum < 0){
            return 1;
        }
            return 0;
    }
}
