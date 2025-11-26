//Alton Jackson

import java.util.Scanner;

/**
 * The GasPriceAnalyzer program calculates the average gas price over 7
 * consecutive days and identifies which days had prices above that average.
 * This uses fundamental Java structures appropriate for a beginner algorithms class.
 */
public class GasPriceAnalyzer {

   
    private static final int DAYS = 7;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double[] prices = new double[DAYS];
        double totalSum = 0.0;

        
        System.out.println("--- 7-Day Gas Price Tracker ---");
        
        
        for (int i = 0; i < DAYS; i++) {
            System.out.printf("Enter the gas price (per gallon) on Day %d: ", i + 1);
            
            // Input validation: Ensure the user enters a valid numerical price.
            if (scanner.hasNextDouble()) {
                double price = scanner.nextDouble();
                prices[i] = price; // Store the price in the array at index i
                totalSum += price; // Add the price to the running total sum
            } else {
               
                System.err.println("Error: Invalid input. Please enter a numerical price. Program terminating.");
                scanner.close();
                System.exit(1); // Quit the program
            }
        }
        
        // --- PHASE 2: Calculation of Average ---
        double averagePrice = totalSum / DAYS;

        // Display the calculated average price
        System.out.printf("\nThe average price for 1 gallon of gas during the last %d days = $%.2f\n", DAYS, averagePrice);

        // --- PHASE 3: Comparison and Output ---
        
        System.out.println("\nThe price was above average on:");

        // Loop through the array again (second pass) to compare each price.
        boolean aboveAverageFound = false;
        for (int i = 0; i < DAYS; i++) {
            // Check if the current day's price is strictly greater than the average price.
            if (prices[i] > averagePrice) {
                // If it is above average, print the Day number (i+1) and the price.
                System.out.printf("Day %d: $%.2f\n", i + 1, prices[i]);
                aboveAverageFound = true;
            }
        }
        
        
        if (!aboveAverageFound) {
            System.out.println("None of the days had a price above the average.");
        }

        scanner.close();
    }
}
