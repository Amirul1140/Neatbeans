/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.clinicqueuemanager;
import java.util.Scanner;
/**
 *
 * @author VICTUS
 * test push from akiff
 */
public class ClinicQueueManager {

    private static void displayDoctors(Doctor[] doctors) {
        System.out.println("\n--- SENARAI DOKTOR KLINIK ---");
        System.out.printf("%-8s | %-18s | %-15s | %-6s | %-10s%n",
                "ID", "NAMA", "KEPAKARAN", "BILIK", "STATUS");
        System.out.println("-------------------------------------------------------------------");
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }

    private static Doctor selectDoctor(Scanner input, Doctor[] doctors) {
        while (true) {
            displayDoctors(doctors);
            System.out.print("Pilih Doctor ID (cth: D001): ");
            String docId = input.nextLine().trim();

            for (Doctor d : doctors) {
                if (d.doctorid.equalsIgnoreCase(docId)) {
                    return d;
                }
            }
            System.out.println("Doctor ID tidak sah. Sila pilih daripada senarai di atas.");
        }
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        
        PatientLinkedList patientList = new PatientLinkedList();
        PatientQueue waitingQueue = new PatientQueue();
        ConsultationStack historyStack = new ConsultationStack();
        
        patientList.insertPatient(new Patient("P001", "Ahmad Ali", 25, "0123456789", "Demam", 2));
        patientList.insertPatient(new Patient("P002", "Siti Aminah", 42, "0198765432", "Sesak Nafas", 1));
        patientList.insertPatient(new Patient("P003", "Raju Kumar", 31, "0172233445", "Batuk", 2));
        patientList.insertPatient(new Patient("P004", "Nurul Huda", 19, "0139988776", "Sakit Kepala", 2));
        patientList.insertPatient(new Patient("P005", "Tan Wei Ming", 58, "0165544332", "Sakit Dada", 1));
        
        Doctor[] doctors = {
            new Doctor("D001", "Dr. Aina", "General", "R1", true),
            new Doctor("D002", "Dr. Faris", "Pediatrics", "R2", true),
            new Doctor("D003", "Dr. Lim", "Internal Med", "R3", true)
        };
        
        int mainChoice;
        
        do {
            System.out.println("\n==============================================");
            System.out.println("      CLINIC PATIENT & QUEUE MANAGER");
            System.out.println("==============================================");
            System.out.println("1. Patient Management (Linked List)");
            System.out.println("2. Queue Management (Queue - FIFO)");
            System.out.println("3. Consultation History (Stack - LIFO)");
            System.out.println("4. Search Patient (Linear Search)");
            System.out.println("5. Sort Patients (Insertion Sort)");
            System.out.println("6. Exit");
            System.out.println("==============================================");
            System.out.print("Pilih menu (1-6): ");
            mainChoice = input.nextInt();
            input.nextLine(); 

            switch (mainChoice) {
                case 1:
                    // SUB-MENU 1: PATIENT MANAGEMENT (LINKED LIST)
                    int pChoice;
                    do {
                        System.out.println("\n--- PATIENT MANAGEMENT (LINKED LIST) ---");
                        System.out.println("1. Add Patient (Insert)");
                        System.out.println("2. Update Patient Info (Modify)");
                        System.out.println("3. Delete Patient (Remove)");
                        System.out.println("4. View All Patients");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Pilih operasi: ");
                        pChoice = input.nextInt();
                        input.nextLine();

                        if (pChoice == 1) {
                            System.out.print("Patient ID (cth: P001): ");
                            String id = input.nextLine();
                            System.out.print("Nama Pesakit: ");
                            String name = input.nextLine();
                            System.out.print("Umur: ");
                            int age = input.nextInt();
                            input.nextLine();
                            System.out.print("No. Telefon: ");
                            String phone = input.nextLine();
                            System.out.print("Simptom: ");
                            String symptoms = input.nextLine();
                            System.out.print("Tahap Keutamaan (1 = Kecemasan, 2 = Biasa): ");
                            int priority = input.nextInt();
                            input.nextLine();

                            Patient newPatient = new Patient(id, name, age, phone, symptoms, priority);
                            patientList.insertPatient(newPatient);

                        } else if (pChoice == 2) {
                            System.out.print("Masukkan Patient ID yang ingin dikemas kini: ");
                            String id = input.nextLine();
                            System.out.print("No. Telefon baharu: ");
                            String newPhone = input.nextLine();
                            System.out.print("Simptom baharu: ");
                            String newSymptoms = input.nextLine();
                            System.out.print("Keutamaan baharu (1 = Kecemasan, 2 = Biasa): ");
                            int newPriority = input.nextInt();
                            input.nextLine();

                            if (patientList.updatePatient(id, newPhone, newSymptoms, newPriority)) {
                                System.out.println("Maklumat pesakit berjaya dikemas kini.");
                            } else {
                                System.out.println("Patient ID tidak dijumpai.");
                            }

                        } else if (pChoice == 3) {
                            System.out.print("Masukkan Patient ID yang ingin dipadam: ");
                            String id = input.nextLine();

                            if (patientList.deletePatient(id)) {
                                boolean removedFromQueue = waitingQueue.removeByPatientId(id);
                                System.out.println("Rekod pesakit berjaya dipadam."
                                        + (removedFromQueue ? " (Juga dikeluarkan dari barisan menunggu.)" : ""));
                            } else {
                                System.out.println("Patient ID tidak dijumpai.");
                            }

                        } else if (pChoice == 4) {
                            patientList.displayAll();
                        }
                    } while (pChoice != 0);
                    break;

                case 2:
                    // SUB-MENU 2: QUEUE MANAGEMENT (FIFO)
                    int qChoice;
                    do {
                        System.out.println("\n--- QUEUE MANAGEMENT (FIFO) ---");
                        System.out.println("1. Add Patient to Queue (Enqueue)");
                        System.out.println("2. Call Next Patient (Dequeue & Consultation)");
                        System.out.println("3. View Waiting Queue");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Pilih operasi: ");
                        qChoice = input.nextInt();
                        input.nextLine();

                        if (qChoice == 1) {
                            System.out.print("Masukkan Patient ID untuk masuk barisan: ");
                            String id = input.nextLine();
                            Patient found = patientList.searchById(id);

                            if (found != null) {
                                waitingQueue.enqueue(found);
                            } else {
                                System.out.println("Patient ID tidak dijumpai. Sila daftar pesakit dahulu.");
                            }

                        } else if (qChoice == 2) {
                            Patient nextPatient = waitingQueue.dequeue();
                            if (nextPatient != null) {
                                System.out.println("\nMemanggil pesakit: " + nextPatient.name + " (" + nextPatient.patientid + ")");
                                System.out.print("Teruskan terus ke rawatan & simpan rekod? (Y/N): ");
                                String confirm = input.nextLine();

                                if (confirm.equalsIgnoreCase("Y")) {
                                    Doctor selectedDoctor = selectDoctor(input, doctors);

                                    System.out.println("\n--- Masukkan Rekod Rawatan ---");
                                    System.out.print("Record ID (cth: C001): ");
                                    String recId = input.nextLine();
                                    System.out.print("Diagnosis: ");
                                    String diagnosis = input.nextLine();
                                    System.out.print("Bayaran (RM): ");
                                    double fee = input.nextDouble();
                                    input.nextLine();

                                    Consultation record = new Consultation(recId, nextPatient, selectedDoctor, diagnosis, fee);
                                    historyStack.push(record);
                                }
                            }

                        } else if (qChoice == 3) {
                            waitingQueue.displayQueue();
                        }
                    } while (qChoice != 0);
                    break;

                case 3:
                    // SUB-MENU 3: CONSULTATION HISTORY (STACK - LIFO)
                    int sChoice;
                    do {
                        System.out.println("\n--- CONSULTATION HISTORY (STACK - LIFO) ---");
                        System.out.println("1. Add Consultation Record Manually (Push)");
                        System.out.println("2. Undo Last Consultation Record (Pop)");
                        System.out.println("3. View Consultation History");
                        System.out.println("0. Back to Main Menu");
                        System.out.print("Pilih operasi: ");
                        sChoice = input.nextInt();
                        input.nextLine();

                        if (sChoice == 1) {
                            System.out.print("Masukkan Patient ID: ");
                            String pid = input.nextLine();
                            Patient p = patientList.searchById(pid);

                            if (p == null) {
                                System.out.println("Patient ID tidak dijumpai.");
                            } else {
                                Doctor selectedDoctor = selectDoctor(input, doctors);

                                System.out.print("Record ID (cth: C001): ");
                                String recId = input.nextLine();
                                System.out.print("Diagnosis: ");
                                String diagnosis = input.nextLine();
                                System.out.print("Bayaran (RM): ");
                                double fee = input.nextDouble();
                                input.nextLine();

                                Consultation rec = new Consultation(recId, p, selectedDoctor, diagnosis, fee);
                                historyStack.push(rec);
                            }

                        } else if (sChoice == 2) {
                            Consultation removed = historyStack.pop();
                            if (removed != null) {
                                System.out.println("Rekod rawatan berjaya dibatalkan (Pop): "
                                        + removed.recordid + " - " + removed.patient.name);
                            }

                        } else if (sChoice == 3) {
                            historyStack.displayHistory();
                        }
                    } while (sChoice != 0);
                    break;

                case 4:
                    // MENU 4: SEARCH PATIENT (LINEAR SEARCH)
                    System.out.println("\n--- SEARCH PATIENT (LINEAR SEARCH) ---");
                    System.out.print("Masukkan Patient ID atau Nama untuk dicari: ");
                    String keyword = input.nextLine();
                    patientList.linearSearch(keyword);
                    break;

                case 5:
                    // MENU 5: SORT PATIENTS (INSERTION SORT)
                    System.out.println("\n--- SORT PATIENTS (INSERTION SORT) ---");
                    System.out.println("1. Susun ikut Nama (A-Z)");
                    System.out.println("2. Susun ikut Umur (Muda ke Tua)");
                    System.out.println("3. Susun ikut Priority (Kecemasan dahulu)");
                    System.out.print("Pilih kategori susunan (1-3): ");
                    int sortChoice = input.nextInt();
                    input.nextLine();

                    if (sortChoice >= 1 && sortChoice <= 3) {
                        patientList.sortAndDisplay(sortChoice);
                    } else {
                        System.out.println("Pilihan tidak sah.");
                    }
                    break;

                case 6:
                    System.out.println("\nTerima kasih kerana menggunakan Clinic Patient & Queue Manager. Program tamat.");
                    break;

                default:
                    System.out.println("Pilihan tidak sah. Sila pilih antara 1 hingga 6.");
            }

        } while (mainChoice != 6);

        input.close();
    }
}
