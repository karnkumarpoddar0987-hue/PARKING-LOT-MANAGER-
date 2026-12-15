@echo off
echo.
echo  Compiling Parking Lot Manager...
echo.
javac -d out src\Vehicle.java src\ParkingSlot.java src\ParkingTicket.java src\ParkingHistory.java src\StackManager.java src\QueueManager.java src\ParkingLot.java src\ParkingManager.java src\Main.java

if %errorlevel% neq 0 (
    echo  [ERROR] Compilation failed. Check your Java installation.
    pause
    exit /b 1
)

echo  Compilation successful! Starting application...
echo.
java -cp out Main
pause
