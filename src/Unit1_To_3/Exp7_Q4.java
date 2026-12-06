package Unit1_To_3;



class BankingTask implements Runnable {
    private String taskName;
    private int delay;

    public BankingTask(String taskName, int delay) {
        this.taskName = taskName;
        this.delay = delay;
    }

    @Override
    public void run() {
        for (int count = 1; count <= 3; count++) {
            System.out.println("Thread: " + Thread.currentThread().getName() + 
                               " | Activity: " + taskName + 
                               " | Count: " + count);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted.");
            }
        }
    }
}

public class Exp7_Q4 {
    public static void main(String[] args) {
        Thread txThread = new Thread(new BankingTask("Transaction Processing", 600));
        Thread balanceThread = new Thread(new BankingTask("Balance Updating", 900));
        Thread smsThread = new Thread(new BankingTask("SMS Notification", 1200));

        txThread.setName("TxProcessor-Thread");
        balanceThread.setName("BalanceUpdater-Thread");
        smsThread.setName("SMSNotifier-Thread");

        txThread.start();
        balanceThread.start();
        smsThread.start();
    }
}