 // Alton Jackson
// CSCE 145: Algorithmic Design I

import java.util.Scanner;
import java.text.DecimalFormat;

/**
 * This program calculates the total bill for a software package order based on
 * the quantity ordered and applies a discount if applicable.
 */
public class SoftwareBill {

    public static void main(String[] args) {

        final double RETAIL_PRICE = 99.0;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the total number of software packages ordered:");
        
        if (!input.hasNextInt()) {
            System.out.println("Invalid value for package count! Exiting the program!");
            input.close();
            return; 
        }
        
        int quantity = input.nextInt();
        
        
        if (quantity < 1) {
            System.out.println("Invalid value for package count! Exiting the program!");
            input.close();
            return;
        }

        // Calculate the total bill amount before any discount
        double totalBillBeforeDiscount = quantity * RETAIL_PRICE;

        // Determine the discount percentage based on the quantity
        double discountPercentage = 0.0;
        if (quantity >= 10 && quantity <= 19) {
            discountPercentage = 20.0;
        } else if (quantity >= 20 && quantity <= 49) {
            discountPercentage = 30.0;
        } else if (quantity >= 50 && quantity <= 99) {
            discountPercentage = 40.0;
        } else if (quantity >= 100) {
            discountPercentage = 50.0;
        }

        // Calculate the amount of discount
        double discountAmount = totalBillBeforeDiscount * (discountPercentage / 100);

        // Calculate the total bill after the discount
        double totalBillAfterDiscount = totalBillBeforeDiscount - discountAmount;

        // Use a DecimalFormat object to format output to one decimal place
        DecimalFormat df = new DecimalFormat("0.0");

        // Display the results
        System.out.println(); 
        System.out.println("Total Bill Amount (before discount) = $" + df.format(totalBillBeforeDiscount));
        System.out.println("Amount of discount = $" + df.format(discountAmount));
        System.out.println("Total Bill Amount (after discount) = $" + df.format(totalBillAfterDiscount));

        
        input.close();
    }
}


