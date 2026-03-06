package problemdomain; 

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class application { 
    
    private ArrayList<Vehicle> inventory;

    public application() { 
        inventory = new ArrayList<>();
        loadVehicles(); 
        displayMenu(); 
    }

    private void loadVehicles() {
        try {
            File file = new File("vehicles.txt"); 
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(";");

                long id = Long.parseLong(data[0]);
                String type = data[1];
                String subType = data[2];
                int speed = Integer.parseInt(data[3]);
                double fuel = Double.parseDouble(data[4]);
                int seats = Integer.parseInt(data[5]);
                int year = Integer.parseInt(data[6]);
                String drivetrain = data[7];
                int price = Integer.parseInt(data[8]);
                int quantity = Integer.parseInt(data[9]);

                char firstDigit = data[0].charAt(0);

                switch (firstDigit) {
                    case '1': inventory.add(new Sedan(id, type, subType, speed, fuel, seats, year, drivetrain, price, quantity, data[10])); break;
                    case '2': inventory.add(new Hatchback(id, type, subType, speed, fuel, seats, year, drivetrain, price, quantity, data[10])); break;
                    case '3': inventory.add(new SUV(id, type, subType, speed, fuel, seats, year, drivetrain, price, quantity)); break;
                    case '4': 
                    case '5': inventory.add(new Hybrid(id, type, subType, speed, fuel, seats, year, drivetrain, price, quantity, data[10], Integer.parseInt(data[11]))); break;
                    case '6': inventory.add(new PickupTruck(id, type, subType, speed, fuel, seats, year, drivetrain, price, quantity, data[10], Integer.parseInt(data[11]))); break;
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find vehicles.txt.");
        }
    }

    private void displayMenu() {
        Scanner input = new Scanner(System.in);
        int option = 0;

        while (option != 5) {
            System.out.println("Welcome to DriveMasters");
            System.out.println("Please choose any option below");
            System.out.println("---------------------------------------");
            System.out.println("1\tPurchase Vehicle");
            System.out.println("2\tDisplay Vehicles by Type");
            System.out.println("3\tDisplay Vehicles by Subtype");
            System.out.println("4\tProduce a Random List of Vehicles");
            System.out.println("5\tSave & Exit");
            System.out.print("\nEnter option: ");

            option = input.nextInt();
            input.nextLine(); // Clear newline

            switch (option) {
                case 1: purchaseVehicle(input); break;
                case 2: displayByType(input); break;
                case 3: displayBySubtype(input); break;
                case 4: displayRandomVehicles(input); break;
                case 5: saveAndExit(); break;
                default: System.out.println("Invalid option.\n");
            }
        }
        input.close();
    }

    private void purchaseVehicle(Scanner input) {
        System.out.print("Enter CarId: ");
        long searchId = input.nextLong();
        input.nextLine(); 

        boolean found = false;
        for (Vehicle v : inventory) {
            if (v.getCarId() == searchId) {
                found = true;
                if (v.isAvailable()) {
                    v.checkout();
                    System.out.println("\nThe Vehicle \"" + v.getVehicleType() + " " + v.getSubtype() + "\" has been checked out.\n");
                } else {
                    System.out.println("\nThe vehicle is not available.\n");
                }
                break;
            }
        }
        if (!found) { System.out.println("\nError: Vehicle ID not found.\n"); }
    }

    private void displayByType(Scanner input) {
        System.out.print("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car) ");
        String searchType = input.nextLine();
        
        System.out.println("Matching vehicles:");
        for (Vehicle v : inventory) {
            if (v.getVehicleType().equalsIgnoreCase(searchType)) {
                System.out.println(v.toString());
                System.out.println(); 
            }
        }
    }

    private void displayBySubtype(Scanner input) {
        System.out.println("#\tSub Type");
        System.out.println("1\tSedan");
        System.out.println("2\tHatchBack");
        System.out.println("3\tSUV");
        System.out.println("4\tHybrid");
        System.out.println("5\tPickup Truck");
        System.out.print("\nEnter type of vehicle: ");
        int typeChoice = input.nextInt();
        input.nextLine(); 

        switch (typeChoice) {
            case 1:
                System.out.print("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk): ");
                String trunk = input.nextLine();
                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory) {
                    if (v instanceof Sedan && ((Sedan) v).getTrunkSize().equalsIgnoreCase(trunk)) {
                        System.out.println(v + "\n");
                    }
                }
                break;
            case 2:
                System.out.print("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate): ");
                String hatch = input.nextLine();
                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory) {
                    if (v instanceof Hatchback && ((Hatchback) v).getHatchType().equalsIgnoreCase(hatch)) {
                        System.out.println(v + "\n");
                    }
                }
                break;
            case 3:
                System.out.print("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive): ");
                String drive = input.nextLine();
                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory) {
                    if (v instanceof SUV && v.getDrivetrain().equalsIgnoreCase(drive)) {
                        System.out.println(v + "\n");
                    }
                }
                break;
            case 4:
                System.out.print("Enter a PowerTrain (E for Series Hybrid , A for Parallel Hybrid, PHEV for Plug-in Hybrid): ");
                String power = input.nextLine();
                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory) {
                    if (v instanceof Hybrid && ((Hybrid) v).getPowerTrain().equalsIgnoreCase(power)) {
                        System.out.println(v + "\n");
                    }
                }
                break;
            case 5:
                System.out.print("Enter CargoBeds (SB for Short Beds , EB for Extended Beds, DB for Dump Beds): ");
                String bed = input.nextLine();
                System.out.println("\nMatching Vehicles:");
                for (Vehicle v : inventory) {
                    if (v instanceof PickupTruck && ((PickupTruck) v).getCargoBed().equalsIgnoreCase(bed)) {
                        System.out.println(v + "\n");
                    }
                }
                break;
        }
    }

    private void displayRandomVehicles(Scanner input) {
        System.out.print("Enter number of vehicles to display: ");
        int count = input.nextInt();
        input.nextLine(); 

        System.out.println("\nRandom Vehicles:");
        for (int i = 0; i < count; i++) {
            int randomIndex = (int) (Math.random() * inventory.size());
            System.out.println(inventory.get(randomIndex));
            System.out.println("\n---------------------------------------\n");
        }
    }

    private void saveAndExit() {
        System.out.print("Saving Vehicles... ");
        try {
            PrintWriter writer = new PrintWriter(new File("vehicles.txt"));
            for (Vehicle v : inventory) {
                writer.println(v.formatForSave());
            }
            writer.close();
            System.out.println("Done!\n\nGoodbye!");
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not save to file.");
        }
    }

    public static void main(String[] args) {
        application app = new application();
    }
}