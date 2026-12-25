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
            rear = null;
            size = 0;
            System.out.println("Barisan menunggu kosong. Tiada pesakit untuk dipanggil.");
            return null;
        }

        Patient calledPatient = front.data; 
        front = front.next;                 

       
        if (front == null) {
            rear = null;
            size = 0;
        }else {
            size = Math.max(0, size - 1);
        }
        size--;
        return calledPatient;
    }
    
    public boolean isEmpty() {
        return front == null;
    }
    
    public boolean removeByPatientId(String patientId) {
        if (front == null || patientId == null) {
            return false;
        }

        boolean removedAny = false;

        while (front != null && front.data.patientid.equalsIgnoreCase(patientId)) {
            front = front.next;
            size--;
            removedAny = true;
        }

        if (front == null) {
            rear = null;
            size = 0;
            return removedAny;
        }

        QueueNode prev = front;
        QueueNode curr = front.next;
        while (curr != null) {
            if (curr.data.patientid.equalsIgnoreCase(patientId)) {
                prev.next = curr.next;
                if (curr == rear) {
                    rear = prev;
                }
                size--;
                removedAny = true;
            } else {
                prev = curr;
            }
            curr = curr.next;
        }

        return removedAny;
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
    

