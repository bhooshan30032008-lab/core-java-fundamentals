package Unit1_To_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcDemo {
    public static void main(String[] args) {

        // Connection credentials
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String password = "Mohan3003@"; // <--- Replace with your password

        try {
            // Load and register the MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish the connection
            Connection con = DriverManager.getConnection(url, user, password);
            System.out.println(" Connected to MySQL successfully!");

            // Insert a student record
            String insertQuery = "INSERT INTO student (id, name, marks) VALUES (?, ?, ?)";
            PreparedStatement pstInsert = con.prepareStatement(insertQuery);
            pstInsert.setInt(1, 105);
            pstInsert.setString(2, "DEV ");
            pstInsert.setInt(3,99 );

            int rowsAffected = pstInsert.executeUpdate();
            System.out.println("Rows Inserted: " + rowsAffected);

            // Fetch and display student records
            String selectQuery = "SELECT * FROM student";
            PreparedStatement pstSelect = con.prepareStatement(selectQuery);
            ResultSet rs = pstSelect.executeQuery();

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");
                System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
            }

            // Close resources
            rs.close();
            pstInsert.close();
            pstSelect.close();
            con.close();
            System.out.println("\nConnection closed.");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found! Check your JAR reference.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

