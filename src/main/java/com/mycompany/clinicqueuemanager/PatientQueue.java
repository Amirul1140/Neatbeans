/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class PatientQueue {
    
    private class QueueNode {
        Patient data;
        QueueNode next;

        QueueNode(Patient data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private QueueNode front; 
    private QueueNode rear;  
    private int size;        

    public PatientQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    //.1ENQUEUE PATIETN
    public void enqueue(Patient patient) {
        QueueNode newNode = new QueueNode(patient);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode; 
            rear = newNode;      
        }
        size++;
        System.out.println("Berjaya masukkan " + patient.name + " ke dalam barisan menunggu.");
    }
    
    //.2 DEQUEU PATIETN
    public Patient dequeue() {
        if (front == null) {
            System.out.println("Barisan menunggu kosong. Tiada pesakit untuk dipanggil.");
            return null;
        }

        Patient calledPatient = front.data; 
        front = front.next;                 

       
        if (front == null) {
            rear = null;
        }
        size--;
        return calledPatient;
    }
    
    public boolean isEmpty() {
        return front == null;
    }

    // 3. WAITING BOARD
    public void displayQueue() {
        if (front == null) {
            System.out.println("Barisan menunggu masih kosong.");
            return;
        }

        System.out.println("\n--- BARISAN MENUNGGU PESAKIT (FIFO) ---");
        System.out.printf("%-5s | %-8s | %-18s | %-15s | %-10s%n",
                "GILIR", "ID", "NAMA", "SIMPTOM", "KEUTAMAAN");
        System.out.println("-------------------------------------------------------------------");

        QueueNode temp = front;
        int position = 1;
        while (temp != null) {
            String priorityText = (temp.data.prioritylevel == 1) ? "Kecemasan" : "Biasa";
            System.out.printf("%-5d | %-8s | %-18s | %-15s | %-10s%n",
                    position, temp.data.patientid, temp.data.name, temp.data.symptomps, priorityText);
            temp = temp.next;
            position++;
        }
    }
}
    

