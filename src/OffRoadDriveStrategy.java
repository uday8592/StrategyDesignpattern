/** Concrete strategy: off-road driving */
public class OffRoadDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Driving off-road carefully.");
    }
}