package Unit1_To_3;
public class EXP5_4 {
 static abstract class Product {
    protected String productId;
    protected String name;
    protected double price;

    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public abstract double calculateDiscount();

    public double getFinalPrice() {
        return price - calculateDiscount();
    }

    public void displayDetails() {
        System.out.println(name + " [Original: " + price + ", Final: " + getFinalPrice() + "]");
    }
}

static class Electronics extends Product {
    public Electronics(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.10; // 10% discount
    }
}

static class Clothing extends Product {
    public Clothing(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.20; // 20% discount
    }
}

static class Books extends Product {
    public Books(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public double calculateDiscount() {
        return price * 0.05; // 5% discount
    }
}

static class ShoppingApp {
    public static void main(String[] args) {
        Product[] cart = {
            new Electronics("E1", "Laptop", 50000),
            new Clothing("C1", "Jacket", 3000),
            new Books("B1", "Java Programming", 500)
        };

        for (Product product : cart) {
            product.displayDetails();
        }
    }
}
}
