package Unit1_To_3;


 public   class EXP8_Q2 extends Thread {
    private String activity;

    public EXP8_Q2(String name, String activity) {
        super(name);
        this.activity = activity;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println("Thread: " + getName() 
                    + " [Priority: " + getPriority() + "]"
                    + " -> Performing: " + activity);
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted.");
            }
        }
    }
}

 class EXP8_Q2_Main {
    public static void main(String[] args) {
        EXP8_Q2 orderTask = new EXP8_Q2("OrderProcessing", "Processing incoming food orders");
        EXP8_Q2 deliveryTask = new EXP8_Q2("DeliveryTracking", "Tracking rider GPS location");
        EXP8_Q2 notificationTask = new EXP8_Q2("Notification", "Sending SMS and push updates");

       
        orderTask.setPriority(Thread.MAX_PRIORITY);         
        deliveryTask.setPriority(Thread.NORM_PRIORITY + 2);  
        notificationTask.setPriority(Thread.NORM_PRIORITY);  

       
        orderTask.start();
        deliveryTask.start();
        notificationTask.start();
    }
}

