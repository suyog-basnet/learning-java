import java.util.Scanner;
public class HR010JavaSubstringComparison {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = scanner.next();
        System.out.print("Enter the length of the substrings to find: ");
        int k = scanner.nextInt();

        String smallest = s.substring(0, k);
        String largest = s.substring(0, k);
        String current;

        for (int i = 0; i <= s.length() - k; i++){
            current = s.substring(i, i + k);
            if (current.compareTo(smallest) < 0){
                smallest = current;
            }
            if (current.compareTo(largest) > 0){
                largest = current;
            }            
        }
        System.out.println(smallest);
        System.out.println(largest);       
        scanner.close();

    }
}
