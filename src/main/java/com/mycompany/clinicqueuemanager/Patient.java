/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class Patient {
    
    String patientid;
    String name;
    int age;
    String phone;
    String symptomps;
    int prioritylevel;
    
    Patient next;
    
    public Patient(String patientid, String name, int age, String phone,String symptomps, int prioritylevel){
        
        this.patientid = patientid;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.symptomps = symptomps;
        this.prioritylevel = prioritylevel;
        this.next = null;
    }
    
    public void displayInfo() {
        String priorityText = (prioritylevel == 1) ? "Kecemasan" : "Biasa";
        System.out.printf("%-8s | %-18s | %-4d | %-12s | %-15s | %-10s%n",
                patientid, name, age, phone, symptomps, priorityText);
    }
}
