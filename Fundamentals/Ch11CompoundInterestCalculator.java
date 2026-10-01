import java.util.Scanner;
public class Ch11CompoundInterestCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double principal, rate, amount;
        int compoundingsPerYear, years;

        System.out.print("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the annual interest rate (in %): ");
        rate = scanner.nextDouble();
        // Convert annual interest rate from percentage to decimal
        rate = rate / 100;

        System.out.print("Enter the time in years: ");
        years = scanner.nextInt();

        System.out.print("Enter the number of times interest is compounded per year: ");
        compoundingsPerYear = scanner.nextInt();
        
        // Calculate the compound interest using the formula
        amount = principal * (Math.pow((1 + rate/compoundingsPerYear), (compoundingsPerYear*years)));

        System.out.printf("The amount after %d years is: $%.2f%n", years, amount);


        scanner.close();

    }
}
