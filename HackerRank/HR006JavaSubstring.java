import java.util.Scanner;
public class HR006JavaSubstring {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String S = scanner.nextLine();
        int start = scanner.nextInt();
        int end = scanner.nextInt();
        
        String subString = S.substring(start, end);

        System.out.println(subString);
    
        scanner.close();

    }
}

