// ============================================================
// QueueManager.java
// Manages a waiting list of vehicles when parking lot is full
// DSA: Queue — First In, First Out (FIFO)
//      When a slot becomes free, the first waiting vehicle gets it
// OOP: Encapsulation
// ============================================================

import java.util.LinkedList;
import java.util.Queue;

public class QueueManager {

    // Inner class to hold a waiting vehicle's details
    static class WaitingVehicle {
        String vehicleNumber;
        String ownerName;
        String vehicleType;
        String waitingSince;

        WaitingVehicle(String vehicleNumber, String ownerName,
                       String vehicleType, String waitingSince) {
            this.vehicleNumber = vehicleNumber;
            this.ownerName     = ownerName;
            this.vehicleType   = vehicleType;
            this.waitingSince  = waitingSince;
        }

        @Override
        public String toString() {
            return String.format("  %-12s | %-15s | %-4s | Waiting since: %s",
                    vehicleNumber, ownerName, vehicleType, waitingSince);
        }
    }

    // Queue backed by LinkedList
    private Queue<WaitingVehicle> waitingQueue;

    public QueueManager() {
        waitingQueue = new LinkedList<>();
    }

    // Add vehicle to the end of the queue
    public void enqueue(String vehicleNumber, String ownerName,
                        String vehicleType, String time) {
        WaitingVehicle wv = new WaitingVehicle(vehicleNumber, ownerName, vehicleType, time);
        waitingQueue.offer(wv);   // offer = enqueue
        System.out.println("  Vehicle " + vehicleNumber +
                " added to waiting queue. Position: " + waitingQueue.size());
    }

    // Remove and return the first waiting vehicle (FIFO)
    public WaitingVehicle dequeue() {
        return waitingQueue.poll();  // poll = dequeue, returns null if empty
    }

    // Check if queue has waiting vehicles
    public boolean hasWaiting() {
        return !waitingQueue.isEmpty();
    }

    // Show all vehicles in the waiting queue
    public void displayQueue() {
        System.out.println("\n  ========== WAITING QUEUE (Queue - FIFO) ==========");
        if (waitingQueue.isEmpty()) {
            System.out.println("  No vehicles in waiting queue.");
            return;
        }
        System.out.println("  " + "-".repeat(60));
        System.out.printf("  %-12s | %-15s | %-4s | %s\n",
                "VEHICLE NO", "OWNER", "TYPE", "WAITING SINCE");
        System.out.println("  " + "-".repeat(60));
        int pos = 1;
        for (WaitingVehicle wv : waitingQueue) {
            System.out.println("  " + pos + ". " + wv.vehicleNumber +
                    " | " + wv.ownerName + " | " + wv.vehicleType +
                    " | " + wv.waitingSince);
            pos++;
        }
        System.out.println("  " + "-".repeat(60));
        System.out.println("  Total waiting: " + waitingQueue.size());
    }

    public int getSize() { return waitingQueue.size(); }
}
