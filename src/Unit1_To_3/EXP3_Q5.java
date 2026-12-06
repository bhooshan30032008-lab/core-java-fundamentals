package Unit1_To_3;
public class EXP3_Q5 {
static class calculatearea {

    calculatearea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);

    }

    calculatearea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }

    calculatearea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }
}

public static void main(String[] args) {
    calculatearea circle = new calculatearea(5.0);
    calculatearea rectangle = new calculatearea(4.0, 6.0);
    calculatearea square = new calculatearea(3);
}
}
