package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import com.pdsa.hospital.controller.PatientService;
import com.pdsa.hospital.model.Patient;

public class SearchPatientUI extends JFrame {
    private JTextField txtSearchId;
    private JTextArea txtResult;
    private JButton btnSearch;

    public SearchPatientUI(PatientService patientService) {
        setTitle("Search Master Index");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        JPanel northPanel = new JPanel(new FlowLayout());
        northPanel.add(new JLabel("Enter Patient ID:"));
        txtSearchId = new JTextField(10);
        btnSearch = new JButton("Search");
        northPanel.add(txtSearchId);
        northPanel.add(btnSearch);
        add(northPanel, BorderLayout.NORTH);

        txtResult = new JTextArea();
        txtResult.setEditable(false);
        add(new JScrollPane(txtResult), BorderLayout.CENTER);

        btnSearch.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtSearchId.getText().trim());
                Patient found = patientService.findPatientById(id);
                if (found != null) {
                    txtResult.setText(found.toString());
                } else {
                    txtResult.setText("No patient record found matching ID: " + id);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID.");
            }
        });
    }
}