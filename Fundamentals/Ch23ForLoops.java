import java.util.Scanner;
public class Ch23ForLoops {
    public static void main(String[] args) throws InterruptedException{
        // for( int i = 0 ; i < 10 ; i++){
        //     System.out.printf("%d\n",i);
        // }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter how many times you want to loop: ");
        int max = scanner.nextInt();
        for(int i = 0; i < max; i++ ){
            System.out.printf("%d\n",i);
        }

        System.out.print("How many seconds to start countdown from?: ");
        int start = scanner.nextInt();
        for (int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Hello");
        scanner.close();

    }
}
