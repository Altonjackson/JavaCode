/**
 * Name: Alton Jackson 
 * CSCE 145: Algorithmic Design I
 *
 * This program calculates the total number of chocolate bars a user can obtain
 * and the number of coupons remaining, starting with a given dollar amount.
 * The core logic uses a loop to continuously redeem 6 coupons for 1 additional
 * chocolate bar, with each new bar providing a new coupon.
 */
import java.util.Scanner;

public class ChocolateVending {

    private static final int COUPONS_PER_BAR = 6;

    public static void main(String[] args) {
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("How many dollars would you like to spend on chocolate from the vending machine?");

        if (!keyboard.hasNextInt()) {
            System.out.println("Invalid value for amount! Exiting the program!");
            keyboard.close();
            return;
        }

        int initialDollars = keyboard.nextInt();
        keyboard.close();

        if (initialDollars < 0) {
            System.out.println("Invalid value for amount! Exiting the program!");
            return;
        }

        int totalBars = initialDollars;
        int coupons = initialDollars;

        while (coupons >= COUPONS_PER_BAR) {
            
            int redeemedBars = coupons / COUPONS_PER_BAR; 
            
            int remainingCoupons = coupons % COUPONS_PER_BAR;
            
            totalBars += redeemedBars;
            
            coupons = remainingCoupons + redeemedBars;
        }

        System.out.println("You can buy " + totalBars + " chocolate bars and will have " + coupons + " coupons left!");
    }
}
