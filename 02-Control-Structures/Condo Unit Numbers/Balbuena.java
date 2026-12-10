import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int firstFloor = input.nextInt();
        int lastFloor = input.nextInt();
        int unitsPerFloor = input.nextInt();
        
        int totalUnits = 0;
        for (int floor = firstFloor; floor <= lastFloor; floor++) {
            if (floor == 13) {
                continue; //skip floor 13
            }
            System.out.print("Floor " + floor + ":");
            for (int unit = 1; unit <= unitsPerFloor; unit++) {
                System.out.print(" " + (floor * 100 + unit));
                totalUnits++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalUnits);
        input.close();
    }
}