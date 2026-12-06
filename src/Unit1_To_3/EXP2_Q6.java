package Unit1_To_3;
public class EXP2_Q6 {
static class Employee {
    private int Employee_Id;
    private String Employee_Name;
    private int Employee_Salary;



    Employee(int Employee_Id, String Employee_Name, int Employee_Salary) {
        this.Employee_Id = Employee_Id;
        this.Employee_Name = Employee_Name;
        this.Employee_Salary = Employee_Salary;
    }
    void display() {
        System.out.println("Employee Id: " + Employee_Id);
        System.out.println("Employee Name: " + Employee_Name);
        System.out.println("Employee Salary: " + Employee_Salary);
    }

}


public static void main(String[] bho) {

    Employee emp1 = new Employee(361,"Bhooshan",45000);
    emp1.display();

    Employee emp2 = new Employee(362,"John",47000);
    emp2.display();
}
}
