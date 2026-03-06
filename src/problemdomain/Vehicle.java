package problemdomain;

public abstract class Vehicle {
    private long carId;
    private String vehicleType;
    private String subtype;
    private int speed;
    private double fuel;
    private int seats;
    private int year;
    private String drivetrain;
    private int price;
    private int quantity; 

    public Vehicle(long carId, String vehicleType, String subtype, int speed, double fuel, int seats, int year, String drivetrain, int price, int quantity) {
        this.carId = carId;
        this.vehicleType = vehicleType;
        this.subtype = subtype;
        this.speed = speed;
        this.fuel = fuel;
        this.seats = seats;
        this.year = year;
        this.drivetrain = drivetrain;
        this.price = price;
        this.quantity = quantity;
    }

    public boolean isAvailable() { return this.quantity > 0; }
    public void checkout() { if (isAvailable()) { this.quantity--; } }

    public long getCarId() { return carId; }
    public String getVehicleType() { return vehicleType; }
    public String getSubtype() { return subtype; }
    public int getQuantity() { return quantity; }
    public String getDrivetrain() { return drivetrain; } // Needed for SUV search
    
    // Formats the shared attributes back into a semicolon string for saving
    public String formatForSave() {
        return carId + ";" + vehicleType + ";" + subtype + ";" + speed + ";" + fuel + ";" + seats + ";" + year + ";" + drivetrain + ";" + price + ";" + quantity;
    }

    @Override
    public String toString() {
        return String.format("%-18s %d%n%-18s %s%n%-18s %s%n%-18s %d%n%-18s %.1f%n%-18s %d%n%-18s %d%n%-18s %s%n%-18s %d%n%-18s %d",
                "Car ID:", carId, "Vehicle Type:", vehicleType, "Sub Type:", subtype, "Speed:", speed,
                "Fuel:", fuel, "Number of Seats:", seats, "Year:", year, "DriveTrain:", drivetrain,
                "Price:", price, "Available:", quantity);
    }
}