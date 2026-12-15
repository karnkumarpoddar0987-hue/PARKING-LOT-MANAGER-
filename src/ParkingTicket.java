// ============================================================
// ParkingTicket.java
// Generates a unique ticket for every parked vehicle
// OOP: Encapsulation, static counter for unique IDs
// ============================================================

public class ParkingTicket {

    private static int  counter  = 100;   // ticket IDs start from TICKET101

    private String ticketId;
    private String vehicleNumber;
    private String ownerName;
    private String vehicleType;
    private int    slotNumber;
    private String issueTime;

    // --- Constructor ---
    public ParkingTicket(String vehicleNumber, String ownerName,
                         String vehicleType, int slotNumber, String issueTime) {
        counter++;
        this.ticketId      = "TICKET" + counter;
        this.vehicleNumber = vehicleNumber;
        this.ownerName     = ownerName;
        this.vehicleType   = vehicleType;
        this.slotNumber    = slotNumber;
        this.issueTime     = issueTime;
    }

    // --- Getter ---
    public String getTicketId() { return ticketId; }

    // --- Print the ticket ---
    public void printTicket() {
        System.out.println();
        System.out.println("  +---------------------------------------+");
        System.out.println("  |        PARKING LOT MANAGER TICKET    |");
        System.out.println("  +---------------------------------------+");
        System.out.printf ("  |  Ticket ID    : %-21s |\n", ticketId);
        System.out.printf ("  |  Vehicle No   : %-21s |\n", vehicleNumber);
        System.out.printf ("  |  Owner        : %-21s |\n", ownerName);
        System.out.printf ("  |  Type         : %-21s |\n", vehicleType);
        System.out.printf ("  |  Slot Number  : %-21d |\n", slotNumber);
        System.out.printf ("  |  Issued At    : %-21s |\n", issueTime);
        System.out.println("  +---------------------------------------+");
        System.out.println();
    }
}
