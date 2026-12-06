
package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q6 {

    public static void main(String[] bho) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Ticket Number:");
        int TicketNumber = sc.nextInt();

        if(TicketNumber%2==0) {
            System.out.println("The TICKET NUMBER IS EVEN");
        } else {
            System.out.println("The TICKET NUMBER IS ODD");
        }


    }


}
