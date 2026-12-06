package Unit1_To_3.Exp7_q1.student;

public class student {
   

    private int studentId;
    private String name;
    private String department;

    public student(int studentId, String name, String department) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
    }

    public void displayStudent() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

