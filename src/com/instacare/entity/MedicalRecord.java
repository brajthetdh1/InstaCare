package com.instacare.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Medical Record Class
public class MedicalRecord {
    private String recordId;
    private String patientId;
    private String diagnosis;
    private String treatment;
    private String doctorName;
    private String notes;
    private LocalDateTime recordDate;

    public MedicalRecord(String patientId, String diagnosis, String treatment, String doctorName, String notes) {
        this.recordId = "REC" + System.currentTimeMillis() % 100000;
        this.patientId = patientId;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.doctorName = doctorName;
        this.notes = notes;
        this.recordDate = LocalDateTime.now();
    }

    // Getters
    public String getRecordId() { return recordId; }
    public String getPatientId() { return patientId; }
    public String getDiagnosis() { return diagnosis; }
    public String getTreatment() { return treatment; }
    public String getDoctorName() { return doctorName; }
    public String getNotes() { return notes; }
    public LocalDateTime getRecordDate() { return recordDate; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Record ID: %s | Date: %s | Doctor: %s\nDiagnosis: %s\nTreatment: %s\nNotes: %s",
                recordId, recordDate.format(formatter), doctorName, diagnosis, treatment, notes);
    }
}

