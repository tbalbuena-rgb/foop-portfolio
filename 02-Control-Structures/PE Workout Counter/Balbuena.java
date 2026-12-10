import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Exercise name
        String nameOfExercise = input.nextLine();
        //Number of sets;
        int sets = input.nextInt();
        //Number of Reps;
        int reps = input.nextInt();
        
        int totalReps = 0;
        
        System.out.println("Exercise: " + nameOfExercise);
        
        for (int set = 1; set <= sets; set++) {
            System.out.print("Set "+ set + ":");
            for (int rep = 1; rep <= reps; rep++) {
                System.out.printf(rep + " ");
                totalReps++;
            }
            System.out.println();
        }
        
        System.out.println("Total Reps: " + totalReps);
    }
}