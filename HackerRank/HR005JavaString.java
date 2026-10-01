import java.util.Scanner;

public class HR005JavaString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String A = scanner.nextLine();
        String B = scanner.nextLine();

        System.out.println(A.length() + B.length());
        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
        String capitalizedA = A.substring(0, 1).toUpperCase();
        String capitalizedB = B.substring(0, 1).toUpperCase();
        System.out.printf("%s%s %s%s \n", capitalizedA, A.substring(1), capitalizedB, B.substring(1));

        scanner.close();

    }
}
