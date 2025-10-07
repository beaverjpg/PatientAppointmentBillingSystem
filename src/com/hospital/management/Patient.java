package com.hospital.management;

public class Patient {
	 private int patientId;
	    private String name;
	    private int age;
	    private String contact;

	    public Patient(int patientId, String name, int age, String contact) {
	        this.patientId = patientId;
	        this.name = name;
	        this.age = age;
	        this.contact = contact;
	    }

	    public int getPatientId() { return patientId; }
	    public String getName() { return name; }
	    public int getAge() { return age; }
	    public String getContact() { return contact; }

	    @Override
	    public String toString() {
	        return "Patient [ID=" + patientId + ", Name=" + name + ", Age=" + age + ", Contact=" + contact + "]";
	    }

}
