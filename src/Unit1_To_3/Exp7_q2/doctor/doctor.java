package Unit1_To_3.Exp7_q2.doctor;

public class doctor {
 
    private int doctorId;
    private String name;
    private String specialization;
    private double consultationFee;

    public doctor(int doctorId, String name, String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public int getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }

    public void displayDoctor() {
        System.out.println("Doctor ID: " + doctorId + ", Name: " + name + 
                           ", Specialization: " + specialization + 
                           ", Fee: Rs." + consultationFee);
    }
}   

