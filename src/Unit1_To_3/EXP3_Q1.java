package Unit1_To_3;
import java.util.Scanner;
public class EXP3_Q1 {

    public static void main(String[] bho) {

    
Scanner sc = new Scanner(System.in);
int[] arr = new int[5];
for (int i = 0; i < 5; i++) {
    System.out.println("Enter The Element" + (i+1) + ":");
    arr[i] = sc.nextInt();
}
int Total = 0;
for(int i =0; i<5;i++) {

    Total +=arr[i];
}
 System.out.println("Expected Output:" + Total);

 if(Total > 5000) {
    System.out.println("Discount Applicable");
 }
 else {
    
    System.out.println(" No Discount");
 }


}
}