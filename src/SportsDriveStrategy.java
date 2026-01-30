/** Concrete strategy: sports driving */
public class SportsDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Driving fast and sporty!");
    }
}