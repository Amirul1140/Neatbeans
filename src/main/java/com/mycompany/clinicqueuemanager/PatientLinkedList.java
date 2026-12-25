/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.clinicqueuemanager;

/**
 *
 * @author hakim
 */
public class PatientLinkedList {
    
    Patient head;
    int size;
    
    public PatientLinkedList(){
        this.head = null;
        this.size = 0;
    }
    
    // 1.INSERT NEW PATIENT IN LINKED LIST
    public boolean insertPatient(Patient newPatient) {
        if (newPatient == null || newPatient.patientid == null || newPatient.patientid.trim().isEmpty()) {
            System.out.println("Patient ID tidak sah.");
            return false;
        }

        if (searchById(newPatient.patientid.trim()) != null) {
            System.out.println("Ralat: Patient ID " + newPatient.patientid + " sudah wujud.");
            return false;
        }

        newPatient.patientid = newPatient.patientid.trim();
        if (head == null) {
            head = newPatient;
        } else {
            Patient temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newPatient;
        }

        size++;
        System.out.println("Berjaya daftar pesakit: " + newPatient.name);
        return true;
    }
    
    // 2.DELETE PATIENT USING ID
    public boolean deletePatient(String patientid) {
        if (head == null) {
            return false;
        }
        
        if (head.patientid.equalsIgnoreCase(patientid)) {
            head = head.next;
            size--;
            return true;
        }
        
        Patient current = head;
        while (current.next != null && !current.next.patientid.equalsIgnoreCase(patientid)) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next; 
            size--;
            return true;
        }
        return false; 
    }
    
    
    // 3. UPDATE PATIENT INFORMATION
    public boolean updatePatient(String patientId, String newPhone, String newSymptoms, int newPriority) {
        Patient target = searchById(patientId); 
        if (target != null) {
            target.phone = newPhone;
            target.symptomps = newSymptoms;
            target.prioritylevel = newPriority;
            return true;
        }
        return false;
    }

    // 4. HELPER SEARCH USIBNG PATIENT ID
    public Patient searchById(String patientId) {
        Patient temp = head;
        while (temp != null) {
            if (temp.patientid.equalsIgnoreCase(patientId)) {
                return temp; 
            }
            temp = temp.next;
        }
        return null; 
    }

    // 5. LINEAR SEARCH USING ID OR NAME
    public void linearSearch(String keyword) {
        Patient temp = head;
        boolean found = false;

        System.out.println("\n--- KEPUTUSAN CARIAN ---");
        printHeader();

        while (temp != null) {
            if (temp.patientid.equalsIgnoreCase(keyword) || temp.name.toLowerCase().contains(keyword.toLowerCase())) {
                temp.displayInfo();
                found = true;
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("Tiada pesakit dijumpai dengan kata kunci: " + keyword);
        }
    }

    // 6. INSERTION SORT (1 = Nama A-Z, 2 = Umur, 3 = Priority)
    public void sortAndDisplay(int choice) {
        if (head == null) {
            System.out.println("Senarai pesakit kosong. Tiada data untuk disusun.");
            return;
        }
        
        Patient[] arr = new Patient[size];
        Patient temp = head;
        int index = 0;
        while (temp != null) {
            arr[index] = temp;
            temp = temp.next;
            index++;
        }
        
        for (int i = 1; i < size; i++) {
            Patient key = arr[i];
            int j = i - 1;

            while (j >= 0 && shouldShift(arr[j], key, choice)) {
                arr[j + 1] = arr[j]; 
                j = j - 1;
            }
            arr[j + 1] = key; 
        }

        
        System.out.println("\n--- SENARAI PESAKIT (TELAH DISUSUN) ---");
        printHeader();
        for (int i = 0; i < size; i++) {
            arr[i].displayInfo();
        }
    }

    private boolean shouldShift(Patient a, Patient b, int choice) {
        if (choice == 1) {
            return a.name.compareToIgnoreCase(b.name) > 0; // Ikut Nama (A-Z)
        } else if (choice == 2) {
            return a.age > b.age; // Ikut Umur (Muda ke Tua)
        } else {
            return a.prioritylevel > b.prioritylevel; // Ikut Priority (1 = Kecemasan dulu)
        }
    }

    // 7.DISPLAY ALL PATIENT
    public void displayAll() {
        if (head == null) {
            System.out.println("Senarai pesakit masih kosong.");
            return;
        }
        System.out.println("\n--- SENARAI SEMUA PESAKIT ---");
        printHeader();
        Patient temp = head;
        while (temp != null) {
            temp.displayInfo();
            temp = temp.next;
        }
    }

    private void printHeader() {
        System.out.printf("%-8s | %-18s | %-4s | %-12s | %-15s | %-10s%n",
                "ID", "NAMA", "UMUR", "TELEFON", "SIMPTOM", "KEUTAMAAN");
        System.out.println("---------------------------------------------------------------------------------");
    }
}
        
        
        

