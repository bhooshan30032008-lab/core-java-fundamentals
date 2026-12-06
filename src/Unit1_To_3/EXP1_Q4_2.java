
package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q4_2 {
public static void main(String[] bho) { // without using temp variable 
    Scanner sc = new Scanner(System.in);
    System.out.println("Give The Valur Of the A: ");
    int A=sc.nextInt();
    System.out.println("Give The Valur Of the B: ");
    int B=sc.nextInt();

    A=A+B;
    B=A-B;
    A=A-B;

    System.out.println("Swapping Happened");

    System.out.println("After Swapping The Value Of A is: "+A);
    System.out.println("After Swapping The Value Of B is: "+B);

}
}
