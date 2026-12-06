package Unit1_To_3;
import java.util.Scanner;
public class EXP1_Q7 {

    public static void main(String[] bho) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENter The Student Name:");
        String StudentName = sc.nextLine();

        System.out.println("Enter THe Student Marks");
        int StudentMarks = sc.nextInt();

        if (StudentMarks>=50) 
            System.out.println("Student is Pass The Internal Assessment");
        else
            System.out.println("Student is Fail The Internal Assessment");
    }

}
