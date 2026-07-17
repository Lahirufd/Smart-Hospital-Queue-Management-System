package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.datastructure.DoublyNode;
import com.pdsa.hospital.model.Patient;

public class HistoryUI extends JFrame {
    private JTextArea txtHistory;
    private QueueService queueService;

    public HistoryUI(QueueService qService) {
        this.queueService = qService;
        setTitle("Completed Consultations Record");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        txtHistory = new JTextArea();
        txtHistory.setEditable(false);
        add(new JScrollPane(txtHistory), BorderLayout.CENTER);

        // Display contents in order from head to tail
        StringBuilder sb = new StringBuilder();
        sb.append("====== PATIENT RECORD HISTORY ======\n");
        DoublyNode<Patient> current = queueService.getHistoryList().getHead();
        if (current == null) {
            sb.append("No historical logs recorded yet.");
        }
        while (current != null) {
            sb.append("Served -> ID: ").append(current.data.getPatientId())
                    .append(" | ").append(current.data.getPatientName())
                    .append(" | Doctor: ").append(current.data.getDoctorName()).append("\n");
            current = current.next;
        }
        txtHistory.setText(sb.toString());
    }
}