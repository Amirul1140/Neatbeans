/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class ConsultationStack {
    
    private static class StackNode {
        Consultation data;
        StackNode next;

        StackNode(Consultation data) {
            this.data = data;
        }
    }
    
    private Consultation top;
    private int size;
    
    
    public ConsultationStack() {
        this.top = null;
        this.size = 0;
    }
    
    //.1 PUSH NEW TREATMENT TO UPPER STACK
    
    public void push(Consultation record) {
        record.next = top; 
        top = record;      
        size++;
        System.out.println("Rekod rawatan " + record.recordid + " berjaya disimpan dalam sejarah (Stack).");
    }
    
    //2. POP 
    public Consultation pop() {
        if (top == null) {
            System.out.println("Sejarah rawatan kosong. Tiada rekod untuk dibatalkan (Pop).");
            return null;
        }

        Consultation removedRecord = top; 
        top = top.next;                   
        size--;
        return removedRecord;
    }
    
    public boolean isEmpty() {
        return top == null;
    }
    
    // 3. SHOW HISTORY TREATMENT
    public void displayHistory() {
        if (top == null) {
            System.out.println("Tiada sejarah rawatan direkodkan lagi.");
            return;
        }

        System.out.println("\n--- SEJARAH RAWATAN SELESAI (STACK - LIFO) ---");
        System.out.printf("%-8s | %-15s | %-15s | %-18s | %-10s%n",
                "REKOD", "PESAKIT", "DOKTOR", "DIAGNOSIS", "BAYARAN");
        System.out.println("----------------------------------------------------------------------------");

        Consultation temp = top;
        while (temp != null) {
            temp.displayInfo();
            temp = temp.next;
        }
    }
}
