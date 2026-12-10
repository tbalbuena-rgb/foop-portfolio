import java.util.Scanner;

public class Balbuena{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double PASSING = 75.00;
        final double WW = 0.20;
        final double PT = 0.50;
        final double EX = 0.30;
        
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
        System.out.print("Performance Task: ");
        double pt = input.nextDouble();
        
        double GradebeforeExam = ww * WW + pt * PT;
        double ExamscoreNeeded = (PASSING - GradebeforeExam) / EX;
        double HighestpossibleGrade = GradebeforeExam + 100 * EX;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", GradebeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", ExamscoreNeeded);
        System.out.printf("Highest Possible Grade: %.2f", HighestpossibleGrade);
    }
}