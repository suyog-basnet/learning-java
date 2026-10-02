
public class Ch16TernaryOperator {
    public static void main(String[] args) {
        int score = 70;
        String result = (score >= 60) ? "Pass" : "Fail";
        System.out.println("Result: " + result);

        int number = 7;
        String evenOrOdd = (number % 2) == 0 ? "Even" : "Odd";
        System.out.printf("%d is %s number\n", number, evenOrOdd);

        int hours = 3;

        String timeOfDay = (hours >= 12) ? "PM": "AM";
        System.out.printf("It is %s\n", timeOfDay);

        int income = 40000;
        double taxRate = (income >= 40000) ? 0.25: 0.15 ;
        System.out.printf("Tax rate: %.2f\n", taxRate);

    }
}
