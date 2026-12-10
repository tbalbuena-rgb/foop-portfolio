import java.util.Scanner;

public class Balbuena{
    public static void main(String[] args){
        Scanner input = new Scanner (System.in);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        String name = input.nextLine();
        final double weight = input.nextDouble();
        final double height = input.nextDouble();
        double heightInMeters = height / 100;
        double bmi = weight / (heightInMeters * heightInMeters);
        boolean normal = bmi >= LOWEST_NORMAL && bmi < OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", heightInMeters);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b", normal);
    }
}