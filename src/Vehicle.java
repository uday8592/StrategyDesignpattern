/** Context class that uses a DriveStrategy */
public class Vehicle {
    private DriveStrategy driveStrategy;

    // Constructor injection (as in your screenshot)
    public Vehicle(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    // Allow changing strategy at runtime
    public void setDriveStrategy(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        driveStrategy.drive();
    }
}