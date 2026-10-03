import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Ch56ArrayLists {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Coconut");

        // fruits.remove(1);
        // fruits.set(0, "Pineapple");

        Collections.sort(fruits);

        // System.out.println(fruits.get(1));

        for(String fruit: fruits){
            System.out.println(fruit);
        }

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the no of foods you wood like: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= n; i++){
            System.out.print("Enter food #: " + i + ": ");
            String food = scanner.nextLine();
            foods.add(food);
        }
        System.out.println(foods);

        scanner.close();

    }
}
