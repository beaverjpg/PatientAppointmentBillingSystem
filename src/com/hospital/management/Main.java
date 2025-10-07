package com.hospital.management;

import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    private static ArrayList<Appointment> appointments = new ArrayList<>();
    private static ArrayList<Invoice> invoices = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n=== PATIENT APPOINTMENT & BILLING SYSTEM ===");
            System.out.println("1. Add Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment");
            System.out.println("4. Record Consultation");
            System.out.println("5. Generate Invoice");
            System.out.println("6. Record Payment");
            System.out.println("7. List Appointments");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> addDoctor();
                case 3 -> scheduleAppointment();
                case 4 -> recordConsultation();
                case 5 -> generateInvoice();
                case 6 -> recordPayment();
                case 7 -> listAppointments();
                case 8 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 8);
    }

    private static void addPatient() {
        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Contact: ");
        String contact = sc.nextLine();
        patients.add(new Patient(id, name, age, contact));
        System.out.println("Patient added successfully!");
    }

    private static void addDoctor() {
        System.out.print("Enter Doctor ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Specialization: ");
        String spec = sc.nextLine();
        System.out.print("Enter Consultation Fee: ");
        double fee = sc.nextDouble();
        doctors.add(new Doctor(id, name, spec, fee));
        System.out.println("Doctor added successfully!");
    }

    private static void scheduleAppointment() {
        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Patient ID: ");
        int pid = sc.nextInt();
        System.out.print("Enter Doctor ID: ");
        int did = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Date (dd/mm/yyyy): ");
        String date = sc.nextLine();

        Patient p = patients.stream().filter(x -> x.getPatientId() == pid).findFirst().orElse(null);
        Doctor d = doctors.stream().filter(x -> x.getDoctorId() == did).findFirst().orElse(null);

        if (p != null && d != null) {
            appointments.add(new Appointment(id, p, d, date));
            System.out.println("Appointment scheduled successfully!");
        } else {
            System.out.println("Invalid Patient or Doctor ID!");
        }
    }

    private static void recordConsultation() {
        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt(); sc.nextLine();
        Appointment appt = appointments.stream().filter(a -> a.getAppointmentId() == id).findFirst().orElse(null);

        if (appt != null && appt.getStatus().equals("Scheduled")) {
            System.out.print("Enter Diagnosis: ");
            String diag = sc.nextLine();
            System.out.print("Enter Notes: ");
            String notes = sc.nextLine();

            Prescription pres = new Prescription();
            System.out.print("Enter medicine name (or 'done' to finish): ");
            String med;
            while (!(med = sc.nextLine()).equalsIgnoreCase("done")) {
                System.out.print("Enter medicine price: ");
                double price = sc.nextDouble(); sc.nextLine();
                pres.addMedicine(med, price);
                System.out.print("Enter next medicine (or 'done'): ");
            }

            Consultation c = new Consultation(id, appt, diag, notes, pres);
            appt.completeAppointment();
            System.out.println("Consultation recorded:\n" + c);
        } else {
            System.out.println("Appointment not found or already completed!");
        }
    }

    private static void generateInvoice() {
        System.out.print("Enter Appointment ID: ");
        int id = sc.nextInt();
        Appointment appt = appointments.stream().filter(a -> a.getAppointmentId() == id).findFirst().orElse(null);

        if (appt != null && appt.getStatus().equals("Completed")) {
            Prescription pres = new Prescription();
            pres.addMedicine("Default", 0);
            Consultation consult = new Consultation(id, appt, "Diagnosis Info", "Notes", pres);
            Invoice inv = new Invoice(id, consult);
            invoices.add(inv);
            System.out.println("Invoice generated:\n" + inv);
        } else {
            System.out.println("Appointment must be completed first!");
        }
    }

    private static void recordPayment() {
        System.out.print("Enter Invoice ID: ");
        int id = sc.nextInt();
        Invoice inv = invoices.stream().filter(i -> i.toString().contains("ID=" + id)).findFirst().orElse(null);
        if (inv != null && !inv.isPaid()) {
            System.out.print("Enter Payment Amount: ");
            double amt = sc.nextDouble();
            Payment pay = new Payment(id, inv, amt);
            System.out.println("Payment recorded:\n" + pay);
        } else {
            System.out.println("Invoice not found or already paid!");
        }
    }

    private static void listAppointments() {
        System.out.println("\n--- Appointments ---");
        for (Appointment a : appointments) {
            System.out.println(a);
        }
    }
}
