import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int grade1 = input.nextInt();
        int grade2 = input.nextInt();
        int grade3 = input.nextInt();
        int grade4 = input.nextInt();
        String remarks = "";
        String honor = "";
        
        double average = (double) (grade1 + grade2 + grade3 + grade4) / 4.0;
        
        String desc;
        if (average >= 90) {
            desc = "Outstanding";
        } else if (average >= 85) {
            desc = "Very Satisfactory";
        } else if (average >= 80) {
            desc = "Satisfactory";
        } else if (average >= 75) {
            desc = "Fairly Satisfactory";
        } else {
            desc = "Did Not Meet Expectations";
        }
        
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        if (average >= 98) {
            honor = "With Highest Honors";
        } else if (average >= 95) {
            honor = "With High Honors";
        } else if (average >= 90) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Descriptor: " + desc);
        System.out.println("Remarks: " + remarks);
        System.out.println("Honor: " + honor);
    }
}