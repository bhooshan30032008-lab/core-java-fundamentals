package Unit1_To_3;
import java.util.Scanner;
public class EXP4_Q1 {


  static class Product {
    int Product_Id;
    String Product_Name;
    float  Price;
    float Quatity;
    float Total_Price;
    float Discount;

    Product(int Product_Id, String Product_Name, float Price, float Quatity) {

        this.Product_Id = Product_Id;
        this.Product_Name = Product_Name;   
        this.Price = Price;
        this.Quatity = Quatity;
    }

   void Display() {
    Total_Price= Price * Quatity;
    Discount = (Total_Price >= 1000) ? Total_Price * 0.1f : 0;
    double Final_Price = Total_Price - Discount;
    System.out.println("Product Id: " + Product_Id);  
    System.out.println("Product Name: " + Product_Name);
    System.out.println("Price: " + Price);
    System.out.println("Quantity: " + Quatity);
    System.out.println("Total Price: " + Total_Price);
    System.out.println("Discount: " + Discount);
    System.out.println("Final Price: " + Final_Price);

   }


   public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);
  
  Product[] prodts = new Product[5];
  for (int i = 0; i < 5; i++) {
    
    System.out.println("Enter Product Id: ");
    int id = sc.nextInt();
    sc.nextLine(); // Consume the newline character
    System.out.println("Enter Product Name: ");
    String name = sc.nextLine();
    System.out.println("Enter Price: ");
    float price = sc.nextFloat();
    System.out.println("Enter Quantity: ");
    float quantity = sc.nextFloat();

    prodts[i] = new Product(id, name, price, quantity);
  }

    for (int i = 0; i < 5; i++) {
        System.out.println("\nProduct " + (i + 1) + " Details:");
        prodts[i].Display();
    }

    sc.close();
   
}

  }
}
