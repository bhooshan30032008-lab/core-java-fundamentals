package Unit1_To_3.Exp7_q1;

import Unit1_To_3.Exp7_q1.course.course;
import Unit1_To_3.Exp7_q1.student.student;

public class mainq1 {
    public static void main(String[] args) {
        student s = new student(101, "Alice Smith", "Computer Science");
        course c = new course("CS201", "Data Structures", 4);

        System.out.println("--- Student Details ---");
        s.displayStudent();

        System.out.println("\n--- Course Details ---");
        c.displayCourse();
    }
}