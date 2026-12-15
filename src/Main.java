// ============================================================
// Main.java
// Entry point — displays main menu, reads input, calls manager
// OOP: Uses ParkingManager (composition / delegation)
// ============================================================

import java.util.Scanner;

public class Main {

    // Scanner is shared across all menu methods
    private static Scanner sc = new Scanner(System.in);
    private static ParkingManager manager = new ParkingManager();

    // --------------------------------------------------------
    // Program entry point
    // --------------------------------------------------------
    public static void main(String[] args) {

        printWelcome();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:  handleParkVehicle();     break;
                case 2:  handleRemoveVehicle();   break;
                case 3:  manager.viewStatus();    break;
                case 4:  handleSearchVehicle();   break;
                case 5:  manager.viewAllVehicles(); break;
                case 6:  handleHistory();         break;
                case 7:
                    System.out.println("\n  Thank you for using Parking Lot Manager!");
                    System.out.println("  Goodbye!\n");
                    running = false;
                    break;
                default:
                    System.out.println("  [ERROR] Invalid choice. Enter 1-7.");
            }

            if (running) {
                System.out.println("\n  Press ENTER to continue...");
                sc.nextLine();
            }
        }

        sc.close();
    }

    // --------------------------------------------------------
    // Welcome banner
    // --------------------------------------------------------
    private static void printWelcome() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║       PARKING LOT MANAGER v1.0       ║");
        System.out.println("  ║    Core Java + DSA College Project    ║");
        System.out.println("  ╚══════════════════════════════════════╝");
        System.out.println("  Slots: " + manager.getTotalSlots() +
                "  |  Available: " + manager.getAvailableCount() +
                "  |  Occupied: " + manager.getOccupiedCount());
        System.out.println();
    }

    // --------------------------------------------------------
    // Main menu
    // --------------------------------------------------------
    private static void printMenu() {
        System.out.println();
        System.out.println("  ===== PARKING LOT MANAGER =====");
        System.out.println("  1. Park Vehicle");
        System.out.println("  2. Remove Vehicle");
        System.out.println("  3. View Parking Status");
        System.out.println("  4. Search Vehicle");
        System.out.println("  5. View All Vehicles");
        System.out.println("  6. View Parking History");
        System.out.println("  7. Exit");
        System.out.println("  --------------------------------");
        System.out.print  ("  ");
    }

    // --------------------------------------------------------
    // Case 1: Park Vehicle
    // --------------------------------------------------------
    private static void handleParkVehicle() {
        System.out.println("\n  ----- Park Vehicle -----");
        System.out.print("  Enter Vehicle Number : "); String vNum  = sc.nextLine().trim();
        System.out.print("  Enter Owner Name     : "); String owner = sc.nextLine().trim();
        System.out.print("  Enter Vehicle Type (Car/Bike): "); String type = sc.nextLine().trim();

        // Basic blank input check
        if (vNum.isEmpty() || owner.isEmpty() || type.isEmpty()) {
            System.out.println("  [ERROR] All fields are required.");
            return;
        }

        manager.parkVehicle(vNum, owner, type);
    }

    // --------------------------------------------------------
    // Case 2: Remove Vehicle
    // --------------------------------------------------------
    private static void handleRemoveVehicle() {
        System.out.println("\n  ----- Remove Vehicle -----");
        System.out.print("  Enter Vehicle Number : ");
        String vNum = sc.nextLine().trim();

        if (vNum.isEmpty()) {
            System.out.println("  [ERROR] Vehicle number cannot be empty.");
            return;
        }

        manager.removeVehicle(vNum);
    }

    // --------------------------------------------------------
    // Case 4: Search Vehicle
    // --------------------------------------------------------
    private static void handleSearchVehicle() {
        System.out.println("\n  ----- Search Vehicle -----");
        System.out.print("  Enter Vehicle Number : ");
        String vNum = sc.nextLine().trim();

        if (vNum.isEmpty()) {
            System.out.println("  [ERROR] Vehicle number cannot be empty.");
            return;
        }

        manager.searchVehicle(vNum);
    }

    // --------------------------------------------------------
    // Case 6: History submenu
    // --------------------------------------------------------
    private static void handleHistory() {
        System.out.println("\n  ----- Parking History Menu -----");
        System.out.println("  1. Full Parking History (Linked List)");
        System.out.println("  2. Recent Operations (Stack)");
        System.out.println("  3. Waiting Queue (Queue)");
        System.out.print  ("  Enter choice: ");
        int sub = readInt("");

        switch (sub) {
            case 1: manager.viewHistory();           break;
            case 2: manager.viewRecentOperations();  break;
            case 3: manager.viewWaitingQueue();       break;
            default: System.out.println("  Invalid sub-choice.");
        }
    }

    // --------------------------------------------------------
    // Safe integer reader — prevents crashes on bad input
    // --------------------------------------------------------
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  [ERROR] Please enter a valid number.");
            }
        }
    }
}
