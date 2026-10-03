import java.util.Scanner;
import java.util.InputMismatchException;

public class Ch57ExceptionHandling {
    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            int n = scanner.nextInt();
            System.out.println(n);

        }
        catch(InputMismatchException e){
            System.out.println("That wasn't a number!");
        }
       catch (ArithmeticException e) {
            System.out.println("YOU CAN'T DIVIDE BY ZERO!");
        } 
        catch (Exception e) {
            // SAFETY NET
            System.out.println("Something went wrong");
        }
        finally{
            System.out.println("This always executes");
        }
    }
}
