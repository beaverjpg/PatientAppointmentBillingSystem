package com.hospital.management;

public class Appointment {
	private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String date;
    private String status; // Scheduled, Completed

    public Appointment(int appointmentId, Patient patient, Doctor doctor, String date) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.date = date;
        this.status = "Scheduled";
    }

    public void completeAppointment() {
        this.status = "Completed";
    }

    public int getAppointmentId() { return appointmentId; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "Appointment [ID=" + appointmentId + ", Patient=" + patient.getName() +
               ", Doctor=" + doctor.getName() + ", Date=" + date + ", Status=" + status + "]";
    }

}
