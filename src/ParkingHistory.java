// ============================================================
// ParkingHistory.java
// Keeps a record of every entry and exit event
// DSA: Linked List  (Java's LinkedList used here)
//      Each node = one history record (action + details)
// OOP: Encapsulation
// ============================================================

import java.util.LinkedList;

public class ParkingHistory {

    // Inner class — one record in the history linked list
    static class HistoryRecord {
        String action;        // "PARKED" or "REMOVED"
        String vehicleNumber;
        String ownerName;
        String vehicleType;
        int    slotNumber;
        String time;

        HistoryRecord(String action, String vehicleNumber,
                      String ownerName, String vehicleType,
                      int slotNumber, String time) {
            this.action        = action;
            this.vehicleNumber = vehicleNumber;
            this.ownerName     = ownerName;
            this.vehicleType   = vehicleType;
            this.slotNumber    = slotNumber;
            this.time          = time;
        }

        @Override
        public String toString() {
            return String.format("  [%-7s] %-12s | %-15s | %-4s | Slot %-3d | %s",
                    action, vehicleNumber, ownerName, vehicleType, slotNumber, time);
        }
    }

    // LinkedList — the actual DSA structure
    private LinkedList<HistoryRecord> historyList;

    public ParkingHistory() {
        historyList = new LinkedList<>();
    }

    // Add a new record to the end of the linked list
    public void addRecord(String action, String vehicleNumber,
                          String ownerName, String vehicleType,
                          int slotNumber, String time) {
        HistoryRecord record = new HistoryRecord(
                action, vehicleNumber, ownerName, vehicleType, slotNumber, time);
        historyList.addLast(record);   // LinkedList: O(1) add at tail
    }

    // Display all history records
    public void displayHistory() {
        System.out.println("\n  ========== PARKING HISTORY (Linked List) ==========");
        if (historyList.isEmpty()) {
            System.out.println("  No history records found.");
            return;
        }
        System.out.println("  " + "-".repeat(68));
        System.out.printf("  %-9s %-12s | %-15s | %-4s | %-9s | %s\n",
                "ACTION", "VEHICLE NO", "OWNER", "TYPE", "SLOT", "TIME");
        System.out.println("  " + "-".repeat(68));
        for (HistoryRecord r : historyList) {
            System.out.println(r);
        }
        System.out.println("  " + "-".repeat(68));
        System.out.println("  Total records: " + historyList.size());
    }

    public int getSize() { return historyList.size(); }
}
