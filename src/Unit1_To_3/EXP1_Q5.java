package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q5 {
public static void main(String[] bho) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the Value of A:");
    int  A = sc.nextInt();
    System.out.println("Enter the Value of B:");
    int  B = sc.nextInt();  
     System.out.println("Enter the Value of C:");
     int  C = sc.nextInt();

     if (A>B && A>C)
     {
        System.out.println("A is the Greatest Number");
     }
     else if (B>A && B>C)
     {
        System.out.println("B is the Greatest Number");
     }
     else
     {
        System.out.println("C is the Greatest Number");
     }
}
}
