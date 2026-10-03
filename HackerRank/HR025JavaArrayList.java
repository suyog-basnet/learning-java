import java.util.Scanner;
import java.util.ArrayList;

public class HR025JavaArrayList {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of lines: ");
        int n = scanner.nextInt();

        ArrayList<ArrayList<Integer>> nums = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            int d = scanner.nextInt();

            ArrayList<Integer> line = new ArrayList<>();

            for (int j = 0; j < d; j++) {
                int a = scanner.nextInt();
                line.add(a);
            }

            nums.add(line);
        }

        System.out.print("Enter number of queries: ");
        int q = scanner.nextInt();

        for (int i = 0; i < q; i++) {

            int x = scanner.nextInt();
            int y = scanner.nextInt();

            if (x <= nums.size() && y <= nums.get(x - 1).size()) {
                System.out.println(nums.get(x - 1).get(y - 1));
            } else {
                System.out.println("ERROR!");
            }
        }

        scanner.close();
    }
}