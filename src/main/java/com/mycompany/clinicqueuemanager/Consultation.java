package com.mycompany.clinicqueuemanager;

public class Consultation {

    String recordid;
    Patient patient;
    Doctor doctor;
    String diagnosis;
    double fee;

    public Consultation(String recordid, Patient patient, Doctor doctor, String diagnosis, double fee) {
        this.recordid = recordid;
        this.patient = patient;
        this.doctor = doctor;
        this.diagnosis = diagnosis;
        this.fee = fee;
    }

    public void displayInfo() {
        String patientName = (patient != null) ? patient.name : "-";
        String doctorName = (doctor != null) ? doctor.name : "-";
        System.out.printf("%-8s | %-15s | %-15s | %-18s | RM %.2f%n",
                recordid, patientName, doctorName, diagnosis, fee);
    }
}
