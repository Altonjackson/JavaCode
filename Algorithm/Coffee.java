// Alton Jackson

/**
 * The Coffee class represents a single cup of coffee with a name and
 * a measurable caffeine content.
 */
public class Coffee {

    private String name;        
    private int caffeineContent; 

    public static final int MIN_CAFFEINE = 50;
    public static final int MAX_CAFFEINE = 300;

    
    public Coffee() {
        this.name = "none";
        this.caffeineContent = MIN_CAFFEINE; // Default is the minimum allowed 50 mg
    }

    /**
     * Accessor for the coffee's name.
     * @return The name of the coffee.
     */
    public String getName() {
        return name;
    }

    /**
     * Accessor for the coffee's caffeine content.
     * @return The caffeine content in mg.
     */
    public int getCaffeineContent() {
        return caffeineContent;
    }

    // --- Mutator (Setter) Methods ---

    /**
     * Mutator for the coffee's name.
     * @param newName The new name for the coffee. Must be non-null.
     */
    public void setName(String newName) {
        // Ensures the name is not null as required
        if (newName != null) {
            this.name = newName;
        }
    }

    /**
     * Mutator for the coffee's caffeine content.
     * Only accepts values between 50 mg and 300 mg (inclusive).
     * If the value is out of range, the content remains unchanged.
     * @param newContent The new caffeine content in mg.
     */
    public void setCaffeineContent(int newContent) {
        // Enforce the range requirement (50 <= content <= 300)
        if (newContent >= MIN_CAFFEINE && newContent <= MAX_CAFFEINE) {
            this.caffeineContent = newContent;
        } else {
            // Optional: Print a message if the input is rejected
            System.out.println("⚠️ Warning: Caffeine content must be between " +
                                MIN_CAFFEINE + " and " + MAX_CAFFEINE + " mg. Value ignored.");
        }
    }

    // --- Other Methods ---

    /**
     * Calculates the estimated number of coffee cups that can be consumed
     * before it could become a health risk, based on a given formula.
     * Formula: cups amount = 180.0 / ((caffeine content / 100.0) * 6.0)
     * @return The maximum number of cups (as a double) before a risk.
     */
    public double riskyAmount() {
        // Cast 180 and 6 to double to ensure floating-point division
        return 180.0 / ((this.caffeineContent / 100.0) * 6.0);
    }
}