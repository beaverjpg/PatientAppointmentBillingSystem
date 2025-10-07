package com.hospital.management;

import java.util.ArrayList;

public class Prescription {
    private ArrayList<String> medicines = new ArrayList<>();
    private double cost;

    public void addMedicine(String medicine, double price) {
        medicines.add(medicine);
        cost += price;
    }

    public double getTotalCost() { return cost; }

    @Override
    public String toString() {
        return "Medicines: " + medicines + ", Total Medicine Cost: ₹" + cost;
    }
}
