//Alton Jackson
import java.util.Scanner;

/**
 * The DistanceConverter class allows the user to enter a distance in meters
 * and then convert that distance to kilometers, inches, or feet based on a
 * menu selection. It includes input validation and a continuous operation loop.
 */
public class DistanceConverter {

    // Constant definitions for conversion factors 
    private static final double METERS_TO_KM = 0.001;
    private static final double METERS_TO_INCHES = 39.37;
    private static final double METERS_TO_FEET = 3.281;

    /**
     * Converts a distance from meters to kilometers and displays the result.
     * Formula: kilometers = meters * 0.001
     * * @param meters The distance in meters to convert.
     */
    public static void showKilometers(double meters) {
        
        double kilometers = meters * METERS_TO_KM;
        System.out.printf("\n%.2f meters is equal to %.4f kilometers.\n", meters, kilometers);
    }

    /**
     * Converts a distance from meters to inches and displays the result.
     * Formula: inches = meters * 39.37
     * * @param meters The distance in meters to convert.
     */
    public static void showInches(double meters) {
        // Calculate inches
        double inches = meters * METERS_TO_INCHES;
        System.out.printf("\n%.2f meters is equal to %.4f inches.\n", meters, inches);
    }

    /**
     * Converts a distance from meters to feet and displays the result.
     * Formula: feet = meters * 3.281
     * * @param meters The distance in meters to convert.
     */
    public static void showFeet(double meters) {
        // Calculate feet
        double feet = meters * METERS_TO_FEET;
        System.out.printf("\n%.2f meters is equal to %.4f feet.\n", meters, feet);
    }

    /**
     * The main method runs the distance conversion program. It handles user
     * input for the initial distance, performs validation, and manages the menu loop.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double distanceInMeters;

        // --- Input and Validation Phase ---
        System.out.println("--- Distance Conversion Tool ---");
        System.out.print("Please enter a distance in meters (non-negative value): ");

        // Check if the user entered a valid number
        if (!scanner.hasNextDouble()) {
            System.err.println("Error: Invalid input. Please enter a numerical distance.");
            System.exit(1); // Quit the program on invalid type
        }
        
        distanceInMeters = scanner.nextDouble();

        // Perform required input validation: distance must be non-negative
        if (distanceInMeters < 0) {
            System.err.println("Error: Distance cannot be a negative number. Program terminating.");
            System.exit(1); 
        }

        
        int choice;
        
        do {
            // Display the menu of selections
            System.out.println("\n----------------------------------------");
            System.out.println("Current Distance: " + String.format("%.2f", distanceInMeters) + " meters");
            System.out.println("Select a Conversion Option:");
            System.out.println("1. Convert to kilometers");
            System.out.println("2. Convert to inches");
            System.out.println("3. Convert to feet");
            System.out.println("4. Quit the program");
            System.out.print("Enter your choice (1-4): ");
            
            // Handle case where user enters non-integer for choice
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                
                 
                switch (choice) {
                    case 1:
                        showKilometers(distanceInMeters);
                        break;
                    case 2:
                        showInches(distanceInMeters);
                        break;
                    case 3:
                        showFeet(distanceInMeters);
                        break;
                    case 4:
                        System.out.println("\nThank you for using the Distance Converter. Goodbye!");
                        break; 
                    default:
                        System.out.println("Invalid option. Please enter a number between 1 and 4.");
                }
            } else {
                
                String invalidInput = scanner.next(); 
                System.out.println("Invalid input '" + invalidInput + "'. Please enter a number (1-4).");
                choice = 0; 
            }
            
        } while (choice != 4);

        scanner.close(); 
    }
}
