package com.hospital.management;

import java.time.LocalDate;

public class Payment {
    private int paymentId;
    private Invoice invoice;
    private double amountPaid;
    private LocalDate paymentDate;

    public Payment(int paymentId, Invoice invoice, double amountPaid) {
        this.paymentId = paymentId;
        this.invoice = invoice;
        this.amountPaid = amountPaid;
        this.paymentDate = LocalDate.now();
        makePayment();
    }

    private void makePayment() {
        if (amountPaid >= invoice.getTotalAmount()) {
            invoice.markPaid();
        }
    }

    @Override
    public String toString() {
        return "Payment [ID=" + paymentId + ", Amount=₹" + amountPaid + ", Date=" + paymentDate + ", Paid=" + invoice.isPaid() + "]";
    }
}
