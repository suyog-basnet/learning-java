import java.util.Scanner;

public class HR031JavaEndOfFile {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter lines of text (Ctrl+D to indicate EOF):");

        int i = 1;

        while (scanner.hasNextLine()) {

            String s = scanner.nextLine();

            System.out.println(i + " " + s);

            i++;
        }

        scanner.close();
    }
}
