package com.instacare.entity;

import java.time.LocalDate;
import java.util.*;
// Patient Class
public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String contactNumber;
    private String address;
    private String emergencyContact;
    private LocalDate registrationDate;

    public Patient(String name, int age, String gender, String contactNumber, String address, String emergencyContact) {
        this.patientId = generatePatientId();
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.registrationDate = LocalDate.now();
    }

    private String generatePatientId() {
        return "PAT" + System.currentTimeMillis() % 100000;
    }

    // Getters and Setters
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getContactNumber() { return contactNumber; }
    public String getAddress() { return address; }
    public String getEmergencyContact() { return emergencyContact; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public String toString() {
        return String.format("Patient ID: %s | Name: %s | Age: %d | Gender: %s | Contact: %s",
                patientId, name, age, gender, contactNumber);
    }
}
