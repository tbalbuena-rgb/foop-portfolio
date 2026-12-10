import java.util.Scanner;

public class Balbuena {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); 
        int count = input.nextInt();
        int[] grades = new int[count];
        int pass = 0;
        int fail = 0;
        for(int i = 0; i < count; i++){
            grades[i] = input.nextInt();
            if (grades[i] >= 75) {
                pass++;
            } else if (grades[i] < 75) {
                fail++;
            }
        } 
        System.out.printf("Results: %n");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d%n", fail);
    }
}