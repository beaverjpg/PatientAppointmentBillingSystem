package com.hospital.management;

public class Consultation {
    private int consultationId;
    private Appointment appointment;
    private String diagnosis;
    private String notes;
    private Prescription prescription;

    public Consultation(int consultationId, Appointment appointment, String diagnosis, String notes, Prescription prescription) {
        this.consultationId = consultationId;
        this.appointment = appointment;
        this.diagnosis = diagnosis;
        this.notes = notes;
        this.prescription = prescription;
    }

    public Appointment getAppointment() { return appointment; }
    public Prescription getPrescription() { return prescription; }

    @Override
    public String toString() {
        return "Consultation [ID=" + consultationId + ", Diagnosis=" + diagnosis + "]";
    }
}

