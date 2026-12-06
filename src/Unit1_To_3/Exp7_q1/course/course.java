package Unit1_To_3.Exp7_q1.course;


   
public class course {
    private String courseCode;
    private String courseName;
    private int credits;

    public course(String courseCode, String courseName, int credits) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
    }

    public void displayCourse() {
        System.out.println("Course Code: " + courseCode);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
    }
}

