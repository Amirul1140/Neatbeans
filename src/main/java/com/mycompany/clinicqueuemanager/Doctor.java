/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class Doctor {
    
    String doctorid;
    String name;
    String specialization;
    String roomNo;
    boolean isAvailable;
    
    public Doctor(String doctorid, String name, String specialization, String roomNo, boolean isAvailable){
        
        this.doctorid = doctorid;
        this.name = name;
        this.specialization = specialization;
        this.roomNo = roomNo;
        this.isAvailable = isAvailable;
    }
    
    public void displayInfo() {
        String status = isAvailable ? "Tersedia" : "Sibuk";
        System.out.printf("%-8s | %-18s | %-15s | %-6s | %-10s%n",
                doctorid, name, specialization, roomNo, status);
    }
    
}
