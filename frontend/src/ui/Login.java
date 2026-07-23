package ui;

import javax.swing.*;
import java.awt.event.*;

public class Login implements ActionListener {

    JFrame frame;
    JLabel title, userLabel, passLabel;
    JTextField userField;
    JPasswordField passField;
    JButton loginButton;

    public Login() {

        frame = new JFrame("Hospital Management System");

        title = new JLabel("Hospital Management System");
        title.setBounds(90, 30, 250, 30);

        userLabel = new JLabel("Username");
        userLabel.setBounds(50, 90, 80, 25);

        userField = new JTextField();
        userField.setBounds(150, 90, 150, 25);

        passLabel = new JLabel("Password");
        passLabel.setBounds(50, 140, 80, 25);

        passField = new JPasswordField();
        passField.setBounds(150, 140, 150, 25);

        loginButton = new JButton("Login");
        loginButton.setBounds(130, 210, 100, 30);

        loginButton.addActionListener(this);

        frame.add(title);
        frame.add(userLabel);
        frame.add(userField);
        frame.add(passLabel);
        frame.add(passField);
        frame.add(loginButton);

        frame.setSize(400,350);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String username = userField.getText();
        String password = String.valueOf(passField.getPassword());

        if(username.equals("admin") && password.equals("admin")) {
            JOptionPane.showMessageDialog(frame,"Login Successful");
            frame.dispose();
            new Dashboard();
        }
        else {
            JOptionPane.showMessageDialog(frame,"Invalid Username or Password");
        }
    }
}