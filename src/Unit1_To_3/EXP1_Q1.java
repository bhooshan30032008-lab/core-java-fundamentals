package Unit1_To_3;
import java.util.Scanner;

public class EXP1_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter College Name: ");
        String College_name = sc.nextLine();

        System.out.print("Enter Student Name: ");
        String Student_name = sc.nextLine();

        System.out.print("Enter Student Regno: ");
        int Student_regno = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Department: ");
        String Department = sc.nextLine();
        
        System.out.print("Enter Studing Year: ");
        char Studing_year = sc.next().charAt(0);

        System.out.println();

        System.out.println("-----------------------------------");

        System.out.println("Student Details");

        System.out.println();
        System.out.println("College Name: "+College_name);
        System.out.println("Student Name: "+Student_name);
        System.out.println("Student Regno: "+Student_regno);
        System.out.println("Department: "+Department);
        System.out.println("Studing Year: "+Studing_year);
sc.close();
}
}



