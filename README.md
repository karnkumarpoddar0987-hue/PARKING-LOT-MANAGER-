# Parking Lot Manager — Core Java + DSA College Project

## How to Run

### Option 1 — Double-click (Windows)
Just double-click `run.bat`. It compiles and starts the app automatically.

### Option 2 — VS Code Terminal / Command Prompt

```
# Step 1: Compile
javac -d out src\Vehicle.java src\ParkingSlot.java src\ParkingTicket.java src\ParkingHistory.java src\StackManager.java src\QueueManager.java src\ParkingLot.java src\ParkingManager.java src\Main.java

# Step 2: Run
java -cp out Main
```

### Requirement
Java JDK 8 or above must be installed.
Check with: `java -version`

---

## Project Structure

```
parking lot manaager 2nd/
├── src/
│   ├── Main.java           → Entry point, menu, input handling
│   ├── Vehicle.java        → Vehicle data model
│   ├── ParkingSlot.java    → Single parking slot
│   ├── ParkingLot.java     → Slot array + HashMap vehicle storage
│   ├── ParkingTicket.java  → Ticket generation
│   ├── ParkingHistory.java → LinkedList-based history
│   ├── StackManager.java   → Stack for recent operations
│   ├── QueueManager.java   → Queue for waiting vehicles
│   └── ParkingManager.java → Business logic coordinator
├── out/                    → Compiled .class files (auto-created)
├── run.bat                 → One-click compile + run
└── README.md
```

---

## DSA Used and Why

| Data Structure | Class | Purpose |
|---|---|---|
| **Array** | `ParkingLot.java` | `ParkingSlot[] slots` — fixed-size array holds all 10 slots. O(1) access by index. |
| **HashMap** | `ParkingLot.java` | `HashMap<String, Vehicle>` — vehicle number as key, O(1) search/insert/delete. |
| **Stack** | `StackManager.java` | LIFO — stores recent operations (park/remove). Most recent shown first. |
| **Queue** | `QueueManager.java` | FIFO — waiting list when lot is full. First vehicle that waited gets the slot first. |
| **Linked List** | `ParkingHistory.java` | `LinkedList<HistoryRecord>` — append history records at tail, O(1). Full chronological log. |

---

## OOP Concepts Used

- **Encapsulation**: All fields are `private`, accessed via getters/setters.
- **Constructors**: Every class initializes its data via constructors.
- **Composition**: `ParkingManager` has-a `ParkingLot`, `ParkingHistory`, `StackManager`, `QueueManager`.
- **Method Overriding**: `toString()` overridden in `Vehicle`, `ParkingSlot`, history records.
- **Static members**: Ticket counter in `ParkingTicket` is `static` to ensure unique IDs.

---

## Sample Run

```
  ╔══════════════════════════════════════╗
  ║       PARKING LOT MANAGER v1.0       ║
  ║    Core Java + DSA College Project    ║
  ╚══════════════════════════════════════╝
  Slots: 10  |  Available: 10  |  Occupied: 0

  ===== PARKING LOT MANAGER =====
  1. Park Vehicle
  2. Remove Vehicle
  3. View Parking Status
  4. Search Vehicle
  5. View All Vehicles
  6. View Parking History
  7. Exit

  Enter your choice: 1

  Enter Vehicle Number : CG04AB1234
  Enter Owner Name     : Karn Kumar
  Enter Vehicle Type (Car/Bike): Car

  Vehicle parked successfully!
  Assigned Parking Slot: 1
  Ticket ID: TICKET101

  +---------------------------------------+
  |        PARKING LOT MANAGER TICKET    |
  +---------------------------------------+
  |  Ticket ID    : TICKET101             |
  |  Vehicle No   : CG04AB1234            |
  |  Owner        : Karn Kumar            |
  |  Type         : Car                   |
  |  Slot Number  : 1                     |
  |  Issued At    : 25-11-2026 07:22:37   |
  +---------------------------------------+
```
