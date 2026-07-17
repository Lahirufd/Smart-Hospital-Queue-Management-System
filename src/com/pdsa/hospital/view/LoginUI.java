package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.pdsa.hospital.controller.PatientService;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.controller.ReportService;

public class LoginUI extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    // Services passed down to other UI components
    private PatientService patientService;
    private QueueService queueService;
    private ReportService reportService;

    public LoginUI(PatientService pService, QueueService qService, ReportService rService) {
        this.patientService = pService;
        this.queueService = qService;
        this.reportService = rService;

        setTitle("Smart Hospital System - Login");
        setSize(350, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 1, 10, 10));

        JPanel panelUser = new JPanel(new FlowLayout());
        panelUser.add(new JLabel("Username: "));
        txtUsername = new JTextField(15);
        panelUser.add(txtUsername);

        JPanel panelPass = new JPanel(new FlowLayout());
        panelPass.add(new JLabel("Password: "));
        txtPassword = new JPasswordField(15);
        panelPass.add(txtPassword);

        JPanel panelBtn = new JPanel(new FlowLayout());
        btnLogin = new JButton("Login");
        panelBtn.add(btnLogin);

        add(panelUser);
        add(panelPass);
        add(panelBtn);

        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                if (username.equals("admin") && password.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "Login Successful!");
                    dispose(); // Close login window
                    new DashboardUI(patientService, queueService, reportService).setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}