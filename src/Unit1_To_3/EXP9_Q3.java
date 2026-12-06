package Unit1_To_3;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;


class EmployeeModel {
    private String currentPass = "admin123";
    private List<String> list = new ArrayList<>();

    public boolean checkLogin(String u, String p) { return "admin".equals(u) && currentPass.equals(p); }
    public void addEmployee(String id, String name, String dept) { list.add(id + " - " + name + " (" + dept + ")"); }
    public List<String> getEmployees() { return list; }

    public boolean changePass(String oldP, String newP, String confP) {
        if (!currentPass.equals(oldP) || !newP.equals(confP) || newP.isEmpty()) return false;
        currentPass = newP;
        return true;
    }
}


public class EXP9_Q3 {
    public static void main(String[] args) {
        EmployeeModel model = new EmployeeModel();

        
        JFrame loginFrame = new JFrame("Login");
        JTextField txtUser = new JTextField();
        JPasswordField txtPass = new JPasswordField();
        JButton btnLogin = new JButton("Login");

        loginFrame.setLayout(new GridLayout(3, 2, 5, 5));
        loginFrame.setSize(300, 150);
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.add(new JLabel("Username:")); loginFrame.add(txtUser);
        loginFrame.add(new JLabel("Password:")); loginFrame.add(txtPass);
        loginFrame.add(new JLabel("")); loginFrame.add(btnLogin);
        loginFrame.setLocationRelativeTo(null);

     
        JFrame mainFrame = new JFrame("Employee Portal");
        mainFrame.setSize(400, 300);
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar bar = new JMenuBar();
        JMenu mEmp = new JMenu("Employee");
        JMenuItem itmAdd = new JMenuItem("Add Employee");
        JMenuItem itmView = new JMenuItem("View Employee");
        mEmp.add(itmAdd); mEmp.add(itmView);

        JMenu mTools = new JMenu("Tools");
        JMenuItem itmPass = new JMenuItem("Change Password");
        mTools.add(itmPass);

        JMenu mExit = new JMenu("Exit");
        JMenuItem itmLogout = new JMenuItem("Logout");
        JMenuItem itmExit = new JMenuItem("Exit Application");
        mExit.add(itmLogout); mExit.add(itmExit);

        bar.add(mEmp); bar.add(mTools); bar.add(mExit);
        mainFrame.setJMenuBar(bar);
        mainFrame.setLocationRelativeTo(null);

     
        btnLogin.addActionListener(e -> {
            if (model.checkLogin(txtUser.getText(), new String(txtPass.getPassword()))) {
                JOptionPane.showMessageDialog(loginFrame, "Login Successful!");
                loginFrame.setVisible(false);
                mainFrame.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Invalid Credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        itmAdd.addActionListener(e -> {
            JTextField id = new JTextField(), name = new JTextField(), dept = new JTextField();
            Object[] fields = {"ID:", id, "Name:", name, "Dept:", dept};
            if (JOptionPane.showConfirmDialog(mainFrame, fields, "Add Employee", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                model.addEmployee(id.getText(), name.getText(), dept.getText());
                JOptionPane.showMessageDialog(mainFrame, "Added Successfully");
            }
        });

        itmView.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Employee Records:\n");
            for (String str : model.getEmployees()) sb.append(str).append("\n");
            JOptionPane.showMessageDialog(mainFrame, sb.length() == 18 ? "No employees added yet." : sb.toString());
        });

        itmPass.addActionListener(e -> {
            JPasswordField oldP = new JPasswordField(), newP = new JPasswordField(), confP = new JPasswordField();
            Object[] fields = {"Old Password:", oldP, "New Password:", newP, "Confirm Password:", confP};
            if (JOptionPane.showConfirmDialog(mainFrame, fields, "Change Password", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                if (model.changePass(new String(oldP.getPassword()), new String(newP.getPassword()), new String(confP.getPassword()))) {
                    JOptionPane.showMessageDialog(mainFrame, "Password changed successfully!");
                } else {
                    JOptionPane.showMessageDialog(mainFrame, "Password update failed.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        itmLogout.addActionListener(e -> {
            mainFrame.setVisible(false);
            txtUser.setText(""); txtPass.setText("");
            loginFrame.setVisible(true);
        });

        itmExit.addActionListener(e -> System.exit(0));

        loginFrame.setVisible(true);
    }
}