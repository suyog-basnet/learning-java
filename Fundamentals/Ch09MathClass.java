import java.util.Scanner;
public class Ch09MathClass {
    public static void main(String[] args) {

        // Math basic constants and methods
        System.out.println(Math.PI);
        System.out.println(Math.E);

        double result;

        result = Math.pow(2, 3);

        result = Math.abs(-5);

        result = Math.sqrt(25);

        result = Math.round(3.14);

        result = Math.ceil(3.14);
        result = Math.floor(3.99);

        result = Math.max(3, 5);
        result = Math.min(3, 5);


        System.out.println(result);

        Scanner scanner = new Scanner(System.in);

        // Hypotenuse calculation
        double a, b, c;
        System.out.print("Enter side a: ");
        a = scanner.nextDouble();
        System.out.print("Enter side b: ");
        b = scanner.nextDouble();
        c= Math.sqrt(Math.pow(a,2)+ Math.pow(b,2));
        System.out.println("Hypotenuse c: " + c);

        // Sphere circumference area and volume calculation
        double r, area, volume, circumference;
        System.out.print("Enter raidus of sphere: ");
        r = scanner.nextDouble();
        area = 4 * Math.PI * Math.pow(r,2);
        volume = (4.0/3.0) * Math.PI * Math.pow(r,3);
        circumference = 2 * Math.PI * r;
        System.out.println("Area: " + area);
        System.out.println("Volume: " + volume);
        System.out.println("Circumference: " + circumference);
        scanner.close();
    }
}
