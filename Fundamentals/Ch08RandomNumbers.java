import java.util.Random;
public class Ch08RandomNumbers {
    public static void main(String[] args) {
        Random random = new Random();
        int number;
        double number2;
        boolean isHeads;

        number = random.nextInt(1,7);
        number2 = random.nextDouble(1,7);
        isHeads = random.nextBoolean();
        System.out.println("Random number: " + number);
        System.out.println("Random double: " + number2);
        System.out.println("Random boolean: " + isHeads);

        if (isHeads) {
            System.out.println("It's heads!");
        } else {
            System.out.println("It's tails!");
        }
        
    }
}
    