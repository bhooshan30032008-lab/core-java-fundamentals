package Unit1_To_3;
public class EXP2_Q3 {

    static class Student {

        private String studentName;
        private int studentRollNo;


        Student(String studentName, int studentRollNo) {
            this.studentName = studentName;
            this.studentRollNo = studentRollNo;
        } 
        
        void Display() {
            System.out.println("Student Details");
            System.out.println("Name: " + studentName);
            System.out.println("Roll No: " + studentRollNo);
        }

    }

    public static void main(String[] bho) {

        Student student1 = new Student("Bhooshan", 363);
        student1.Display();
    }
}
