package Unit1_To_3;
import java.util.Scanner;
public class EXP5_Q5 {


static abstract class Shape {
    public abstract double calculateArea();
}

static class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

static class Rectangle extends Shape {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }
}

static class Triangle extends Shape {
    private double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

public static class AreaCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Circle Radius: ");
        Shape circle = new Circle(scanner.nextDouble());

        System.out.print("Enter Rectangle Length & Width: ");
        Shape rectangle = new Rectangle(scanner.nextDouble(), scanner.nextDouble());

        System.out.print("Enter Triangle Base & Height: ");
        Shape triangle = new Triangle(scanner.nextDouble(), scanner.nextDouble());

        System.out.println("Circle Area: " + circle.calculateArea());
        System.out.println("Rectangle Area: " + rectangle.calculateArea());
        System.out.println("Triangle Area: " + triangle.calculateArea());

        scanner.close();
    }
}
}
