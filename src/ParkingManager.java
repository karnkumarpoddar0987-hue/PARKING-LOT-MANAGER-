// ============================================================
// ParkingManager.java
// Central business logic — coordinates all DSA components
// OOP: Composition (has-a relationships with all components)
// ============================================================

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ParkingManager {

    // --- All components composed together ---
    private ParkingLot     parkingLot;
    private ParkingHistory history;
    private StackManager   stackManager;
    private QueueManager   queueManager;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    // --- Constructor ---
    public ParkingManager() {
        parkingLot   = new ParkingLot();
        history      = new ParkingHistory();
        stackManager = new StackManager();
        queueManager = new QueueManager();
    }

    // --------------------------------------------------------
    // Get current timestamp string
    // --------------------------------------------------------
    private String now() {
        return LocalDateTime.now().format(FORMATTER);
    }

    // --------------------------------------------------------
    // PARK VEHICLE
    // --------------------------------------------------------
    public void parkVehicle(String vehicleNumber, String ownerName, String vehicleType) {

        vehicleNumber = vehicleNumber.toUpperCase().trim();
        String time   = now();

        // --- Validate vehicle type ---
        if (!vehicleType.equalsIgnoreCase("Car") &&
            !vehicleType.equalsIgnoreCase("Bike")) {
            System.out.println("  [ERROR] Invalid vehicle type. Enter 'Car' or 'Bike'.");
            return;
        }

        // --- Capitalize type properly ---
        vehicleType = vehicleType.substring(0, 1).toUpperCase() +
                      vehicleType.substring(1).toLowerCase();

        // --- If lot is full, add to waiting queue ---
        if (parkingLot.isFull()) {
            System.out.println("\n  [!] PARKING LOT IS FULL!");
            System.out.println("  Vehicle added to waiting queue.");
            queueManager.enqueue(vehicleNumber, ownerName, vehicleType, time);
            stackManager.push("[QUEUED ] " + vehicleNumber + " added to waiting list @ " + time);
            return;
        }

        // --- Create vehicle object ---
        Vehicle vehicle = new Vehicle(vehicleNumber, ownerName, vehicleType, time);

        // --- Try to park ---
        boolean success = parkingLot.parkVehicle(vehicle);
        if (!success) {
            // duplicate check already printed inside parkVehicle
            return;
        }

        // --- Generate and print ticket ---
        ParkingTicket ticket = new ParkingTicket(
                vehicle.getVehicleNumber(), vehicle.getOwnerName(),
                vehicle.getVehicleType(), vehicle.getAssignedSlot(), time);

        System.out.println("\n  Vehicle parked successfully!");
        System.out.println("  Assigned Parking Slot: " + vehicle.getAssignedSlot());
        System.out.println("  Ticket ID: " + ticket.getTicketId());
        ticket.printTicket();

        // --- Update history (LinkedList) and stack ---
        history.addRecord("PARKED", vehicle.getVehicleNumber(), vehicle.getOwnerName(),
                          vehicle.getVehicleType(), vehicle.getAssignedSlot(), time);
        stackManager.push("[PARKED ] " + vehicle.getVehicleNumber() +
                " → Slot " + vehicle.getAssignedSlot() + " @ " + time);
    }

    // --------------------------------------------------------
    // REMOVE VEHICLE
    // --------------------------------------------------------
    public void removeVehicle(String vehicleNumber) {

        vehicleNumber = vehicleNumber.toUpperCase().trim();
        String time   = now();

        Vehicle vehicle = parkingLot.removeVehicle(vehicleNumber);

        if (vehicle == null) {
            System.out.println("  [ERROR] Vehicle Not Found: " + vehicleNumber);
            return;
        }

        System.out.println("\n  Vehicle removed successfully!");
        System.out.println("  Vehicle No : " + vehicle.getVehicleNumber());
        System.out.println("  Owner      : " + vehicle.getOwnerName());
        System.out.println("  Slot freed : " + vehicle.getAssignedSlot());
        System.out.println("  Exit Time  : " + time);

        // --- Update history and stack ---
        history.addRecord("REMOVED", vehicle.getVehicleNumber(), vehicle.getOwnerName(),
                          vehicle.getVehicleType(), vehicle.getAssignedSlot(), time);
        stackManager.push("[REMOVED] " + vehicle.getVehicleNumber() +
                " ← Slot " + vehicle.getAssignedSlot() + " freed @ " + time);

        // --- Check if any vehicle is waiting in queue ---
        if (queueManager.hasWaiting()) {
            System.out.println("\n  A slot is now free. Processing waiting queue...");
            QueueManager.WaitingVehicle wv = queueManager.dequeue();
            System.out.println("  Parking waiting vehicle: " + wv.vehicleNumber);
            parkVehicle(wv.vehicleNumber, wv.ownerName, wv.vehicleType);
        }
    }

    // --------------------------------------------------------
    // VIEW PARKING STATUS
    // --------------------------------------------------------
    public void viewStatus() {
        parkingLot.displayStatus();
    }

    // --------------------------------------------------------
    // SEARCH VEHICLE
    // --------------------------------------------------------
    public void searchVehicle(String vehicleNumber) {
        vehicleNumber = vehicleNumber.toUpperCase().trim();
        Vehicle vehicle = parkingLot.searchVehicle(vehicleNumber);

        if (vehicle == null) {
            System.out.println("  [ERROR] Vehicle Not Found: " + vehicleNumber);
        } else {
            System.out.println("\n  ===== Vehicle Found =====");
            System.out.println(vehicle);
            System.out.println("  =========================");
        }
    }

    // --------------------------------------------------------
    // VIEW ALL VEHICLES
    // --------------------------------------------------------
    public void viewAllVehicles() {
        parkingLot.displayAllVehicles();
    }

    // --------------------------------------------------------
    // VIEW PARKING HISTORY (LinkedList)
    // --------------------------------------------------------
    public void viewHistory() {
        history.displayHistory();
    }

    // --------------------------------------------------------
    // VIEW RECENT OPERATIONS (Stack)
    // --------------------------------------------------------
    public void viewRecentOperations() {
        stackManager.displayRecentOperations();
    }

    // --------------------------------------------------------
    // VIEW WAITING QUEUE (Queue)
    // --------------------------------------------------------
    public void viewWaitingQueue() {
        queueManager.displayQueue();
    }

    // --- Getters for menu display ---
    public int getTotalSlots()    { return parkingLot.getTotalSlots();    }
    public int getOccupiedCount() { return parkingLot.getOccupiedCount(); }
    public int getAvailableCount(){ return parkingLot.getAvailableCount(); }
    public boolean isFull()       { return parkingLot.isFull();            }
}
