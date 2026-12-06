package Unit1_To_3;

public class EXP5_Q2  {
static class Employee {
    protected String name;
    protected String empId;
    protected double basicSalary;

    public Employee(String name, String empId, double basicSalary) {
        this.name = name;
        this.empId = empId;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }

    public void displaySalary() {
        System.out.println(name + " (" + empId + ") Total Salary: " + calculateSalary());
    }
}

static class Professor extends Employee {
    private double researchAllowance;

    public Professor(String name, String empId, double basicSalary, double researchAllowance) {
        super(name, empId, basicSalary);
        this.researchAllowance = researchAllowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + researchAllowance;
    }
}

static class LabAssistant extends Employee {
    private double overtimePay;

    public LabAssistant(String name, String empId, double basicSalary, double overtimePay) {
        super(name, empId, basicSalary);
        this.overtimePay = overtimePay;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + overtimePay;
    }
}

static class AdministrativeStaff extends Employee {
    private double medicalAllowance;

    public AdministrativeStaff(String name, String empId, double basicSalary, double medicalAllowance) {
        super(name, empId, basicSalary);
        this.medicalAllowance = medicalAllowance;
    }

    @Override
    public double calculateSalary() {
        return basicSalary + medicalAllowance;
    }
}

public static  class UniversitySystem {
    public static void main(String[] args) {
        Employee prof = new Professor("Dr. Alan", "P101", 60000, 15000);
        Employee lab = new LabAssistant("Bob", "L202", 30000, 5000);
        Employee admin = new AdministrativeStaff("Charlie", "A303", 35000, 3000);

        prof.displaySalary();
        lab.displaySalary();
        admin.displaySalary();
    }
}
}