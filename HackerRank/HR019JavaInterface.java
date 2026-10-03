import java.util.Scanner;

public class HR019JavaInterface {

    interface AdvancedArithmetic {
        int divisor_sum(int n);
    }

    static class MyCalculator implements AdvancedArithmetic {

        @Override
        public int divisor_sum(int n) {

            int sum = n;

            for (int i = 1; i < n; i++) {
                if (n % i == 0) {
                    sum += i;
                }
            }

            return sum;
        }
    }

    public static void main(String[] args) {

        MyCalculator myCalculator = new MyCalculator();

        System.out.print("I implemented: ");

        ImplementedInterfaceNames(myCalculator);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scanner.nextInt();

        System.out.println("Sum of divisors: " + myCalculator.divisor_sum(n));

        scanner.close();
    }

    static void ImplementedInterfaceNames(Object o) {

        Class[] theInterfaces = o.getClass().getInterfaces();

        for (int i = 0; i < theInterfaces.length; i++) {
            String interfaceName = theInterfaces[i].getName();
            System.out.println(interfaceName);
        }
    }
}