public class Ch10Printf {
    public static void main(String[] args) {
        String name = "Patrick";
        char firstLetter = 'P';
        int age = 30;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Name: %s\n", name);
        System.out.printf("First Letter: %c\n", firstLetter);
        System.out.printf("Age: %d\n", age);
        System.out.printf("Height: %.2f\n", height);
        System.out.printf("Employed: %b\n", isEmployed);
        System.out.printf("%s is %d years old, %.2f inches tall, and employment status is %b.\n", name, age, height, isEmployed);
        System.out.printf("\n");

        double price1 = 9.99;
        double price2 = -19.99;
        double price3 = 99.99;

        System.out.printf("% .1f\n", price1);
        System.out.printf("% .1f\n", price2);
        System.out.printf("% .1f\n", price3);
        System.out.printf("\n");

        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        System.out.printf("%-4d\n", id1);
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);
        System.out.printf("%-4d\n", id4);
    }
}
