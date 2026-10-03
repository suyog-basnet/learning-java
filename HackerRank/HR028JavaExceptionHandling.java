import java.util.Scanner;
import java.util.InputMismatchException;

public class HR028JavaExceptionHandling {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter x and y: ");

        try {
            int x = in.nextInt();
            int y = in.nextInt();

            int result = x / y;

            System.out.println("Result: " + result);

        } catch (InputMismatchException e) {
            System.out.println(e.getClass().getName());

        } catch (ArithmeticException e) {
            System.out.println(e);
        }
        catch(Exception e){
            System.out.println(e);
        }
        in.close();
    }
}