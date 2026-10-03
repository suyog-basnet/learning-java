import java.util.Scanner;
import java.util.Random;
public class Ch38SlotMachine {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Declare Variables
    double balance = 100, bet, payout = 0;
    String playAgain;
    String[] row;
    
    // Display welcome message

        System.out.println("*************************");
        System.out.println("  Welcome to Java Slots  ");
        System.out.println("Symbols: 🍒 🍉 🍋 🔔 ⭐ ");
        System.out.println("*************************");

    // play if balance > 0
        while(balance > 0){

    // enter bet amount
        System.out.println("Current balance: $" + balance);
        System.out.print("Place your bet amount: ");
        bet = scanner.nextInt();
        scanner.nextLine();

    // verify if bet>balance
        if (bet > balance){
            System.out.println("INSUFFICIENT FUNDS");
            continue;
        }
    // verify if bet > 0
        else if(bet <= 0){
            System.out.println("Bet must be greater than 0");
            continue;
        }
        else{
        // subtrack bet from balance
            balance -= bet;
        }
    System.out.println("Spinning...");
        //spin row
            row = spinRow();
        // print row
            printRow(row);
        // get payout
            payout = getPayout(row, bet);
            if(payout > 0){
                System.out.println("You won $" + payout);
                balance += payout;
            }
            else{
                System.out.println("Sorry you lost this round");
            }




    // ask to play again
            System.out.print("Do you want to play again? (Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();
        if(!playAgain.equals("Y")){
                break;
            }
        }

        System.out.println("GAME OVER! Your final balance is $" + balance);
    scanner.close();

    }


    static String[] spinRow(){
        String[] symbols = {"🍒", "🍉", "🍋", "🔔", "⭐"};
        String[] row = new String[3];
        Random random = new Random();
        for(int i = 0; i < 3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }

    static void printRow(String[] row){
            System.out.println("**************");
            System.out.println(" " + String.join(" | ", row));
            System.out.println("**************");
        }

    static double getPayout(String[] row, double bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐" -> bet * 20;
                default -> 0;
            };
        }

        else if(row[0].equals(row[1]) || row[1].equals(row[2])){
            return switch(row[1]){
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐" -> bet * 10;
                default -> 0;
                };
            }
            return 0;
    }
}
