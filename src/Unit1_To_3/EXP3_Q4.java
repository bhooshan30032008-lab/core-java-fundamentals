package Unit1_To_3;
public class EXP3_Q4 {
static class car {

 String Model_Name;
 int price;

car() {

};

car(String Model_Name) {
    this.Model_Name = Model_Name;
}

car(String Model_Name, int price) {
    this.Model_Name = Model_Name;
    this.price = price;
}

}

public static void main(String[] args) {
    car c1 = new car();
    car c2 = new car("BMW");
    car c3 = new car("Audi", 5000000);

    System.out.println("Car 1 Model Name: " + c1.Model_Name);
    System.out.println("Car 2 Model Name: " + c2.Model_Name);
    System.out.println("Car 3 Model Name: " + c3.Model_Name);
    System.out.println("Car 3 Price: " + c3.price);
}
}
