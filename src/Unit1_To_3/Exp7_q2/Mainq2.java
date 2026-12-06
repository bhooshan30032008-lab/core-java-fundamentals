package Unit1_To_3.Exp7_q2;

import Unit1_To_3.Exp7_q2.doctor.doctor;
import Unit1_To_3.Exp7_q2.patient.patient;

public class Mainq2 {
    public static void main(String[] args) {
        doctor doc1 = new doctor(1, "Dr. Rao", "Cardiology", 800.0);
        doctor doc2 = new doctor(2, "Dr. Mehta", "Dermatology", 500.0);

        patient p1 = new patient(101, "Aman", "Cardiology", 45);
        patient p2 = new patient(102, "Priya", "Dermatology", 28);
        patient p3 = new patient(103, "Karan", "Cardiology", 60);

        patient[] patients = {p1, p2, p3};
        for (patient p : patients) {
            if (p.getDisease().equalsIgnoreCase(doc1.getSpecialization())) {
                p.assignDoctor(doc1);
            } else if (p.getDisease().equalsIgnoreCase(doc2.getSpecialization())) {
                p.assignDoctor(doc2);
            }
        }

        System.out.println("=== Patient & Assigned Doctor Details ===");
        for (patient p : patients) {
            p.displayPatient();
            System.out.println("--------------------------------------------------");
        }

        int countDoc1 = 0;
        int countDoc2 = 0;

        for (patient p : patients) {
            if (p.getAssignedDoctor() != null) {
                if (p.getAssignedDoctor().getDoctorId() == doc1.getDoctorId()) {
                    countDoc1++;
                } else if (p.getAssignedDoctor().getDoctorId() == doc2.getDoctorId()) {
                    countDoc2++;
                }
            }
        }

        System.out.println("=== Total Consultation Fees Collected ===");
        System.out.println(doc1.getName() + " (" + doc1.getSpecialization() + "): " + 
                           countDoc1 + " patients | Total: Rs." + (countDoc1 * doc1.getConsultationFee()));
        System.out.println(doc2.getName() + " (" + doc2.getSpecialization() + "): " + 
                           countDoc2 + " patients | Total: Rs." + (countDoc2 * doc2.getConsultationFee()));
    }
}