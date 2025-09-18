package com.instacare;

import com.instacare.entity.*;

import java.time.LocalDateTime;
import java.util.Scanner;


public class HealthcareSystem {
    public static void main(String[] args) {
        HospitalManagementSystem hms = new HospitalManagementSystem();
        Scanner scanner = new Scanner(System.in);

        // Sample data
        hms.initializeSampleData();

        System.out.println("=== Healthcare Patient Management System ===");

        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    registerPatient(hms, scanner);
                    break;
                case 2:
                    scheduleAppointment(hms, scanner);
                    break;
                case 3:
                    addMedicalRecord(hms, scanner);
                    break;
                case 4:
                    viewPatientHistory(hms, scanner);
                    break;
                case 5:
                    viewAllPatients(hms);
                    break;
                case 6:
                    viewAppointments(hms);
                    break;
                case 7:
                    prescribeMedication(hms, scanner);
                    break;
                case 8:
                    generateBill(hms, scanner);
                    break;
                case 9:
                    System.out.println("Thank you for using Healthcare Management System!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== Main Menu ===");
        System.out.println("1. Register New Patient");
        System.out.println("2. Schedule Appointment");
        System.out.println("3. Add Medical Record");
        System.out.println("4. View Patient History");
        System.out.println("5. View All Patients");
        System.out.println("6. View Appointments");
        System.out.println("7. Prescribe Medication");
        System.out.println("8. Generate Bill");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void registerPatient(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter gender (M/F/Other): ");
        String gender = scanner.nextLine();
        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        System.out.print("Enter emergency contact: ");
        String emergencyContact = scanner.nextLine();

        Patient patient = new Patient(name, age, gender, contact, address, emergencyContact);
        hms.registerPatient(patient);
        System.out.println("Patient registered successfully! Patient ID: " + patient.getPatientId());
    }

    private static void scheduleAppointment(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter doctor name: ");
        String doctorName = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        String dateStr = scanner.nextLine();
        System.out.print("Enter appointment time (HH:MM): ");
        String timeStr = scanner.nextLine();

        try {
            LocalDateTime appointmentTime = LocalDateTime.parse(dateStr + "T" + timeStr + ":00");
            Appointment appointment = new Appointment(patientId, doctorName, department, appointmentTime);
            hms.scheduleAppointment(appointment);
            System.out.println("Appointment scheduled successfully!");
        } catch (Exception e) {
            System.out.println("Invalid date/time format. Please try again.");
        }
    }

    private static void addMedicalRecord(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter diagnosis: ");
        String diagnosis = scanner.nextLine();
        System.out.print("Enter treatment: ");
        String treatment = scanner.nextLine();
        System.out.print("Enter doctor name: ");
        String doctorName = scanner.nextLine();
        System.out.print("Enter notes: ");
        String notes = scanner.nextLine();

        MedicalRecord record = new MedicalRecord(patientId, diagnosis, treatment, doctorName, notes);
        hms.addMedicalRecord(record);
        System.out.println("Medical record added successfully!");
    }

    private static void viewPatientHistory(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        hms.displayPatientHistory(patientId);
    }

    private static void viewAllPatients(HospitalManagementSystem hms) {
        hms.displayAllPatients();
    }

    private static void viewAppointments(HospitalManagementSystem hms) {
        hms.displayAllAppointments();
    }

    private static void prescribeMedication(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter medication name: ");
        String medicationName = scanner.nextLine();
        System.out.print("Enter dosage: ");
        String dosage = scanner.nextLine();
        System.out.print("Enter frequency: ");
        String frequency = scanner.nextLine();
        System.out.print("Enter duration (days): ");
        int duration = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter doctor name: ");
        String doctorName = scanner.nextLine();

        Prescription prescription = new Prescription(patientId, medicationName, dosage, frequency, duration, doctorName);
        hms.addPrescription(prescription);
        System.out.println("Prescription added successfully!");
    }

    private static void generateBill(HospitalManagementSystem hms, Scanner scanner) {
        System.out.print("Enter patient ID: ");
        String patientId = scanner.nextLine();
        System.out.print("Enter consultation fee: ");
        double consultationFee = scanner.nextDouble();
        System.out.print("Enter medication cost: ");
        double medicationCost = scanner.nextDouble();
        System.out.print("Enter test charges: ");
        double testCharges = scanner.nextDouble();
        scanner.nextLine();

        Bill bill = new Bill(patientId, consultationFee, medicationCost, testCharges);
        hms.generateBill(bill);
        System.out.println("Bill generated successfully!");
    }
}
