package problemdomain;

public class SUV extends Vehicle {
    public SUV(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity) {
        super(carId, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price, quantity);
    }
    // SUV doesn't need extra getters or a custom formatForSave, it uses the superclass perfectly.
}