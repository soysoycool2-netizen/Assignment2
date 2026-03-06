package problemdomain;

public class Hatchback extends Vehicle {
    private String hatchType;

    public Hatchback(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity, String hatchType) {
        super(carId, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.hatchType = hatchType;
    }

    public String getHatchType() { return hatchType; }

    private String getFormattedHatchType() {
        switch (hatchType.toUpperCase()) {
            case "S": return "Standard Liftgate";
            case "T": return "Split Liftgate";
            case "P": return "Power Liftgate";
            default: return hatchType;
        }
    }
    
    @Override
    public String formatForSave() { return super.formatForSave() + ";" + hatchType; }

    @Override
    public String toString() { return super.toString() + String.format("%n%-18s %s", "Hatch Type:", getFormattedHatchType()); }
}