import java.util.Scanner;

/**
 * Alton Jackson
 * Description: Tests the Apple class by creating two apple objects, 
 * one using the default constructor and one using the parameterized constructor 
 * with user input, demonstrating validation and output.
 */
public class appleTester {

    public static void main(String[] args) {
        // Initialize Scanner for user input
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("Welcome to the Apple tester!!!");
        System.out.println("--------------------------------");

        // (a) Create the 1st apple object using the default constructor
        System.out.println("Creating the first apple!");
        apple apple1 = new apple();
        
        System.out.println("Default values of the first apple object:");
        apple1.writeOutput();

        // ------------------------------------------------
        // (b) Create the 2nd apple object using the parameterized constructor
        // ------------------------------------------------
        
        System.out.println("\nEnter the type of the second apple object:");
        String userType = keyboard.nextLine();
        
        System.out.println("Enter the weight of the second apple object:");
        // Use a loop to handle potential non-double input gracefully, 
        // though the prompt implies a direct read of double.
        double userWeight = 0.0;
        if (keyboard.hasNextDouble()) {
            userWeight = keyboard.nextDouble();
        } else {
            System.out.println("Invalid input format for weight. Defaulting to 0.0.");
            keyboard.next(); // Consume the invalid token
        }
        
        System.out.println("Enter the price of the second apple object:");
        double userPrice = 0.0;
        if (keyboard.hasNextDouble()) {
            userPrice = keyboard.nextDouble();
        } else {
            System.out.println("Invalid input format for price. Defaulting to 0.0.");
            keyboard.next(); // Consume the invalid token
        }
        
        // Clean up newline character left by nextDouble()
        keyboard.nextLine(); 
        
        System.out.println("\nCreating the second apple object!");
        // Create the 2nd object using the parameterized constructor
        // This constructor will automatically handle validation and print error messages
        apple apple2 = new apple(userType, userWeight, userPrice);

        System.out.println("\nValues of the second apple object:");
        apple2.writeOutput();
        
        System.out.println("\n--------------------------------");
        System.out.println("Apple tester finished.");

        // Close scanner
        keyboard.close();
    }
}
