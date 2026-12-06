package Unit1_To_3;
public class EXP2_Q7 {
static class Mark {
    private int Mark1;
    private int Mark2;
    private int Mark3;
    private int Total;
    private float Average;

    Mark(int Mark1, int Mark2, int Mark3) {
        this.Mark1 = Mark1;
        this.Mark2 = Mark2;
        this.Mark3 = Mark3;
        this.Total = Mark1 + Mark2 + Mark3;
        this.Average = (float) Total / 3;
    }
    

    void display() {
        System.out.println("Mark 1: " + Mark1);
        System.out.println("Mark 2: " + Mark2);
        System.out.println("Mark 3: " + Mark3);
        System.out.println("Total: " + Total);
        System.out.println("Average: " + Average);
    }
}


public static void main(String[] bho) {

    Mark student1 = new Mark(85, 90, 95);
    student1.display();
    Mark student2 = new Mark(97,96,98);
    student2.display();
}
}

