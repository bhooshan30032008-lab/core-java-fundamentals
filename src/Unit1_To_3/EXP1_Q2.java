package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q2 {
public static void main(String[] bho) {
     Scanner sc = new Scanner(System.in);
     
     System.out.print("Enter Product1 Price in Rupees: ");
     int Product1_Price=sc.nextInt();

     System.out.print("Enter Product2 Price in Rupees: ");
        int Product2_Price=sc.nextInt();

     int add=Product1_Price+Product2_Price;
     System.out.println("Total Price of Product1 and Product2 is: "+add+" Rupees");
     
     int sub=Product1_Price-Product2_Price;
     System.out.println("Difference of Product1 and Product2 is: "+sub+" Rupees");

    int quotient=Product1_Price/Product2_Price;
    System.out.println("Quotient of Product1 and Product2 is: "+quotient);
    
    int remainder=Product1_Price%Product2_Price;
    System.out.println("Remainder of Product1 and Product2 is: "+remainder  );
    sc.close(); 
}
}
