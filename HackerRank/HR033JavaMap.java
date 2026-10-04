import java.util.HashMap;
import java.util.Scanner;

public class HR033JavaMap {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HashMap<String, Integer> map = new HashMap<>();

        System.out.print("Enter number of phone book entries: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            System.out.print("Enter phone number: ");
            int phone = scanner.nextInt();
            scanner.nextLine();
            map.put(name, phone);
        }

        System.out.println("Enter names to search (Ctrl+D to stop):");

        while (scanner.hasNextLine()) {

            String s = scanner.nextLine();
            if (map.containsKey(s)){
                System.out.println(s + "=" + map.get(s));
            }
            else{
                System.out.println("Not found");
            }
        }

        scanner.close();
    }
}
