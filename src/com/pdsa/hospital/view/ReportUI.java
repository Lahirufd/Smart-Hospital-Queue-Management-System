package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.controller.ReportService;

public class ReportUI extends JFrame {
    public ReportUI(QueueService qService, ReportService rService) {
        setTitle("System Operational Analytics");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JTextArea txtReport = new JTextArea();
        txtReport.setEditable(false);
        txtReport.setFont(new Font("Monospaced", Font.BOLD, 14));
        add(new JScrollPane(txtReport), BorderLayout.CENTER);

        // Fetching text generated from logic layer
        String dailyReport = rService.generateDailyReport(qService);
        txtReport.setText(dailyReport);
    }
}