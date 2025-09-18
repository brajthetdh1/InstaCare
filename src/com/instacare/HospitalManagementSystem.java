package com.instacare;


import com.instacare.entity.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Hospital Management System Class
class HospitalManagementSystem {
    private Map<String, Patient> patients;
    private List<Appointment> appointments;
    private List<MedicalRecord> medicalRecords;
    private List<Prescription> prescriptions;
    private List<Bill> bills;

    public HospitalManagementSystem() {
        this.patients = new HashMap<>();
        this.appointments = new ArrayList<>();
        this.medicalRecords = new ArrayList<>();
        this.prescriptions = new ArrayList<>();
        this.bills = new ArrayList<>();
    }

    public void registerPatient(Patient patient) {
        patients.put(patient.getPatientId(), patient);
    }

    public void scheduleAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public void addMedicalRecord(MedicalRecord record) {
        medicalRecords.add(record);
    }

    public void addPrescription(Prescription prescription) {
        prescriptions.add(prescription);
    }

    public void generateBill(Bill bill) {
        bills.add(bill);
    }

    public void displayPatientHistory(String patientId) {
        Patient patient = patients.get(patientId);
        if (patient == null) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.println("\n=== Patient History ===");
        System.out.println("Patient Info: " + patient);

        System.out.println("\n--- Medical Records ---");
        medicalRecords.stream()
                .filter(r -> r.getPatientId().equals(patientId))
                .forEach(r -> System.out.println(r + "\n"));

        System.out.println("--- Prescriptions ---");
        prescriptions.stream()
                .filter(p -> p.getPatientId().equals(patientId))
                .forEach(p -> System.out.println(p + "\n"));

        System.out.println("--- Appointments ---");
        appointments.stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .forEach(a -> System.out.println(a));

        System.out.println("--- Bills ---");
        bills.stream()
                .filter(b -> b.getPatientId().equals(patientId))
                .forEach(b -> System.out.println(b + "\n"));
    }

    public void displayAllPatients() {
        System.out.println("\n=== All Registered Patients ===");
        if (patients.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        patients.values().forEach(System.out::println);
    }

    public void displayAllAppointments() {
        System.out.println("\n=== All Appointments ===");
        if (appointments.isEmpty()) {
            System.out.println("No appointments scheduled.");
            return;
        }
        appointments.forEach(System.out::println);
    }

    public void initializeSampleData() {
        // Sample patients
        Patient p1 = new Patient("John Smith", 35, "M", "123-456-7890", "123 Main St", "Jane Smith");
        Patient p2 = new Patient("Alice Johnson", 28, "F", "987-654-3210", "456 Oak Ave", "Bob Johnson");

        registerPatient(p1);
        registerPatient(p2);

        // Sample appointments
        Appointment apt1 = new Appointment(p1.getPatientId(), "Dr. Brown", "Cardiology", LocalDateTime.now().plusDays(1));
        Appointment apt2 = new Appointment(p2.getPatientId(), "Dr. White", "General Medicine", LocalDateTime.now().plusDays(2));

        scheduleAppointment(apt1);
        scheduleAppointment(apt2);

        // Sample medical records
        MedicalRecord rec1 = new MedicalRecord(p1.getPatientId(), "Hypertension", "Medication and lifestyle changes", "Dr. Brown", "Patient advised to monitor blood pressure daily");
        addMedicalRecord(rec1);

        System.out.println("Sample data initialized successfully!");
    }
}