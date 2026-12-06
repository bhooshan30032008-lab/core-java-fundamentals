package Unit1_To_3;
public class EXP2_Q5 {
static class Student {
    private String studentName;
    private int studentRollNo;
    private int studentAge;

    Student(String studentName, int studentRollNo, int studentAge) {
        this.studentName = studentName;
        this.studentRollNo = studentRollNo;
        this.studentAge = studentAge;
    }

    void Display() {
        System.out.println("Student Details");
        System.out.println("Name: " + studentName);
        System.out.println("Roll No: " + studentRollNo);
        System.out.println("Age: " + studentAge);
    }
}

    public static void main(String[] bho) {

        Student student1 = new Student("Bhooshan", 363, 20);
        Student student2 = new Student("John", 364, 21);
        student1.Display();
        student2.Display();
    }
}
