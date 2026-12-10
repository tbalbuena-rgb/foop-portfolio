import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        final double BOAT_FARE = 30.00;
        final double ENTRANCE_FEE = 150.00;
        final double COTTAGE_FEE = 1500.00;
        
        //System.out.println("Enter your name: ");
        String name = input.nextLine();
        
        //System.out.println("Enter number of people: ");
        int people = input.nextInt();
        input.nextLine();
        
        //System.out.printLn("Enter the total travel time in minutes: ");
        int travelTime = input.nextInt();
        input.nextLine();
        
        //System.out.printLn("Enter the budget per person: ");
        int budget = input.nextInt();
        input.nextLine();
        
        double boatCost = BOAT_FARE * people * 2;
        double entranceCost = ENTRANCE_FEE * people;
        double cottageCost = COTTAGE_FEE;
        
        double totalCost = boatCost + entranceCost + cottageCost;
        double perPerson = totalCost / people;
        
        int travelHours = travelTime / 60;
        int travelMinutes = travelTime % 60;
        
        boolean withinBudget = perPerson <= budget;
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + name);
        System.out.println("Group Size: " + people);
        
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatCost);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", entranceCost);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottageCost);
        System.out.printf("%-14s%12.2f%n", "Total", totalCost);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        
        System.out.println("Travel Time: " + travelHours + " hr " + travelMinutes + " min ");
        System.out.printf("Within Budget: %b%n", withinBudget);
        input.close();
    }
}