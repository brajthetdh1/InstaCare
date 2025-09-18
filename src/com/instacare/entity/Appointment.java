package com.instacare.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Appointment Class
public class Appointment {
    private String appointmentId;
    private String patientId;
    private String doctorName;
    private String department;
    private LocalDateTime appointmentTime;
    private AppointmentStatus status;

    public Appointment(String patientId, String doctorName, String department, LocalDateTime appointmentTime) {
        this.appointmentId = "APT" + System.currentTimeMillis() % 100000;
        this.patientId = patientId;
        this.doctorName = doctorName;
        this.department = department;
        this.appointmentTime = appointmentTime;
        this.status = AppointmentStatus.SCHEDULED;
    }

    // Getters and Setters
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId() { return patientId; }
    public String getDoctorName() { return doctorName; }
    public String getDepartment() { return department; }
    public LocalDateTime getAppointmentTime() { return appointmentTime; }
    public AppointmentStatus getStatus() { return status; }
    public void setStatus(AppointmentStatus status) { this.status = status; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("ID: %s | Patient: %s | Doctor: %s | Dept: %s | Time: %s | Status: %s",
                appointmentId, patientId, doctorName, department,
                appointmentTime.format(formatter), status);
    }
}
