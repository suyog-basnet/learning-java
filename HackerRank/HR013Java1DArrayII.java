import java.util.Scanner;

public class HR013Java1DArrayII {

    public static boolean canWin(int leap, int[] game) {
        return canWinFrom(0, leap, game);
    }

    static boolean canWinFrom(int curr, int leap, int[] game) {

        // We have moved beyond the end of the array
        if (curr >= game.length) {
            return true;
        }

        // We moved before the beginning or reached a blocked/visited cell
        if (curr < 0 || game[curr] == 1) {
            return false;
        }

        // Mark this position as visited
        game[curr] = 1;

        // Try backward, forward, and leap
        return canWinFrom(curr - 1, leap, game)
                || canWinFrom(curr + 1, leap, game)
                || canWinFrom(curr + leap, leap, game);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of queries: ");
        int q = scanner.nextInt();

        while (q-- > 0) {

            System.out.print("Enter the length of the array: ");
            int n = scanner.nextInt();

            System.out.print("Enter the leap value: ");
            int leap = scanner.nextInt();

            int[] game = new int[n];

            System.out.println("Enter " + n + " array elements (0 or 1):");

            for (int i = 0; i < n; i++) {
                game[i] = scanner.nextInt();
            }

            boolean result = canWin(leap, game);

            System.out.println("Can win: " + result);
            System.out.println();
        }

        scanner.close();
    }
}