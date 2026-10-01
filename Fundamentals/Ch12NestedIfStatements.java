public class Ch12NestedIfStatements {
    public static void main(String[] args) {
        boolean isStudent = true;
        boolean isSenior = true;

        double price = 9.99;

        if(isStudent){
            if(isSenior){
                System.out.println("You get a student discount of 10% and a senior discount of 20%");
                price *= 0.9 * 0.8;
            }
            else{
                System.out.println("You get a student discount of 10%");
                price *= 0.9;
            }

        }
        else{
            if(isSenior){
                System.out.println("You get a senior discount of 20%");
                price *= 0.8;
            }
            else{
                System.out.println("You do not get any discounts");
                price *= 1.0;
            }
        }

        System.out.printf("The price of a ticket is $%.2f\n", price);
    }
}
