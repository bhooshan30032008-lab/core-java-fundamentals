package Unit1_To_3;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EXP8_Q5 extends JFrame {
    private JTextField studentNameField;
    private JList<String> courseList;
    private JTable enrollmentTable;
    private DefaultTableModel tableModel;
    private JButton enrollButton, removeButton;

    public EXP8_Q5() {
        setTitle("Student Course Management System");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Student Name:"));
        studentNameField = new JTextField(15);
        inputPanel.add(studentNameField);
        add(inputPanel, BorderLayout.NORTH);

       
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        String[] courses = {"Data Structures & Algorithms", "Operating Systems", "Computer Networks", "Database Management Systems", "Object-Oriented Programming"};
        courseList = new JList<>(courses);
        courseList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane courseScroll = new JScrollPane(courseList);
        courseScroll.setBorder(BorderFactory.createTitledBorder("Available Courses"));
        centerPanel.add(courseScroll);

        String[] columns = {"Student Name", "Selected Course", "Status"};
        tableModel = new DefaultTableModel(columns, 0);
        enrollmentTable = new JTable(tableModel);
        JScrollPane tableScroll = new JScrollPane(enrollmentTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder("Enrollment Details"));
        centerPanel.add(tableScroll);

        add(centerPanel, BorderLayout.CENTER);

       
        JPanel buttonPanel = new JPanel(new FlowLayout());
        enrollButton = new JButton("Enroll Course");
        removeButton = new JButton("Remove Selected");
        buttonPanel.add(enrollButton);
        buttonPanel.add(removeButton);
        add(buttonPanel, BorderLayout.SOUTH);

    
        enrollButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String studentName = studentNameField.getText().trim();
                String selectedCourse = courseList.getSelectedValue();

                if (studentName.isEmpty()) {
                    JOptionPane.showMessageDialog(EXP8_Q5.this, "Please enter student name.");
                    return;
                }
                if (selectedCourse == null) {
                    JOptionPane.showMessageDialog(EXP8_Q5.this, "Please select a course from the list.");
                    return;
                }

                tableModel.addRow(new Object[]{studentName, selectedCourse, "Enrolled"});
                studentNameField.setText("");
            }
        });

        // Remove Action
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = enrollmentTable.getSelectedRow();
                if (selectedRow != -1) {
                    tableModel.removeRow(selectedRow);
                } else {
                    JOptionPane.showMessageDialog(EXP8_Q5.this, "Select an enrollment record from the table to remove.");
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EXP8_Q5().setVisible(true));
    }
}
