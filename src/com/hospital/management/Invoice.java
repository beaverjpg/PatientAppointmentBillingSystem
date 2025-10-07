package com.hospital.management;

public class Invoice {
    private int invoiceId;
    private Consultation consultation;
    private double totalAmount;
    private boolean isPaid;

    public Invoice(int invoiceId, Consultation consultation) {
        this.invoiceId = invoiceId;
        this.consultation = consultation;
        generate();
    }

    public void generate() {
        double consultationFee = consultation.getAppointment().getDoctor().getConsultationFee();
        double medicineCost = consultation.getPrescription().getTotalCost();
        double tax = 0.05 * (consultationFee + medicineCost);
        totalAmount = consultationFee + medicineCost + tax;
        isPaid = false;
    }

    public void markPaid() { isPaid = true; }
    public boolean isPaid() { return isPaid; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return "Invoice [ID=" + invoiceId + ", Amount=₹" + totalAmount + ", Paid=" + isPaid + "]";
    }
}
