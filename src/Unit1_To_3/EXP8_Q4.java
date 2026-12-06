package Unit1_To_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EXP8_Q4 extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JCheckBox rememberMeBox, notificationsBox;
    private JButton loginButton;

    public EXP8_Q4() {
        setTitle("User Login & Preferences");
        setSize(380, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 8, 8));

        add(new JLabel("  Username:"));
        usernameField = new JTextField();
        add(usernameField);

        add(new JLabel("  Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        rememberMeBox = new JCheckBox("Remember Me");
        notificationsBox = new JCheckBox("Receive Notifications");
        add(rememberMeBox);
        add(notificationsBox);

        add(new JLabel("")); // spacer
        loginButton = new JButton("Login");
        add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());
                boolean remember = rememberMeBox.isSelected();
                boolean notify = notificationsBox.isSelected();

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(EXP8_Q4.this,
                            "Username or password cannot be empty.",
                            "Validation Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                String message = "Login Successful!\n"
                        + "Welcome, " + username + "!\n"
                        + "Remember Me: " + (remember ? "Yes" : "No") + "\n"
                        + "Notifications: " + (notify ? "Enabled" : "Disabled");

                JOptionPane.showMessageDialog(EXP8_Q4.this, message, "Login Status", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EXP8_Q4().setVisible(true));
    }
}