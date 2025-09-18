package com.instacare.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Prescription Class
public class Prescription {
    private String prescriptionId;
    private String patientId;
    private String medicationName;
    private String dosage;
    private String frequency;
    private int duration;
    private String doctorName;
    private LocalDateTime prescriptionDate;

    public Prescription(String patientId, String medicationName, String dosage, String frequency, int duration, String doctorName) {
        this.prescriptionId = "PRE" + System.currentTimeMillis() % 100000;
        this.patientId = patientId;
        this.medicationName = medicationName;
        this.dosage = dosage;
        this.frequency = frequency;
        this.duration = duration;
        this.doctorName = doctorName;
        this.prescriptionDate = LocalDateTime.now();
    }

    // Getters
    public String getPrescriptionId() { return prescriptionId; }
    public String getPatientId() { return patientId; }
    public String getMedicationName() { return medicationName; }
    public String getDosage() { return dosage; }
    public String getFrequency() { return frequency; }
    public int getDuration() { return duration; }
    public String getDoctorName() { return doctorName; }
    public LocalDateTime getPrescriptionDate() { return prescriptionDate; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Prescription ID: %s | Date: %s | Doctor: %s\nMedication: %s | Dosage: %s | Frequency: %s | Duration: %d days",
                prescriptionId, prescriptionDate.format(formatter), doctorName, medicationName, dosage, frequency, duration);
    }
}