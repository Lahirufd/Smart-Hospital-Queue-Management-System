package com.pdsa.hospital.controller;

import com.pdsa.hospital.datastructure.MyQueue;
import com.pdsa.hospital.datastructure.MaxHeap;
import com.pdsa.hospital.datastructure.MyStack;
import com.pdsa.hospital.datastructure.DoublyLinkedList;
import com.pdsa.hospital.model.Patient;

public class QueueService {
    private MyQueue<Patient> regularQueue;
    private MaxHeap emergencyHeap;
    private MyStack<Patient> cancelledAppointments;
    private DoublyLinkedList<Patient> historyList;

    private int totalPatientsServed;
    private int counter;

    public QueueService() {
        this.regularQueue = new MyQueue<>();
        this.emergencyHeap = new MaxHeap(100); // Max capacity of 100 emergencies
        this.cancelledAppointments = new MyStack<>();
        this.historyList = new DoublyLinkedList<>();
        this.totalPatientsServed = 0;
        this.counter = 1;
    }

    // Add a patient to the system
    public void addPatientToQueue(Patient patient) {
        patient.setQueueNumber(counter++);
        if (patient.isEmergency()) {
            emergencyHeap.insert(patient);
        } else {
            regularQueue.enqueue(patient);
        }
    }

    // Call the next patient (Emergency cases always come first!)
    public Patient serveNextPatient() {
        Patient nextPatient = null;

        if (!emergencyHeap.isEmpty()) {
            nextPatient = emergencyHeap.extractMax();
        } else if (!regularQueue.isEmpty()) {
            nextPatient = regularQueue.dequeue();
        }

        if (nextPatient != null) {
            historyList.addLast(nextPatient); // Store in completed history [cite: 40, 58]
            totalPatientsServed++;
        }

        return nextPatient;
    }

    // Cancel an appointment (Pushes to Stack)
    public void cancelAppointment(Patient patient) {
        cancelledAppointments.push(patient);
    }

    // Undo the last cancelled appointment (Pops from Stack)
    public Patient undoCancellation() {
        Patient restoredPatient = cancelledAppointments.pop();
        if (restoredPatient != null) {
            // Put them back in their respective queue
            if (restoredPatient.isEmergency()) {
                emergencyHeap.insert(restoredPatient);
            } else {
                regularQueue.enqueue(restoredPatient);
            }
        }
        return restoredPatient;
    }

    // Getters for UI display
    public MyQueue<Patient> getRegularQueue() {
        return regularQueue;
    }

    public MaxHeap getEmergencyHeap() {
        return emergencyHeap;
    }

    public DoublyLinkedList<Patient> getHistoryList() {
        return historyList;
    }

    public int getTotalPatientsServed() {
        return totalPatientsServed;
    }
}