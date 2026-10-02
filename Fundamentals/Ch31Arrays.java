import java.util.Arrays;
public class Ch31Arrays {
    public static void main(String[] args) {
        String[] fruits = {"apple", "orange", "banana"};
        // fruits[0] = "pineapple";
        // int numOfFruits = fruits.length;

        // System.out.println(numOfFruits);
        // System.out.println(fruits[0]);

        // for (int i = 0; i < fruits.length; i++){
        //     System.out.print(fruits[i]+" ");
        // }

        // Arrays.sort(fruits);
        Arrays.fill(fruits, "pineapple");

        // Enhanced for loop or for each loop
        for (String fruit: fruits){
            System.out.print(fruit+" ");
        }

    }
}
