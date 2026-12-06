package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q3 {
public static void main(String[] bho) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Length of Rectangler Ground: ");
    int length= sc.nextInt();
    System.out.println("Enter The Breath Of The Rectangler Ground: ");
    int breath= sc.nextInt();
    int area= length*breath;
    System.out.println("The Area of the Rectangular Ground is: "+area);
}
}
