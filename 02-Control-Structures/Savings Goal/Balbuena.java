import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String itemName = input.nextLine();
        double itemPrice = input.nextDouble();
        double weeklySavings = input.nextDouble();
        double total = 0;
        
        int weeksNeeded = (int) (itemPrice / weeklySavings);
        
        if (weeksNeeded * weeklySavings < itemPrice) {
            weeksNeeded++;
        }
        int week;
        
        for (week = 1; week <= weeksNeeded; week++) {
            total += weeklySavings;
            System.out.printf("Week %d: P%.2f%n", week, total);
        }
        double extraMoney = total - itemPrice;
        
        System.out.printf("Item: %s%n", itemName);
        System.out.printf("Weeks Needed: %d%n", weeksNeeded);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
    }
}