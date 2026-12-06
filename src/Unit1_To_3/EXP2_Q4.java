package Unit1_To_3;
public class EXP2_Q4 {
 
    static class Rectangle {
        private int length;
        private int breadth;

        Rectangle(int length, int breadth) {
            this.length = length;
            this.breadth = breadth;
        }

        void Display() {
            System.out.println("Rectangle Details");
            System.out.println("Area: " + (length * breadth));
        }
    }

    public static void main(String[] bho) {

        Rectangle rect1 = new Rectangle(5, 10);
        rect1.Display();
    }
}
