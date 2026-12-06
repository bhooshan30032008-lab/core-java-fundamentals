package Unit1_To_3;
public class EXP2_Q1 {
static class  Student {
 String Std_Nmae;
 int Std_Roll_no;
 String Std_Dept;
  Student(String Std_Nmae,int Std_Roll_no,String Std_Dept){
    this.Std_Nmae=Std_Nmae;
    this.Std_Roll_no=Std_Roll_no;
    this.Std_Dept=Std_Dept;
  }
  void display(){
    System.out.println("Student Details:");
    System.out.println("Student Name:"+Std_Nmae);
    System.out.println("Student Roll No:"+Std_Roll_no);
    System.out.println("Student Department:"+Std_Dept);
  }

}

 public static void main(String[] bho) {
   
    Student s1 = new Student("Bhooshan",363,"CSE");
    s1.display();

    }

}
