// ============================================================
// ParkingSlot.java
// Represents one physical parking slot
// DSA: These objects are stored in an Array inside ParkingLot
// OOP: Encapsulation, Constructors
// ============================================================

public class ParkingSlot {

    private int     slotNumber;    // unique slot id  (1-based)
    private boolean isOccupied;    // true = taken
    private String  vehicleNumber; // which vehicle is parked here

    // --- Constructor ---
    public ParkingSlot(int slotNumber) {
        this.slotNumber    = slotNumber;
        this.isOccupied    = false;
        this.vehicleNumber = null;
    }

    // --- Getters ---
    public int     getSlotNumber()    { return slotNumber;    }
    public boolean isOccupied()       { return isOccupied;    }
    public String  getVehicleNumber() { return vehicleNumber; }

    // --- Park a vehicle into this slot ---
    public void occupy(String vehicleNumber) {
        this.isOccupied    = true;
        this.vehicleNumber = vehicleNumber;
    }

    // --- Free this slot ---
    public void vacate() {
        this.isOccupied    = false;
        this.vehicleNumber = null;
    }

    // --- Status string for display ---
    public String getStatus() {
        if (isOccupied) {
            return "Slot " + slotNumber + " : OCCUPIED  [" + vehicleNumber + "]";
        } else {
            return "Slot " + slotNumber + " : AVAILABLE";
        }
    }
}
