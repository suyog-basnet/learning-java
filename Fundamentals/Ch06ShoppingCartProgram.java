import java.util.Scanner;

public class Ch06ShoppingCartProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalCost = 0.0;
        String itemName;
        int quantity;
        char currencySymbol = '$';
        double price;

        System.out.print("Enter the name of the item: ");
        itemName = scanner.nextLine();

        System.out.print("Enter the quantity of the item: ");
        quantity = scanner.nextInt();

        System.out.print("Enter the price of the item: ");
        price = scanner.nextDouble();

        totalCost = quantity * price;

        System.out.println("\nYou have bought " + quantity + " " + itemName + "(s).");
        System.out.println("The total cost of " + quantity + " " + itemName + " is: " + currencySymbol + totalCost);


        scanner.close();

    }
}
