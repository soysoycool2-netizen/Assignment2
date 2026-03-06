package problemdomain;

public class Sedan extends Vehicle {
    private String trunkSize;

    public Sedan(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity, String trunkSize) {
        super(carId, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.trunkSize = trunkSize;
    }

    public String getTrunkSize() { return trunkSize; }

    private String getFormattedTrunkSize() {
        switch (trunkSize.toUpperCase()) {
            case "L": return "Large/spacious Trunk";
            case "S": return "Small Trunk";
            case "M": return "Moderate Trunk";
            default: return trunkSize;
        }
    }
    
    @Override
    public String formatForSave() { return super.formatForSave() + ";" + trunkSize; }

    @Override
    public String toString() { return super.toString() + String.format("%n%-18s %s", "Trunk Size:", getFormattedTrunkSize()); }
}