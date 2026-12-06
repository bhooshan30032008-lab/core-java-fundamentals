package Unit1_To_3;
import java.util.Scanner;
public class EXP5_Q3 {


static interface PaymentMethod {
    void makePayment(double amount);
}

static class UPIPayment implements PaymentMethod {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid " + amount + " using UPI (" + upiId + ")");
    }
}

static class CreditCardPayment implements PaymentMethod {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid " + amount + " using Credit Card (" + cardNumber + ")");
    }
}

static class NetBankingPayment implements PaymentMethod {
    private String bankName;

    public NetBankingPayment(String bankName) {
        this.bankName = bankName;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Paid " + amount + " via Net Banking (" + bankName + ")");
    }
}

public static  class PaymentSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Select Payment (1: UPI, 2: Card, 3: NetBanking): ");
        int choice = scanner.nextInt();
        PaymentMethod payment = null;

        if (choice == 1) payment = new UPIPayment("user@upi");
        else if (choice == 2) payment = new CreditCardPayment("1234-5678-9876");
        else if (choice == 3) payment = new NetBankingPayment("HDFC Bank");

        if (payment != null) {
            payment.makePayment(1500.0);
        } else {
            System.out.println("Invalid selection.");
        }
        scanner.close();
    }
}
}
