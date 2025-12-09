package ui;

import util.NavigationManager;

import javax.swing.*;
import java.awt.*;

public class LoginPage extends JPanel {
    JTextField userField = new JTextField();
    JPasswordField passField = new JPasswordField();
    private int attempts = 3;
    private final String VALID_USER = "admin";
    private final String VALID_PASS = "1234";

    public LoginPage(NavigationManager nav) {
        setLayout(null);

        JLabel title = new JLabel("Welcome!");
        title.setFont(new Font("Arial", Font.BOLD, 35));
        title.setBounds(50, 30, 400, 70);
        title.setHorizontalAlignment(JLabel.CENTER);
        add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 18));
        userLabel.setBounds(100, 150, 100, 30);
        add(userLabel);

        userField.setBounds(220, 150, 150, 30);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.BOLD, 18));
        passLabel.setBounds(100, 190, 100, 30);
        add(passLabel);

        JCheckBox showPass = new JCheckBox("Show Password");
        showPass.setBounds(220, 220, 150, 30);
        add(showPass);

        passField.setBounds(220, 190, 150, 30);
        passField.setEchoChar(showPass.isSelected() ? (char)0 : '*');
        add(passField);

        showPass.addActionListener(e -> {
            passField.setEchoChar(showPass.isSelected() ? (char)0 : '*');
        });

        JButton loginBtn = new JButton("LOGIN");
        loginBtn.setBounds(200, 280, 100, 40);
        add(loginBtn);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = String.valueOf(passField.getPassword());

            if (user.equals(VALID_USER) && pass.equals(VALID_PASS)) {
                JOptionPane.showMessageDialog(nav.getMainFrame(),
                        "Login Successful!", "ACCESS GRANTED",
                        JOptionPane.INFORMATION_MESSAGE);

                nav.resize(900, 600);
                nav.navigate("menu");
                return;
            }

            attempts--;
            if (attempts > 0) {
                JOptionPane.showMessageDialog(nav.getMainFrame(),
                        "Invalid login. Attempts left: " + attempts,
                        "ERROR", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(nav.getMainFrame(),
                        "No attempts left. Closing program.",
                        "ACCESS DENIED", JOptionPane.ERROR_MESSAGE);
                System.exit(0);
            }
        });

    }
    public void reset() {
        attempts = 3;
        userField.setText("");
        passField.setText("");
        passField.setEchoChar('*');
    }
}
