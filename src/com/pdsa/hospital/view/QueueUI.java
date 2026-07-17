package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.datastructure.Node;
import com.pdsa.hospital.model.Patient;

public class QueueUI extends JFrame {
    private JTextArea txtQueueDisplay;
    private JButton btnServe, btnCancel, btnUndo;
    private QueueService queueService;

    public QueueUI(QueueService qService) {
        this.queueService = qService;

        setTitle("Live Queue Management");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        txtQueueDisplay = new JTextArea();
        txtQueueDisplay.setEditable(false);
        txtQueueDisplay.setFont(new Font("Monospaced", Font.PLAIN, 13));
        add(new JScrollPane(txtQueueDisplay), BorderLayout.CENTER);

        JPanel panelButtons = new JPanel(new GridLayout(1, 3, 10, 10));
        btnServe = new JButton("Serve Next");
        btnCancel = new JButton("Cancel Current");
        btnUndo = new JButton("Undo Cancel");

        panelButtons.add(btnServe);
        panelButtons.add(btnCancel);
        panelButtons.add(btnUndo);
        add(panelButtons, BorderLayout.SOUTH);

        refreshQueueView();

        // Serve next patient
        btnServe.addActionListener(e -> {
            Patient served = queueService.serveNextPatient();
            if (served != null) {
                JOptionPane.showMessageDialog(this, "Now Serving:\n" + served.getPatientName() + " (Queue #" + served.getQueueNumber() + ")");
            } else {
                JOptionPane.showMessageDialog(this, "No patients in queue.");
            }
            refreshQueueView();
        });

        // Cancel an appointment manually (removes from front if normal queue is used)
        btnCancel.addActionListener(e -> {
            Patient toCancel = queueService.getRegularQueue().dequeue();
            if (toCancel != null) {
                queueService.cancelAppointment(toCancel);
                JOptionPane.showMessageDialog(this, "Cancelled: " + toCancel.getPatientName());
            } else {
                JOptionPane.showMessageDialog(this, "No standard appointments to cancel.");
            }
            refreshQueueView();
        });

        // Undo Cancellation using Custom Stack structure
        btnUndo.addActionListener(e -> {
            Patient restored = queueService.undoCancellation();
            if (restored != null) {
                JOptionPane.showMessageDialog(this, "Restored back to line: " + restored.getPatientName());
            } else {
                JOptionPane.showMessageDialog(this, "No actions found to undo!");
            }
            refreshQueueView();
        });
    }

    private void refreshQueueView() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== CRITICAL EMERGENCY PATIENTS (HEAP) ===\n");
        for (Patient p : queueService.getEmergencyHeap().getHeapElements()) {
            sb.append("[EMERGENCY] Q-#").append(p.getQueueNumber()).append(" | ").append(p.getPatientName()).append("\n");
        }

        sb.append("\n=== REGULAR PATIENTS (FIFO QUEUE) ===\n");
        Node<Patient> current = queueService.getRegularQueue().getFront();
        while (current != null) {
            sb.append("Q-#").append(current.data.getQueueNumber()).append(" | ").append(current.data.getPatientName()).append("\n");
            current = current.next;
        }

        txtQueueDisplay.setText(sb.toString());
    }
}