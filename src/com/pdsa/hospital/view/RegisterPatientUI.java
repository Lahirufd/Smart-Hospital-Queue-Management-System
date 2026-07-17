package com.pdsa.hospital.view;

import javax.swing.*;
import java.awt.*;
import com.pdsa.hospital.controller.PatientService;
import com.pdsa.hospital.controller.QueueService;
import com.pdsa.hospital.database.Database;
import com.pdsa.hospital.model.Doctor;
import com.pdsa.hospital.model.Patient;

public class RegisterPatientUI extends JFrame {
    private JTextField txtId, txtName, txtAge, txtContact, txtGender;
    private JComboBox<Doctor> comboDoctors;
    private JCheckBox chkEmergency;
    private JButton btnSave;

    public RegisterPatientUI(PatientService patientService, QueueService queueService) {
        setTitle("Register New Patient");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8, 2, 10, 10));

        add(new JLabel("  Patient ID:"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("  Patient Name:"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("  Age:"));
        txtAge = new JTextField();
        add(txtAge);

        add(new JLabel("  Gender:"));
        txtGender = new JTextField();
        add(txtGender);

        add(new JLabel("  Contact Number:"));
        txtContact = new JTextField();
        add(txtContact);

        add(new JLabel("  Select Doctor:"));
        comboDoctors = new JComboBox<>();
        // Load doctors dynamically from our In-Memory Database!
        for (Doctor doc : Database.getInstance().getDoctors()) {
            comboDoctors.addItem(doc);
        }
        add(comboDoctors);

        add(new JLabel("  Emergency Case?"));
        chkEmergency = new JCheckBox("Yes");
        add(chkEmergency);

        btnSave = new JButton("Register & Queue");
        add(new JLabel("")); // Empty space holder
        add(btnSave);

        btnSave.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText().trim());
                String name = txtName.getText().trim();
                int age = Integer.parseInt(txtAge.getText().trim());
                String gender = txtGender.getText().trim();
                String contact = txtContact.getText().trim();
                Doctor selectedDoc = (Doctor) comboDoctors.getSelectedItem();
                boolean isEmergency = chkEmergency.isSelected();

                Patient newPatient = new Patient(id, name, age, gender, contact, selectedDoc.getDoctorName(), isEmergency, 0);

                // Save to BST registry and place into queue processing
                patientService.registerPatientRecord(newPatient);
                queueService.addPatientToQueue(newPatient);

                JOptionPane.showMessageDialog(this, "Patient successfully added!\nQueue Number Assigned: " + newPatient.getQueueNumber());
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please verify inputs are valid!", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}