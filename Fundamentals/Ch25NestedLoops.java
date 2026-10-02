import java.util.Scanner;
public class Ch25NestedLoops {
    public static void main(String[] args) {
        // for (int i = 1; i<= 3; i++){
        //     for (int j = 1; j <= 9; j++){
        //         System.out.print(j+ " ");
        //     }
        //     System.out.print("\n");
        // }
        Scanner scanner = new Scanner(System.in);
        int rows, cols;
        char symbol;

        System.out.print("Enter the no of rows: ");
        rows = scanner.nextInt();

        System.out.print("Enter the no of columns: ");
        cols = scanner.nextInt();

        System.out.print("Enter the symbol to use: ");
        symbol = scanner.next().charAt(0);

        for (int i = 0; i < rows; i++){
            for (int j = 0; j < cols; j++){
                System.out.print(symbol);
            }
            System.out.print("\n");

        }
        scanner.close();

    }
}
