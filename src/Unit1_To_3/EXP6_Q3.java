package Unit1_To_3;

public class EXP6_Q3 {
interface BasicSecurity {
    void login();
    void logout();
}

interface AdvancedSecurity extends BasicSecurity {
    void fingerprintAuthentication();
    void faceRecognition();
}
static class BankingApplication implements AdvancedSecurity {

    @Override
    public void login() {
        System.out.println("User logged in successfully.");
    }

    @Override
    public void logout() {
        System.out.println("User logged out successfully.");
    }

    @Override
    public void fingerprintAuthentication() {
        System.out.println("Fingerprint authentication successful.");
    }

    @Override
    public void faceRecognition() {
        System.out.println("Face recognition authentication successful.");
    }
}

public static class Main {
    public static void main(String[] args) {

        BankingApplication bank = new BankingApplication();

        bank.login();
        bank.fingerprintAuthentication();
        bank.faceRecognition();
        bank.logout();
    }
}
}
