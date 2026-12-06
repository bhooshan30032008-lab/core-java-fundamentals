package Unit1_To_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EXP8_Q3 extends JFrame {
    private JTextField nameField, regNoField;
    private JRadioButton maleRadio, femaleRadio, otherRadio;
    private ButtonGroup genderGroup;
    private JComboBox<String> deptComboBox;
    private JButton submitButton;

    public EXP8_Q3() {
        setTitle("Student Registration System");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        
        add(new JLabel("  Student Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("  Register Number:"));
        regNoField = new JTextField();
        add(regNoField);

        add(new JLabel("  Gender:"));
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        maleRadio = new JRadioButton("Male");
        femaleRadio = new JRadioButton("Female");
        otherRadio = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        genderGroup.add(otherRadio);
        maleRadio.setSelected(true);
        genderPanel.add(maleRadio);
        genderPanel.add(femaleRadio);
        genderPanel.add(otherRadio);
        add(genderPanel);

        add(new JLabel("  Department:"));
        String[] departments = {"CSE", "ECE", "EEE", "Mechanical", "Civil", "IT"};
        deptComboBox = new JComboBox<>(departments);
        add(deptComboBox);

        add(new JLabel(""));
        submitButton = new JButton("Submit");
        add(submitButton);

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String regNo = regNoField.getText().trim();
                String gender = maleRadio.isSelected() ? "Male" : (femaleRadio.isSelected() ? "Female" : "Other");
                String dept = (String) deptComboBox.getSelectedItem();

                if (name.isEmpty() || regNo.isEmpty()) {
                    JOptionPane.showMessageDialog( EXP8_Q3.this, 
                            "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String message = "Student Details Submitted:\n"
                        + "Name: " + name + "\n"
                        + "Register No: " + regNo + "\n"
                        + "Gender: " + gender + "\n"
                        + "Department: " + dept;

                JOptionPane.showMessageDialog(EXP8_Q3.this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EXP8_Q3().setVisible(true));
    }
}
