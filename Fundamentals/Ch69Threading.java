import java.util.Scanner;

public class Ch69Threading {
    static class MyRunnable implements Runnable{
        @Override 
        public void run(){
            for(int i = 1; i <= 10; i++){

                try{
                    Thread.sleep(1000);
                }
                catch(InterruptedException e){
                    System.out.println("Thread was interrupted");
                }

                if(i == 10){
                    System.out.println("Time's up!");
                    System.exit(0);
                }
            }
        }
    }
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MyRunnable runnable = new MyRunnable();
        Thread thread = new Thread(runnable);
        thread.setDaemon(true);
        thread.start();

        System.out.println("You have 10 seconds to enter your name");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);

        scanner.close();
    }
}
