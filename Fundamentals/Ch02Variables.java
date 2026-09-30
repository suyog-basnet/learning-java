public class Ch02Variables {
    public static void main(String[] args) {
            int age;
            age = 25;

            int year = 2025;
            int quantity = 1;

            double price = 19.99;
            double temperature = -12.5;

            char grade = 'A';
            char symbol = '#';
            char currency = '$';

            boolean isStudent = true;
            boolean forSale = true;
            boolean isRaining = false;

            System.out.println("The year is " + year);
            System.out.println(age);
            System.out.println("Quantity: " + quantity);

            System.out.println("The price is:" + currency + price);
            System.out.println("Temperature: " + temperature);

            System.out.println("Grade: " + grade);
            System.out.println("Symbol: " + symbol);

            System.out.println("For sale: " + forSale);
            System.out.println("Is it raining? " + isRaining);

            if(isStudent) {
                System.out.println("You are a student.");
            } else {
                System.out.println("You are not a student.");
            }
            
            String name = "SlayeR";

            String car = "Bentley";
            String color = "Black";

            System.out.println("Name: " + name);

            System.out.println("Your choice is " + color + " " + year + " " + car);

            if(forSale){
                System.out.println("The " + car + " is for sale.");
            } else {
                System.out.println("The " + car + " is not for sale.");
            }
    }
}

