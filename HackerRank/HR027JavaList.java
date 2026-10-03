import java.util.ArrayList;
import java.util.Scanner;

public class HR027JavaList {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = in.nextInt();

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(in.nextInt());
        }

        System.out.print("Enter number of queries: ");
        int q = in.nextInt();

        for (int i = 0; i < q; i++) {

            String s = in.next().toLowerCase();

            if (s.equals("insert")) {

                int index = in.nextInt();
                int value = in.nextInt();

                list.add(index, value);

            } else if (s.equals("delete")) {

                int index = in.nextInt();

                list.remove(index);
            }
        }

        System.out.print("Final list: ");

        for (int num : list) {
            System.out.printf("%d ", num);
        }

        in.close();
    }
}