
import java.util.Scanner;
public class Ch32UserInputIntoArray {
    public static void main(String[] args) {

        String[] foods;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the no of food you want: ");
        int size = scanner.nextInt();
        scanner.nextLine();
        
        foods = new String[size];
        for (int i = 0; i < foods.length; i++){
            System.out.print("Enter a food: ");
            foods[i] = scanner.nextLine();
        }

        for(String food: foods){
        System.out.println(food);
        }

        scanner.close();
        
    }
}
