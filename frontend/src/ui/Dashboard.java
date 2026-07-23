package ui;

import java.awt.event.*;
import javax.swing.*;

public class Dashboard implements ActionListener {

    JFrame frame;

    JButton patientButton;
    JButton doctorButton;
    JButton appointmentButton;
    JButton billingButton;
    JButton logoutButton;

    JLabel title;

    public Dashboard() {

        frame = new JFrame("Dashboard");

        title = new JLabel("Hospital Management System");
        title.setBounds(110, 20, 250, 30);

        patientButton = new JButton("Patient");
        patientButton.setBounds(60, 80, 130, 45);

        doctorButton = new JButton("Doctor");
        doctorButton.setBounds(220, 80, 130, 45);

        appointmentButton = new JButton("Appointment");
        appointmentButton.setBounds(60, 150, 130, 45);

        billingButton = new JButton("Billing");
        billingButton.setBounds(220, 150, 130, 45);

        logoutButton = new JButton("Logout");
        logoutButton.setBounds(140, 230, 130, 45);

        patientButton.addActionListener(this);
        doctorButton.addActionListener(this);
        appointmentButton.addActionListener(this);
        billingButton.addActionListener(this);
        logoutButton.addActionListener(this);

        frame.add(title);
        frame.add(patientButton);
        frame.add(doctorButton);
        frame.add(appointmentButton);
        frame.add(billingButton);
        frame.add(logoutButton);

        frame.setSize(430, 360);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == patientButton) {
            frame.dispose();
            new Patient();
        }

        else if (e.getSource() == doctorButton) {
            frame.dispose();
            new Doctor();
        }

        else if (e.getSource() == appointmentButton) {
            frame.dispose();
            new Appointment();
        }

        else if (e.getSource() == billingButton) {
            frame.dispose();
            new Billing();
        }

        else if (e.getSource() == logoutButton) {
            frame.dispose();
            new Login();
        }
    }
}