import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double balance = input.nextDouble();
        double amount;
        boolean running = true;
        do {
        int menuChoice = input.nextInt();
        switch (menuChoice) {
                case 1:
                    amount = input.nextDouble();
                    balance = amount + balance;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
                    break;
                case 2:
                    amount = input.nextDouble();
                    if (balance >= amount) {
                        balance = balance - amount;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", amount, balance);
                    } else {
                        System.out.printf("Payment declined. Not enough balance. %n");
                    } 
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.printf("Thank you! %n");
                    running = false;
                    break;
                    default:
                    System.out.printf("Invalid choice. %n");
            }
        }
        while (running == true);
        System.out.printf("Final Balance: P%.2f%n", balance);
    }
}