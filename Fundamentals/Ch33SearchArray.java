import java.util.Scanner;
public class Ch33SearchArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // int[] numbers = {1, 9, 2, 8, 3, 4};
        // int target = 6;
        boolean isFound = false;
        String[] fruits = {"apple", "orange", "banana", "coconut"};
        System.out.print("Enter a fruit to search for: ");
        String targetFruit = scanner.nextLine();

        // for ( int i = 0; i < numbers.length; i++){
        //     if (target == numbers[i]){
        //         System.out.println("Element found at index: " + i);
        //         isFound = true;
        //         break;
        //     }
        // }


        for ( int i = 0; i < fruits.length; i++){
            if (fruits[i].equals(targetFruit)){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        if (!isFound){
            System.out.println("Element not found in the array");

        }
        scanner.close();
        
    }
}
