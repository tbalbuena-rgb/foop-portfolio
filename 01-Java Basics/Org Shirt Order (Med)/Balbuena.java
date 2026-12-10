import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        final double PRICE = 285.00;
        final int PACK_SIZE = 5;
        
        //System.out.println("Enter the number of shirts: ");
        int shirts = sc.nextInt();
        sc.nextLine();
        
        //System.out.println("Enter buyer's full name: ");
        String name = sc.nextLine();
        
        //System.out.println("Enter shirt size: ");
        String size = sc.nextLine();
        
        //System.out.println("Enter amount paid: ");
        double paid = sc.nextDouble();
        
        int fullPacks = shirts / PACK_SIZE;
        int looseShirts = shirts % PACK_SIZE;
        
        double totalCost = shirts * PRICE;
        double balance = totalCost - paid;
        
        int percentPaid = (int) (paid / totalCost * 100);
        boolean fullyPaid = paid >= totalCost;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size.charAt(0));
        System.out.printf("Shirts: %d%n", shirts);
        System.out.printf("Packs of 5: %d%n", fullPacks);
        System.out.printf("Loose Shirts: %d%n", looseShirts);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Amount Paid: P%.2f%n", paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percentPaid);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}