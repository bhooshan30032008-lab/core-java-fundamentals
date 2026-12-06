package Unit1_To_3;




class Exp7_Q5  extends Thread {
    private String trafficStatus;
    private int interval;

    public Exp7_Q5(String defaultStatus, int interval) {
        this.trafficStatus = defaultStatus;
        this.interval = interval;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Monitoring Unit: " + getName() + 
                               " | Status: " + trafficStatus + 
                               " | Report Cycle: " + i);
            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted.");
            }
        }
    }


public class Exp7_M {
    public static void main(String[] args) {
        Exp7_Q5 j1 = new Exp7_Q5("HEAVY CONGESTION", 700);
        Exp7_Q5 j2 = new Exp7_Q5("MODERATE TRAFFIC", 1100);
        Exp7_Q5 j3 = new Exp7_Q5("CLEAR / SMOOTH FLOW", 1500);

        j1.setName("Junction-North");
        j2.setName("Junction-South");
        j3.setName("Junction-East");

        j1.start();
        j2.start();
        j3.start();
    }
}


}