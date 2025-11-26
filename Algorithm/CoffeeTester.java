// Alton Jackson

import java.util.Scanner;

/**
 * The CoffeeTester class is the main program for the Coffee Hour Project.
 * It creates and tests two instances of the Coffee class.
 */
public class CoffeeTester {

    public static void main(String[] args) {
        
        Scanner keyboard = new Scanner(System.in);

        System.out.println("Welcome to Coffee Hour!!! ☕");
        System.out.println("---");

        Coffee coffee1 = new Coffee(); 
        Coffee coffee2 = new Coffee();

        System.out.print("What’s the name of the first coffee? ");
        // Mutator test: Set name
        coffee1.setName(keyboard.nextLine());

        System.out.print("What’s the caffeine content (50-300 mg)? ");
        int content1 = keyboard.nextInt();
        // Mutator test: Set caffeine content (includes range check logic)
        coffee1.setCaffeineContent(content1);

        // Consume the rest of the line (newline character) for next string input
        keyboard.nextLine();
        System.out.println("---");

        // --- Data Entry and Mutator Verification for Coffee 2 ---

        System.out.print("What’s the name of the second coffee? ");
        // Mutator test: Set name
        coffee2.setName(keyboard.nextLine());

        System.out.print("What’s the caffeine content (50-300 mg)? ");
        int content2 = keyboard.nextInt();
        // Mutator test: Set caffeine content
        coffee2.setCaffeineContent(content2);

        // Close scanner after all input is gathered
        keyboard.close();
        System.out.println("---");


        // Test Accessor and RiskyAmount for Coffee 1
        System.out.printf("It would take %.1f cups of %s before it’s dangerous to drink more.\n",
                          coffee1.riskyAmount(), coffee1.getName());
        
        // Test Accessor and RiskyAmount for Coffee 2
        System.out.printf("It would take %.1f cups of %s before it’s dangerous to drink more.\n",
                          coffee2.riskyAmount(), coffee2.getName());

        System.out.println("---");
        
        // Example of Verifying Accessors and Defaults (not strictly required for output,
        // but good for showing full verification)
        System.out.println("Verification Check (Coffee 1 - Name/Content): " + coffee1.getName() + " / " + coffee1.getCaffeineContent() + "mg");
        System.out.println("Verification Check (Coffee 2 - Name/Content): " + coffee2.getName() + " / " + coffee2.getCaffeineContent() + "mg");
        System.out.println("\nCoffee Hour project complete.");
    }
}