package Unit1_To_3.Exp7_q2.patient;
import Unit1_To_3.Exp7_q2.doctor.doctor;


public class patient {
    private int patientId;
    private String name;
    private String disease;
    private int age;
    private doctor assignedDoctor;

    public patient(int patientId, String name, String disease, int age) {
        this.patientId = patientId;
        this.name = name;
        this.disease = disease;
        this.age = age;
    }

    public int getPatientId() { return patientId; }
    public String getName() { return name; }
    public String getDisease() { return disease; }
    public int getAge() { return age; }

    public void assignDoctor(doctor doc) {
        this.assignedDoctor = doc;
    }

    public doctor getAssignedDoctor() {
        return assignedDoctor;
    }

    public void displayPatient() {
        System.out.println("Patient ID: " + patientId + " | Name: " + name + 
                           " | Age: " + age + " | Condition: " + disease);
        if (assignedDoctor != null) {
            System.out.print("Assigned Doctor -> ");
            assignedDoctor.displayDoctor();
        } else {
            System.out.println("No doctor assigned.");
        }
    }
}
