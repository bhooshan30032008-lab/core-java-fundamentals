package Unit1_To_3;
import java.util.Scanner;
public class EXP4_Q4 {




static class Patient {
    String name;
    double fee;

    Patient(String name, double fee) {
        this.name = name;
        this.fee = fee;
    }

    double calculateFinalAmount() {
        double discount =
                (fee >= 2000) ? fee * 0.10 : fee * 0.05;

        return fee - discount;
    }

    void display() {
        double discount =
                (fee >= 2000) ? fee * 0.10 : fee * 0.05;

        double finalAmount = calculateFinalAmount();

        System.out.println("Patient Name: " + name);
        System.out.println("Original Fee: ₹" + fee);
        System.out.println("Discount: ₹" + discount);
        System.out.println("Final Amount: ₹" + finalAmount);
        System.out.println("----------------------");
    }
}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Patient[] patients = new Patient[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Enter Patient " + (i + 1));

            System.out.print("Name: ");
            String name = sc.next();

            System.out.print("Consultation Fee: ");
            double fee = sc.nextDouble();

            patients[i] = new Patient(name, fee);
        }

        System.out.println("\n--- BILL DETAILS ---");

        for (int i = 0; i < 5; i++) {
            patients[i].display();
        }

        sc.close();
    }
}