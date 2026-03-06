package problemdomain;

public class Hybrid extends Vehicle {
    private String powerTrain;
    private int electricRange;

    public Hybrid(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity, String powerTrain, int electricRange) {
        super(carId, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price, quantity);
        this.powerTrain = powerTrain;
        this.electricRange = electricRange;
    }

    public String getPowerTrain() { return powerTrain; }

    private String getFormattedPowerTrain() {
        switch (powerTrain.toUpperCase()) {
            case "E": return "Series Hybrid";
            case "A": return "Parallel Hybrid";
            case "PHEV": return "Plug-in Hybrid";
            default: return powerTrain;
        }
    }
    
    @Override
    public String formatForSave() { return super.formatForSave() + ";" + powerTrain + ";" + electricRange; }

    @Override
    public String toString() {
        return super.toString() + String.format("%n%-18s %s%n%-18s %d", "Power Train:", getFormattedPowerTrain(), "Electric Range:", electricRange);
    }
}