package Unit1_To_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CourseLookup {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Mohan3003@"; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.print("Enter Course Code to search (e.g., 21CSC203P): ");
            String inputCode = sc.nextLine().trim();

            String query = "SELECT StudentID, StudentName, CourseCode, CourseName, Semester FROM CourseRegistration WHERE CourseCode = ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, inputCode);

            ResultSet rs = pst.executeQuery();

            boolean found = false;
            System.out.println("\nRegistered Students for " + inputCode + ":");
            System.out.println("---------------------------------------------------------------");

            while (rs.next()) {
                found = true;
                int id = rs.getInt("StudentID");
                String name = rs.getString("StudentName");
                String cName = rs.getString("CourseName");
                int sem = rs.getInt("Semester");

                System.out.println("Student ID: " + id + " | Name: " + name + " | Course: " + cName + " | Semester: " + sem);
            }

            if (!found) {
                System.out.println("No students are registered for course code: " + inputCode);
            }

            rs.close();
            pst.close();
            con.close();
            sc.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}