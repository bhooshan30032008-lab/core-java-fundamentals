package Unit1_To_3;


    public class EXP8_Q1  extends Thread {
    public EXP8_Q1(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread Name: " + getName() 
                    + " | Priority: " + getPriority() 
                    + " | Iteration: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted.");
            }
        }
    }
}

class EXP8_Q1_Main {
    public static void main(String[] args) {
        EXP8_Q1 emergencyAlert = new EXP8_Q1("EmergencyAlert");
        EXP8_Q1 vitalMonitor = new EXP8_Q1("VitalMonitor");
        EXP8_Q1 reportGenerator = new EXP8_Q1("ReportGenerator");

        // Assign priorities
        emergencyAlert.setPriority(Thread.MAX_PRIORITY); 
        vitalMonitor.setPriority(Thread.NORM_PRIORITY);   
        reportGenerator.setPriority(Thread.MIN_PRIORITY); 

        // Start threads
        emergencyAlert.start();
        vitalMonitor.start();
        reportGenerator.start();
    }
}

