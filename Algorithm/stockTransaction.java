//Alton Jackson

    import java.util.Scanner;
import java.util.InputMismatchException;

public class stockTransaction {

    public static void main(String[] args) {

    
        Scanner scanner = new Scanner(System.in);

    
        double purchasePricePerShare = 0.0;
        int sharesPurchased = 0;
        double salePricePerShare = 0.0;
        int sharesSold = 0;

        try {
            System.out.print("Enter the initial price per share during purchase: ");
            purchasePricePerShare = scanner.nextDouble();

            System.out.print("Enter the number of shares purchased: ");
            sharesPurchased = scanner.nextInt();

            System.out.print("Enter the price per share when the stock was sold: ");
            salePricePerShare = scanner.nextDouble();

            System.out.print("Enter the number of shares sold: ");
            sharesSold = scanner.nextInt();

        } catch (InputMismatchException e) {
            System.out.println("\nError: Invalid input. Please enter a valid number.");
            scanner.close();
            return; // Exit the program on an error.
        }

        if (sharesSold > sharesPurchased) {
            System.out.println("\nError: The number of shares to be sold (" + sharesSold + ") is higher than the number of shares purchased initially (" + sharesPurchased + ").");
            System.out.println("Cannot proceed with the transaction.");
            scanner.close();
            return; // Exit the program.
        }

        // Check for negative input values
        if (purchasePricePerShare <= 0 || sharesPurchased <= 0 || salePricePerShare <= 0 || sharesSold <= 0) {
            System.out.println("\nError: Please enter positive values for all inputs.");
            scanner.close();
            return; // Exit the program.
        }

        // Commission rate is 2% or 0.02
        final double COMMISSION_RATE = 0.02;

        // Calculate the total cost of the purchased shares.
        double totalPurchaseCost = sharesPurchased * purchasePricePerShare;

        // Calculate the commission paid during the purchase.
        double purchaseCommission = totalPurchaseCost * COMMISSION_RATE;

        // Calculate the total amount paid, including the commission.
        double totalPaid = totalPurchaseCost + purchaseCommission;

        // Calculate the total proceeds from the stock sale.
        double totalSaleProceeds = sharesSold * salePricePerShare;

        // Calculate the commission paid during the sale.
        double saleCommission = totalSaleProceeds * COMMISSION_RATE;

        // Calculate the net amount received after the sale commission.
        double totalReceived = totalSaleProceeds - saleCommission;
        
        // Calculate the cost of only the shares that were sold. This is important
        // for an accurate profit/loss calculation.
        double costOfSoldShares = sharesSold * purchasePricePerShare;

        // Calculate the commission paid on the portion of shares being sold.
        double commissionOnSoldShares = costOfSoldShares * COMMISSION_RATE;

        // The total cost basis for the sold shares, including commission.
        double totalCostBasisForSoldShares = costOfSoldShares + commissionOnSoldShares;
        
        // --- Step 3: Calculate Profit or Loss ---
        // Profit or Loss is the total received from the sale minus the total cost
        // of the shares sold (including purchase commission for those shares).
        double profitOrLoss = totalReceived - totalCostBasisForSoldShares;

        // --- Step 4: Display the Results ---
        System.out.println("\n--- Stock Transaction Summary ---");

        // Display purchase details
        System.out.println("Purchase Details:");
        System.out.printf("  Total cost of " + sharesPurchased + " shares: $%.2f%n", totalPurchaseCost);
        System.out.printf("  Purchase commission paid: $%.2f%n", purchaseCommission);
        System.out.printf("  Total amount spent on purchase: $%.2f%n", totalPaid);

        // Display sale details
        System.out.println("\nSale Details:");
        System.out.printf("  Total proceeds from " + sharesSold + " shares: $%.2f%n", totalSaleProceeds);
        System.out.printf("  Sale commission paid: $%.2f%n", saleCommission);
        System.out.printf("  Net amount received from sale: $%.2f%n", totalReceived);

        // Display profit or loss
        System.out.println("\n--- Final Result ---");
        if (profitOrLoss >= 0) {
            System.out.printf("Profit: $%.2f%n", profitOrLoss);
        } else {
            System.out.printf("Loss: $%.2f%n", Math.abs(profitOrLoss));
        }

        // Always close the scanner to prevent resource leaks.
        scanner.close();
    }
}

