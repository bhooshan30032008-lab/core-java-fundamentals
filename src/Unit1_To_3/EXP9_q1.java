package Unit1_To_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


class StudentModel {
    private String name;
    private double m1, m2, m3;

    public void setDetails(String name, double m1, double m2, double m3) {
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public double calculateTotal() { return m1 + m2 + m3; }
    public double calculateAverage() { return calculateTotal() / 3.0; }

    public String calculateGrade() {
        double avg = calculateAverage();
        if (avg >= 90) return "A";
        else if (avg >= 75) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "F";
    }
}


class StudentView extends JFrame {
    JTextField txtName = new JTextField(12);
    JTextField txtM1 = new JTextField(5);
    JTextField txtM2 = new JTextField(5);
    JTextField txtM3 = new JTextField(5);
    JButton btnCalc = new JButton("Calculate Result");
    JLabel lblResult = new JLabel("Result: ---");

    public StudentView() {
        setTitle("Student Grade Calculator");
        setLayout(new GridLayout(6, 2, 5, 5));
        setSize(380, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Student Name:")); add(txtName);
        add(new JLabel("Subject 1:")); add(txtM1);
        add(new JLabel("Subject 2:")); add(txtM2);
        add(new JLabel("Subject 3:")); add(txtM3);
        add(btnCalc); add(new JLabel(""));
        add(lblResult);
        setLocationRelativeTo(null);
    }
}


public class EXP9_q1 {
    public static void main(String[] args) {
        StudentModel model = new StudentModel();
        StudentView view = new StudentView();

        view.btnCalc.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = view.txtName.getText();
                    double m1 = Double.parseDouble(view.txtM1.getText());
                    double m2 = Double.parseDouble(view.txtM2.getText());
                    double m3 = Double.parseDouble(view.txtM3.getText());

                    model.setDetails(name, m1, m2, m3);
                    double total = model.calculateTotal();
                    double avg = model.calculateAverage();
                    String grade = model.calculateGrade();

                    view.lblResult.setText(String.format("Total: %.1f | Avg: %.2f | Grade: %s", total, avg, grade));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(view, "Please enter valid marks.", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        view.setVisible(true);
    }
}