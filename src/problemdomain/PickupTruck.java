package problemdomain;

public class PickupTruck extends Vehicle {
    private String cargoBed;
    private int cargoCapacity;

    public PickupTruck(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity, String cargoBed, int cargoCapacity) {
        super(carId, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.cargoBed = cargoBed;
        this.cargoCapacity = cargoCapacity;
    }

    public String getCargoBed() { return cargoBed; }

    private String getFormattedCargoBed() {
        switch (cargoBed.toUpperCase()) {
            case "SB": return "Short Bed";
            case "EB": return "Extended Bed";
            case "DB": return "Dump Bed";
            default: return cargoBed;
        }
    }
    
    @Override
    public String formatForSave() { return super.formatForSave() + ";" + cargoBed + ";" + cargoCapacity; }

    @Override
    public String toString() {
        return super.toString() + String.format("%n%-18s %s%n%-18s %d", "Cargo Beds:", getFormattedCargoBed(), "Cargo Capacity:", cargoCapacity);
    }
}