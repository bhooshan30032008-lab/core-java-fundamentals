package Unit1_To_3;

public class Exp7_Q3 {


static class ExamActivity implements Runnable {
    private String activityName;
    private int sleepInterval;

    public  ExamActivity createExamActivity(String activityName, int sleepInterval) {
        return new ExamActivity(activityName, sleepInterval);
    }

    private ExamActivity(String activityName, int sleepInterval) {
        this.activityName = activityName;
        this.sleepInterval = sleepInterval;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("[" + Thread.currentThread().getName() + "] Performing: " + activityName);
            try {
                Thread.sleep(sleepInterval);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " interrupted.");
            }
        }
    }
}

public static class Q3_OnlineExamSystem {
    public static void main(String[] args) {
        Thread timerThread = new Thread(new ExamActivity("Displaying Remaining Time", 1000));
        Thread autoSaveThread = new Thread(new ExamActivity("Auto-saving Answers", 1500));
        Thread networkThread = new Thread(new ExamActivity("Checking Network Connection", 2000));

        timerThread.setName("TimerThread");
        autoSaveThread.setName("AutoSaveThread");
        networkThread.setName("NetworkCheckThread");

        timerThread.start();
        autoSaveThread.start();
        networkThread.start();
    }
}
}
