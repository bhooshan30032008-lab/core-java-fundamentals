package Unit1_To_3;

public class EXP6_Q2 {
interface Payment {
    void pay(double amount);
}

static class CreditCardPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount +
                           " made using Credit Card.");
    }
}

static class UPIPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount +
                           " made using UPI.");
    }
}

static class NetBankingPayment implements Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Payment of Rs." + amount +
                           " made using Net Banking.");
    }
}

public static class Main {
    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.pay(5000);

        p = new UPIPayment();
        p.pay(2500);

        p = new NetBankingPayment();
        p.pay(7500);
    }
}
}
