package Unit1_To_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class LibraryManagement {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Mohan3003@"; // <--- Replace with your password

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
                System.out.println("1. Insert details of a new book");
                System.out.println("2. Search for a book using its Book ID");
                System.out.println("3. Display all available books");
                System.out.println("4. Change availability status (Issue book)");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");
                int choice = sc.nextInt();
                sc.nextLine(); // clear newline

                switch (choice) {
                    case 1:
                        // 1. Insert details of a new book
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Availability (Available/Issued): ");
                        String availability = sc.nextLine();

                        String insertSql = "INSERT INTO Book (BookID, Title, Author, Price, Availability) VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement pstInsert = con.prepareStatement(insertSql);
                        pstInsert.setInt(1, id);
                        pstInsert.setString(2, title);
                        pstInsert.setString(3, author);
                        pstInsert.setDouble(4, price);
                        pstInsert.setString(5, availability);

                        int rows = pstInsert.executeUpdate();
                        if (rows > 0) {
                            System.out.println("Book added successfully!");
                        }
                        pstInsert.close();
                        break;

                    case 2:
                        // 2. Search for a book using its Book ID
                        System.out.print("Enter Book ID to search: ");
                        int searchId = sc.nextInt();

                        String searchSql = "SELECT * FROM Book WHERE BookID = ?";
                        PreparedStatement pstSearch = con.prepareStatement(searchSql);
                        pstSearch.setInt(1, searchId);
                        ResultSet rsSearch = pstSearch.executeQuery();

                        if (rsSearch.next()) {
                            System.out.println("\n--- Book Found ---");
                            System.out.println("ID: " + rsSearch.getInt("BookID"));
                            System.out.println("Title: " + rsSearch.getString("Title"));
                            System.out.println("Author: " + rsSearch.getString("Author"));
                            System.out.println("Price: " + rsSearch.getDouble("Price"));
                            System.out.println("Status: " + rsSearch.getString("Availability"));
                        } else {
                            System.out.println("No book found with ID: " + searchId);
                        }
                        rsSearch.close();
                        pstSearch.close();
                        break;

                    case 3:
                        // 3. Display all available books
                        String displaySql = "SELECT * FROM Book WHERE Availability = 'Available'";
                        PreparedStatement pstDisplay = con.prepareStatement(displaySql);
                        ResultSet rsDisplay = pstDisplay.executeQuery();

                        System.out.println("\n--- Available Books ---");
                        boolean hasData = false;
                        while (rsDisplay.next()) {
                            hasData = true;
                            System.out.println("ID: " + rsDisplay.getInt("BookID")
                                    + " | Title: " + rsDisplay.getString("Title")
                                    + " | Author: " + rsDisplay.getString("Author")
                                    + " | Price: " + rsDisplay.getDouble("Price"));
                        }
                        if (!hasData) {
                            System.out.println("No books are currently marked as 'Available'.");
                        }
                        rsDisplay.close();
                        pstDisplay.close();
                        break;

                    case 4:
                        // 4. Change the availability status of a selected book after it is issued
                        System.out.print("Enter Book ID to issue: ");
                        int issueId = sc.nextInt();
                        sc.nextLine();

                        String updateSql = "UPDATE Book SET Availability = 'Issued' WHERE BookID = ?";
                        PreparedStatement pstUpdate = con.prepareStatement(updateSql);
                        pstUpdate.setInt(1, issueId);

                        int updated = pstUpdate.executeUpdate();
                        if (updated > 0) {
                            System.out.println("Book ID " + issueId + " marked as 'Issued'.");
                        } else {
                            System.out.println("Book ID not found.");
                        }
                        pstUpdate.close();
                        break;

                    case 5:
                        System.out.println("Exiting system...");
                        con.close();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Choose between 1 and 5.");
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}