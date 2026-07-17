package com.pdsa.hospital.database;

import com.pdsa.hospital.model.Doctor;
import java.util.ArrayList;
import java.util.List;

public class Database {
    // Singleton Instance
    private static Database instance;

    // In-memory lists acting as our tables
    private List<Doctor> doctors;

    private Database() {
        doctors = new ArrayList<>();
        initializeDummyData();
    }

    public static synchronized Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public List<Doctor> getDoctors() {
        return doctors;
    }

    private void initializeDummyData() {
        // Pre-populating some doctors into our system
        doctors.add(new Doctor(101, "Dr. Ashini", "Cardiologist", "Room A1"));
        doctors.add(new Doctor(102, "Dr. Adams", "Pediatrician", "Room B3"));
        doctors.add(new Doctor(103, "Dr. Baker", "Neurologist", "Room C2"));
    }
}