/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class Consultation {
    
    String recordid;
    Patient patient;
    Doctor doctor;
    String diagnosis;
    double fee;
    
    Consultation next;
    
    public Consultation(String recordid, Patient patient, Doctor doctor, String diagnosis, double fee){
        
        this.recordid = recordid;
        this.patient = patient;
        this.doctor = doctor;
        this.diagnosis = diagnosis;
        this.fee = fee;
        this.next = null;
        
    }
    
    public void displayInfo() {
        System.out.printf("%-8s | %-15s | %-15s | %-18s | RM %.2f%n",
                recordid, patient.name, doctor.name, diagnosis, fee);
    }
    
}
