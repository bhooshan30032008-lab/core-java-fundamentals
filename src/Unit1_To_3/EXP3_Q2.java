package Unit1_To_3;
import java.util.Scanner;
public class EXP3_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] attendance = new int[7];
        int presentcount = 0;

        for(int i=0; i<7; i++) {
            System.out.println("Enter The Attendence For Day " + (i+1) + ":");
            attendance[i] = sc.nextInt();
        }
        for(int i=0; i<7; i++) {
            if(attendance[i] == 1) {
                presentcount++;
            }
        }
        System.out.println("Present Count: " + presentcount);
        double percentage = ((double) presentcount /7) *100;

        if(percentage >= 75) {
            System.out.println("Eligible For Exam");
        } else {
            System.out.println("Not Eligible");
        }

}
}
