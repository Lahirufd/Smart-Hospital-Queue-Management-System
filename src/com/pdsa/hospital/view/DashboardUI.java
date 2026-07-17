package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.pdsa.hospital.controller.PatientService;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.controller.ReportService;

public class DashboardUI extends JFrame {
    private PatientService patientService;
    private QueueService queueService;
    private ReportService reportService;

    public DashboardUI(PatientService pService, QueueService qService, ReportService rService) {
        this.patientService = pService;
        this.queueService = qService;
        this.reportService = rService;

        setTitle("Smart Hospital - Main Dashboard");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitle = new JLabel("Smart Hospital Management Control Center", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(lblTitle, BorderLayout.NORTH);

        JPanel panelGrid = new JPanel(new GridLayout(3, 2, 15, 15));
        panelGrid.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        JButton btnRegister = new JButton("Register Patient");
        JButton btnQueue = new JButton("Manage Queue");
        JButton btnSearch = new JButton("Search Patient");
        JButton btnHistory = new JButton("Patient History");
        JButton btnReport = new JButton("Daily Report");
        JButton btnLogout = new JButton("Logout");

        panelGrid.add(btnRegister);
        panelGrid.add(btnQueue);
        panelGrid.add(btnSearch);
        panelGrid.add(btnHistory);
        panelGrid.add(btnReport);
        panelGrid.add(btnLogout);
        add(panelGrid, BorderLayout.CENTER);

        // Action Listeners to connect screens
        btnRegister.addActionListener(e -> new RegisterPatientUI(patientService, queueService).setVisible(true));
        btnQueue.addActionListener(e -> new QueueUI(queueService).setVisible(true));
        btnSearch.addActionListener(e -> new SearchPatientUI(patientService).setVisible(true));
        btnHistory.addActionListener(e -> new HistoryUI(queueService).setVisible(true));
        btnReport.addActionListener(e -> new ReportUI(queueService, reportService).setVisible(true));

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginUI(patientService, queueService, reportService).setVisible(true);
        });
    }
}