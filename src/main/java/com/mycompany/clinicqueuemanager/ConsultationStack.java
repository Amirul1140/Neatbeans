package com.mycompany.clinicqueuemanager;

public class ConsultationStack {

    private static class StackNode {

        Consultation data;
        StackNode next;

        StackNode(Consultation data) {
            this.data = data;
            this.next = null;
        }
    }

    private StackNode top;
    private int size;

    public ConsultationStack() {
        this.top = null;
        this.size = 0;
    }

    // 1. PUSH NEW TREATMENT TO TOP OF STACK
    public void push(Consultation record) {
        if (record == null) {
            System.out.println("Rekod rawatan tidak sah.");
            return;
        }
        StackNode newNode = new StackNode(record);
        newNode.next = top;
        top = newNode;
        size++;
        System.out.println("Rekod rawatan " + record.recordid + " berjaya disimpan dalam sejarah (Stack).");
    }

    // 2. POP
    public Consultation pop() {
        if (top == null) {
            size = 0;
            System.out.println("Sejarah rawatan kosong. Tiada rekod untuk dibatalkan (Pop).");
            return null;
        }

        Consultation removedRecord = top.data;
        top = top.next;
        size = (top == null) ? 0 : Math.max(0, size - 1);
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

        StackNode temp = top;
        while (temp != null) {
            temp.data.displayInfo();
            temp = temp.next;
        }
    }
}
