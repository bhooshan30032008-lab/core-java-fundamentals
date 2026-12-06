package Unit1_To_3;

import javax.swing.*;
import java.awt.*;


class ServiceModel {
    public double calculateCost(boolean general, boolean oil, boolean brake, boolean battery) {
        double total = 0.0;
        if (general) total += 1000.0;
        if (oil) total += 800.0;
        if (brake) total += 1200.0;
        if (battery) total += 500.0;
        return total;
    }
}

class ServiceView extends JFrame {
    JTextField txtReg = new JTextField(10);
    JRadioButton rbTwoWheeler = new JRadioButton("Two Wheeler", true);
    JRadioButton rbCar = new JRadioButton("Car");
    ButtonGroup bg = new ButtonGroup();

    JCheckBox chkGen = new JCheckBox("General Service (₹1,000)");
    JCheckBox chkOil = new JCheckBox("Oil Change (₹800)");
    JCheckBox chkBrake = new JCheckBox("Brake Service (₹1,200)");
    JCheckBox chkBat = new JCheckBox("Battery Check (₹500)");

    JButton btnCalc = new JButton("Calculate Cost");
    JLabel lblTotal = new JLabel("Total Cost: ₹0.00");

    public ServiceView() {
        setTitle("Vehicle Service Cost Estimator");
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        setSize(320, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        bg.add(rbTwoWheeler);
        bg.add(rbCar);

        JPanel p1 = new JPanel();
        p1.add(new JLabel("Reg No:")); p1.add(txtReg);

        JPanel p2 = new JPanel();
        p2.add(rbTwoWheeler); p2.add(rbCar);

        add(p1); add(p2);
        add(chkGen); add(chkOil); add(chkBrake); add(chkBat);
        add(btnCalc); add(lblTotal);
        setLocationRelativeTo(null);
    }
}

public class EXP9_Q2 {
    public static void main(String[] args) {
        ServiceModel model = new ServiceModel();
        ServiceView view = new ServiceView();

        view.btnCalc.addActionListener(e -> {
            double total = model.calculateCost(
                view.chkGen.isSelected(),
                view.chkOil.isSelected(),
                view.chkBrake.isSelected(),
                view.chkBat.isSelected()
            );
            view.lblTotal.setText("Total Cost: ₹" + total);
        });

        view.setVisible(true);
    }
}