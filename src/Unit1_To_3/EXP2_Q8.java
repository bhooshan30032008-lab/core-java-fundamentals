package Unit1_To_3;
public class EXP2_Q8 {
 
static class Temperature {

    private double Celsius;

    Temperature(double Celsius) {
        this.Celsius =Celsius;
    
    }

    double getFahrenheit() {
        return (Celsius *9/5) + 32;
    }


    void display() {
        System.out.println("Temperature in Celsius: " + Celsius + "°C");
        System.out.println("Temperature in Fahrenheit: " + getFahrenheit() + "°F");
    }
}

public static void main(String[] args) {
    Temperature temp1 = new Temperature(25.0);
    temp1.display();
    System.out.println();
    Temperature temp2 = new Temperature(30.0);
    temp2.display();

}
} 
