package Unit1_To_3;
import java.util.Scanner;
public class EXP4_Q3 {


static class Employee {
    int id;
    String name;
    double monthlySalary;

    Employee(int id, String name, double monthlySalary) {
        this.id = id;
        this.name = name;
        this.monthlySalary = monthlySalary;
    }

    void display() {
        double annualSalary = monthlySalary * 12;

        double bonus =
                (monthlySalary >= 30000) ? annualSalary * 0.10 : 0;

        String eligibility =
                (monthlySalary >= 30000) ? "Eligible" : "Not Eligible";

        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Monthly Salary: ₹" + monthlySalary);
        System.out.println("Annual Salary: ₹" + annualSalary);
        System.out.println("Bonus: ₹" + bonus);
        System.out.println("Bonus Eligibility: " + eligibility);
        System.out.println("----------------------");
    }
}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee[] employees = new Employee[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter Employee " + (i + 1));

            System.out.print("ID: ");
            int id = sc.nextInt();

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Monthly Salary: ");
            double salary = sc.nextDouble();

            employees[i] =
                new Employee(id, name, salary);
        }

        System.out.println("\n--- EMPLOYEE DETAILS ---");

        for (int i = 0; i < 5; i++) {
            employees[i].display();
        }

        sc.close();
    }
}

