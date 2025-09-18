package com.instacare.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Bill Class
public class Bill {
    private String billId;
    private String patientId;
    private double consultationFee;
    private double medicationCost;
    private double testCharges;
    private double totalAmount;
    private LocalDateTime billDate;

    public Bill(String patientId, double consultationFee, double medicationCost, double testCharges) {
        this.billId = "BILL" + System.currentTimeMillis() % 100000;
        this.patientId = patientId;
        this.consultationFee = consultationFee;
        this.medicationCost = medicationCost;
        this.testCharges = testCharges;
        this.totalAmount = consultationFee + medicationCost + testCharges;
        this.billDate = LocalDateTime.now();
    }

    // Getters
    public String getBillId() { return billId; }
    public String getPatientId() { return patientId; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getBillDate() { return billDate; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Bill ID: %s | Patient ID: %s | Date: %s\nConsultation: $%.2f | Medication: $%.2f | Tests: $%.2f\nTotal Amount: $%.2f",
                billId, patientId, billDate.format(formatter), consultationFee, medicationCost, testCharges, totalAmount);
    }
}
