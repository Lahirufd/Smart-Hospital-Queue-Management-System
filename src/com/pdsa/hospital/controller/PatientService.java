package com.pdsa.hospital.controller;

import com.pdsa.hospital.datastructure.BinarySearchTree;
import com.pdsa.hospital.model.Patient;

public class PatientService {
    private BinarySearchTree patientRegistry;

    public PatientService() {
        this.patientRegistry = new BinarySearchTree();
    }

    // Register patient into the master index BST
    public void registerPatientRecord(Patient patient) {
        patientRegistry.insert(patient);
    }

    // Quickly search a patient by ID using BST
    public Patient findPatientById(int patientId) {
        return patientRegistry.search(patientId);
    }
}