package Unit1_To_3;
public class EXP3_Q3 {

static class Employee {
    private int Employee_Id;
    private String Employee_Name;
    private String Employee_Salary;


    Employee(int Employee_Id, String Employee_Name, String Employee_Salary) {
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

public static void main(String[] args) {
    Employee emp1 = new Employee(101, "Rahul", "45000");

    emp1.display();
    System.out.println();
   

}

}