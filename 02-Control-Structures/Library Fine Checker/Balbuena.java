import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int overdue = input.nextInt();
        
        double ratePerDay = 0.00;
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        double fine = overdue * ratePerDay;
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", overdue);
        System.out.printf("Fine: P%.2f%n", fine);
        if (fine >= 100) {
            System.out.printf("Borrowing: Suspended %n");
        } else {
            System.out.printf("Borrowing: Allowed %n");
        } 
    }
}