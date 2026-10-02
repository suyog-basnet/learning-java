import java.util.Scanner;
public class HR009JavaStringReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String string = scanner.next().toLowerCase();
        String reversed = "";

        for(int i = string.length() - 1; i >= 0; i-- ){
            reversed += string.charAt(i);
        }

        if (string.equals(reversed)){
            System.out.print("Yes\n");
        }
        else{
            System.out.print("No\n");

        }
        scanner.close();

    }
}
