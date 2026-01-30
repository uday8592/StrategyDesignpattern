//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Vehicle normalCar = new Vehicle(new NormalDriveStrategy());
        Vehicle sportsCar = new SportsVehicle();
        Vehicle jeep = new OffRoadVehicle();

        normalCar.drive();    // Driving normally.
        sportsCar.drive();    // Driving fast and sporty!
        jeep.drive();         // Driving off-road carefully.

        // Change strategy at runtime (switch normal car to sports)
        normalCar.setDriveStrategy(new SportsDriveStrategy());
        normalCar.drive();    // Driving fast and sporty!

        // Or use off-road strategy temporarily
        sportsCar.setDriveStrategy(new OffRoadDriveStrategy());
        sportsCar.drive();    // Driving off-road carefully.


    }
}