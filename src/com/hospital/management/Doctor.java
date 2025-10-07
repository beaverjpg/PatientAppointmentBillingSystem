package com.hospital.management;

public class Doctor {
	private int doctorId;
    private String name;
    private String specialization;
    private double consultationFee;

    public Doctor(int doctorId, String name, String specialization, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public int getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }

    @Override
    public String toString() {
        return "Doctor [ID=" + doctorId + ", Name=" + name + ", Spec=" + specialization +
               ", Fee=" + consultationFee + "]";
    }

}
