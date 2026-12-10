public class Balbuena{
    public static void main(String[] args){
        int totalSeconds = 4000;
        
        int quiz1 = 85;
        int quiz2 = 90;
        int quiz3 = 78;
        
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int remainingSeconds = totalSeconds % 60;
        
        double average = (double) (quiz1 + quiz2+ quiz3) / 3;
        
        boolean isEven = totalSeconds % 2 == 0;
        
        System.out.println("4000 seconds = " + hours + " hr "
        + minutes + " min " + remainingSeconds + " sec");
                
        System.out.println("Average of 85, 90, 78 =" + average);
        
        System.out.println("Is 4000 even? " + isEven);
    }
}