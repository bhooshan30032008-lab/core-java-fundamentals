package Unit1_To_3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ProductManagement {
    private static final String URL = "jdbc:mysql://localhost:3306/testdb";
    private static final String USER = "root";
    private static final String PASSWORD = "Mohan3003@"; 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            while (true) {
                System.out.println("\n========== PRODUCT MANAGEMENT SYSTEM ==========");
                System.out.println("1. Insert a new product");
                System.out.println("2. Retrieve product using Product ID");
                System.out.println("3. Update product quantity");
                System.out.println("4. Display all products with quantity < 10");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Product ID: ");
                        int pid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Product Name: ");
                        String pname = sc.nextLine();
                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();

                        String insertQuery = "INSERT INTO Product (ProductID, ProductName, Price, Quantity) VALUES (?, ?, ?, ?)";
                        PreparedStatement pstInsert = con.prepareStatement(insertQuery);
                        pstInsert.setInt(1, pid);
                        pstInsert.setString(2, pname);
                        pstInsert.setDouble(3, price);
                        pstInsert.setInt(4, qty);

                        int inserted = pstInsert.executeUpdate();
                        if (inserted > 0) {
                            System.out.println("Product inserted successfully!");
                        }
                        pstInsert.close();
                        break;

                    case 2:
                        System.out.print("Enter Product ID to search: ");
                        int searchId = sc.nextInt();

                        String selectQuery = "SELECT * FROM Product WHERE ProductID = ?";
                        PreparedStatement pstSelect = con.prepareStatement(selectQuery);
                        pstSelect.setInt(1, searchId);
                        ResultSet rs = pstSelect.executeQuery();

                        if (rs.next()) {
                            System.out.println("\n--- Product Details ---");
                            System.out.println("ID: " + rs.getInt("ProductID"));
                            System.out.println("Name: " + rs.getString("ProductName"));
                            System.out.println("Price: " + rs.getDouble("Price"));
                            System.out.println("Quantity: " + rs.getInt("Quantity"));
                        } else {
                            System.out.println("No product found with ID: " + searchId);
                        }
                        rs.close();
                        pstSelect.close();
                        break;

                    case 3:
                        System.out.print("Enter Product ID to update quantity: ");
                        int updateId = sc.nextInt();
                        System.out.print("Enter new Quantity: ");
                        int newQty = sc.nextInt();

                        String updateQuery = "UPDATE Product SET Quantity = ? WHERE ProductID = ?";
                        PreparedStatement pstUpdate = con.prepareStatement(updateQuery);
                        pstUpdate.setInt(1, newQty);
                        pstUpdate.setInt(2, updateId);

                        int updated = pstUpdate.executeUpdate();
                        if (updated > 0) {
                            System.out.println("Quantity updated successfully!");
                        } else {
                            System.out.println("Product ID not found.");
                        }
                        pstUpdate.close();
                        break;

                    case 4:
                        String lowStockQuery = "SELECT * FROM Product WHERE Quantity < 10";
                        PreparedStatement pstLow = con.prepareStatement(lowStockQuery);
                        ResultSet rsLow = pstLow.executeQuery();

                        System.out.println("\n--- Low Stock Products (Quantity < 10) ---");
                        boolean hasLowStock = false;
                        while (rsLow.next()) {
                            hasLowStock = true;
                            System.out.println("ID: " + rsLow.getInt("ProductID")
                                    + " | Name: " + rsLow.getString("ProductName")
                                    + " | Price: " + rsLow.getDouble("Price")
                                    + " | Quantity: " + rsLow.getInt("Quantity"));
                        }
                        if (!hasLowStock) {
                            System.out.println("No products have quantity below 10.");
                        }
                        rsLow.close();
                        pstLow.close();
                        break;

                    case 5:
                        System.out.println("Exiting Product Management...");
                        con.close();
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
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