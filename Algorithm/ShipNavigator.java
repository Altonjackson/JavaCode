// Alton Jackson

import java.util.Scanner;
import java.util.ArrayList;

public class ShipNavigator {
    
    // Using a static final Scanner is a standard practice for static main methods
    private static final Scanner scanner = new Scanner(System.in); 

    public static void main(String[] args) {
        
        // This array will hold the final ship objects for printing. Using ArrayList for flexibility.
        ArrayList<Ship> fleet = new ArrayList<>();
        
        int cruiseCount = 0;
        int cargoCount = 0;
        
        System.out.println("Welcome to ShipNavigator!!!");
        
        // Loop continues until the requirements are met: 2 CruiseShips and 1 CargoShip.
        while (cruiseCount < 2 || cargoCount < 1) {
            
            System.out.println("\n-------------------------------------------");
            System.out.println("Creating Ship Object #" + (fleet.size() + 1));
            
            // 1. Get Ship Name and Launch Date
            // Prompts the user for input as required.
            System.out.print("Enter the name of the ship: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter its launch date (mm/dd/yyyy): ");
            String launchDate = scanner.nextLine();
            
            // 2. Determine Ship Type
            String shipType;
            boolean created = false;
            
            while (!created) {
                System.out.print("Is it a cruise ship or a cargo ship? ");
                shipType = scanner.nextLine().trim().toLowerCase();
                
                if (shipType.contains("cruise")) {
                    if (cruiseCount < 2) {
                        // Create and store the CruiseShip object
                        fleet.add(createCruiseShip(name, launchDate));
                        cruiseCount++;
                        created = true;
                    } else {
                        System.out.println("Limit reached: Two cruise ships already created. Please enter 'cargo ship'.");
                    }
                } else if (shipType.contains("cargo")) {
                    if (cargoCount < 1) {
                         // Create and store the CargoShip object
                        fleet.add(createCargoShip(name, launchDate));
                        cargoCount++;
                        created = true;
                    } else {
                        System.out.println("Limit reached: One cargo ship already created. Please enter 'cruise ship'.");
                    }
                } else {
                    System.out.println("Invalid input. Please type 'cruise ship' or 'cargo ship'.");
                }
            } // end of inner while loop (ship type selection)
            
            // 3. Check for completion and prompt for continuation (as per example)
            if (cruiseCount == 2 && cargoCount == 1) {
                System.out.println("\n*** All required ship objects have been created. ***");
                break; // Exit the main loop
            }
            
            System.out.print("\nDo you want to construct another ship object? Enter yes or no: ");
            String another = scanner.nextLine().trim().toLowerCase();
            if (another.equals("no")) {
                // Allows for early exit even if not all ships are created, matching the example's flow.
                break; 
            }
        } // end of outer while loop (ship creation)

        // 4. Print Out Final Results
        System.out.println("\n===========================================");
        System.out.println("Final Fleet Details:");
        
        // Iterate through all created Ship objects and print their details
        for (Ship ship : fleet) {
            System.out.println("\nPrinting the ship's details:");
            // Polymorphism: Java automatically calls the correct overridden toString() method (CruiseShip or CargoShip)
            System.out.println(ship.toString()); 
        }
        
        System.out.println("\nGoodbye!");
        scanner.close(); 
    }
    
    /**
     * Helper method to prompt for CruiseShip-specific data and create the object.
     * **Error Handling:** Uses try-catch for robust input reading.
     * @param name The name of the ship.
     * @param launchDate The launch date of the ship.
     * @return The newly created CruiseShip object.
     */
    private static CruiseShip createCruiseShip(String name, String launchDate) {
        int capacity = 0;
        int crew = 0;
        
        try {
            System.out.print("Enter the ship's passenger capacity: ");
            capacity = Integer.parseInt(scanner.nextLine()); 
            
            System.out.print("How many crew members are on this ship? ");
            crew = Integer.parseInt(scanner.nextLine()); 
        } catch (NumberFormatException e) {
            System.out.println("Warning: Invalid number entered. Using default capacity/crew of 0.");
        }
        
        System.out.println("\nCreating a cruise ship...");
        return new CruiseShip(name, launchDate, capacity, crew);
    }

    /**
     * Helper method to prompt for CargoShip-specific data and create the object.
     * **Error Handling:** Uses try-catch for robust input reading.
     * @param name The name of the ship.
     * @param launchDate The launch date of the ship.
     * @return The newly created CargoShip object.
     */
    private static CargoShip createCargoShip(String name, String launchDate) {
        double tonnage = 0.0;
        double speed = 0.0;
        
        try {
            System.out.print("Enter the ship's tonnage (DWT): ");
            tonnage = Double.parseDouble(scanner.nextLine()); 
            
            System.out.print("Enter the maximum speed of the ship (in mph): ");
            speed = Double.parseDouble(scanner.nextLine()); 
        } catch (NumberFormatException e) {
            System.out.println("Warning: Invalid number entered. Using default tonnage/speed of 0.0.");
        }
        
        System.out.println("\nCreating a cargo ship...");
        return new CargoShip(name, launchDate, tonnage, speed);
    }
}