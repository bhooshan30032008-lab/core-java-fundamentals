package Unit1_To_3;
public class EXP2_Q2 {

static class Book {
   
    private String title;
    private String author;
    private int Price;
    Book(String title, String author, int Price) {
        this.title = title;
        this.author = author;
        this.Price = Price;
    }

    void Display() {
        System.out.println("Book Details");
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + Price);
    }

}



    public static void main(String[] bho) {

        Book Spidey = new Book("SpiderMan", "Stan Lee", 500);
        Spidey.Display();
    }
}

