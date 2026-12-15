// ============================================================
// Vehicle.java
// Stores all information about a vehicle
// OOP Concepts: Encapsulation, Constructors, Getters/Setters
// ============================================================

public class Vehicle {

    // --- Fields (Encapsulation: private) ---
    private String vehicleNumber;   // e.g. CG04AB1234
    private String ownerName;       // e.g. Karn Kumar
    private String vehicleType;     // Car or Bike
    private String entryTime;       // when it entered
    private int    assignedSlot;    // slot number given

    // --- Constructor ---
    public Vehicle(String vehicleNumber, String ownerName,
                   String vehicleType, String entryTime) {
        this.vehicleNumber = vehicleNumber.toUpperCase().trim();
        this.ownerName     = ownerName.trim();
        this.vehicleType   = vehicleType;
        this.entryTime     = entryTime;
        this.assignedSlot  = -1;   // not assigned yet
    }

    // --- Getters ---
    public String getVehicleNumber() { return vehicleNumber; }
    public String getOwnerName()     { return ownerName;     }
    public String getVehicleType()   { return vehicleType;   }
    public String getEntryTime()     { return entryTime;     }
    public int    getAssignedSlot()  { return assignedSlot;  }

    // --- Setter (only slot assignment needed after creation) ---
    public void setAssignedSlot(int slot) { this.assignedSlot = slot; }

    // --- Display vehicle info ---
    @Override
    public String toString() {
        return "  Vehicle No : " + vehicleNumber  + "\n" +
               "  Owner      : " + ownerName      + "\n" +
               "  Type       : " + vehicleType    + "\n" +
               "  Entry Time : " + entryTime      + "\n" +
               "  Slot No    : " + assignedSlot;
    }
}
