// ============================================================
// ParkingLot.java
// Core parking lot — manages slots, vehicles, HashMap lookup
// DSA:
//   Array    — ParkingSlot[] slots  (fixed-size slot array)
//   HashMap  — vehicleMap  (vehicle number → Vehicle object, O(1) search)
// OOP: Encapsulation, Constructors
// ============================================================

import java.util.HashMap;

public class ParkingLot {

    private static final int TOTAL_SLOTS = 10;  // change as needed

    // --- DSA: Array of parking slots ---
    private ParkingSlot[] slots;

    // --- DSA: HashMap for O(1) vehicle lookup ---
    private HashMap<String, Vehicle> vehicleMap;

    private int occupiedCount;

    // --- Constructor ---
    public ParkingLot() {
        slots       = new ParkingSlot[TOTAL_SLOTS];
        vehicleMap  = new HashMap<>();
        occupiedCount = 0;

        // Initialize all slots (1-based numbering)
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            slots[i] = new ParkingSlot(i + 1);
        }
    }

    // --------------------------------------------------------
    // Find the first available slot — O(n) linear scan of array
    // --------------------------------------------------------
    public int findAvailableSlot() {
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            if (!slots[i].isOccupied()) {
                return slots[i].getSlotNumber();  // 1-based
            }
        }
        return -1;  // no slot available
    }

    // --------------------------------------------------------
    // Park a vehicle
    // --------------------------------------------------------
    public boolean parkVehicle(Vehicle vehicle) {
        // 1. Check duplicate
        if (vehicleMap.containsKey(vehicle.getVehicleNumber())) {
            System.out.println("  [ERROR] Vehicle " + vehicle.getVehicleNumber() +
                    " is already parked!");
            return false;
        }

        // 2. Find a free slot
        int slotNumber = findAvailableSlot();
        if (slotNumber == -1) {
            return false;  // caller handles "lot full" / queue logic
        }

        // 3. Assign slot
        vehicle.setAssignedSlot(slotNumber);
        slots[slotNumber - 1].occupy(vehicle.getVehicleNumber()); // array is 0-based

        // 4. Store in HashMap
        vehicleMap.put(vehicle.getVehicleNumber(), vehicle);
        occupiedCount++;
        return true;
    }

    // --------------------------------------------------------
    // Remove a vehicle
    // --------------------------------------------------------
    public Vehicle removeVehicle(String vehicleNumber) {
        vehicleNumber = vehicleNumber.toUpperCase().trim();

        // 1. Search in HashMap — O(1)
        Vehicle vehicle = vehicleMap.get(vehicleNumber);
        if (vehicle == null) {
            return null;  // not found
        }

        // 2. Free the slot in the array
        int slotIndex = vehicle.getAssignedSlot() - 1;  // convert to 0-based
        slots[slotIndex].vacate();

        // 3. Remove from HashMap
        vehicleMap.remove(vehicleNumber);
        occupiedCount--;

        return vehicle;
    }

    // --------------------------------------------------------
    // Search vehicle — HashMap O(1) lookup
    // --------------------------------------------------------
    public Vehicle searchVehicle(String vehicleNumber) {
        return vehicleMap.get(vehicleNumber.toUpperCase().trim());
    }

    // --------------------------------------------------------
    // Display parking status
    // --------------------------------------------------------
    public void displayStatus() {
        System.out.println("\n  ========== PARKING STATUS (Array of Slots) ==========");
        System.out.println("  Total Slots    : " + TOTAL_SLOTS);
        System.out.println("  Occupied Slots : " + occupiedCount);
        System.out.println("  Available Slots: " + (TOTAL_SLOTS - occupiedCount));
        System.out.println("  " + "-".repeat(45));
        for (int i = 0; i < TOTAL_SLOTS; i++) {
            System.out.println("  " + slots[i].getStatus());
        }
        System.out.println("  " + "-".repeat(45));
    }

    // --------------------------------------------------------
    // Display all currently parked vehicles (from HashMap)
    // --------------------------------------------------------
    public void displayAllVehicles() {
        System.out.println("\n  ========== ALL PARKED VEHICLES (HashMap) ==========");
        if (vehicleMap.isEmpty()) {
            System.out.println("  No vehicles currently parked.");
            return;
        }
        System.out.println("  " + "-".repeat(55));
        System.out.printf("  %-12s | %-15s | %-4s | %-6s | %s\n",
                "VEHICLE NO", "OWNER", "TYPE", "SLOT", "ENTRY TIME");
        System.out.println("  " + "-".repeat(55));
        for (Vehicle v : vehicleMap.values()) {
            System.out.printf("  %-12s | %-15s | %-4s | %-6d | %s\n",
                    v.getVehicleNumber(), v.getOwnerName(),
                    v.getVehicleType(), v.getAssignedSlot(), v.getEntryTime());
        }
        System.out.println("  " + "-".repeat(55));
        System.out.println("  Total parked: " + vehicleMap.size());
    }

    // --- Getters ---
    public int getTotalSlots()    { return TOTAL_SLOTS;                       }
    public int getOccupiedCount() { return occupiedCount;                     }
    public int getAvailableCount(){ return TOTAL_SLOTS - occupiedCount;       }
    public boolean isFull()       { return occupiedCount >= TOTAL_SLOTS;      }
    public boolean isEmpty()      { return occupiedCount == 0;                }
}
