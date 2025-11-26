/**
 * Alton Jackson
 * Description: Defines the Apple class with attributes for type, weight, and price.
 * It includes constructors, accessors (getters), and mutators (setters) with strict validation.
 */
public class apple {

    // Instance variables (attributes)
    private String type;
    private double weight; // in kilograms
    private double price;

    // --- Validation Constants ---
    private static final String DEFAULT_TYPE = "Gala";
    private static final double DEFAULT_WEIGHT = 0.5;
    private static final double DEFAULT_PRICE = 0.88;
    private static final String[] VALID_TYPES = {"Red Delicious", "Golden Delicious", "Gala", "Granny Smith"};
    private static final double MIN_WEIGHT_KG = 0.0;
    private static final double MAX_WEIGHT_KG = 2.0;
    private static final double MIN_PRICE = 0.0;

    // ------------------------------------------------
    // 1. Constructors
    // ------------------------------------------------

    /**
     * Default Constructor
     * Sets attributes to default, valid values.
     */
    public apple() {
        // Use default values directly as they are guaranteed to be valid
        this.type = DEFAULT_TYPE;
        this.weight = DEFAULT_WEIGHT;
        this.price = DEFAULT_PRICE;
    }

    /**
     * Parameterized Constructor
     * Uses mutators to set attributes, which includes validation.
     * @param xType The type of the apple (String)
     * @param xWeight The weight of the apple in kg (double)
     * @param xPrice The price of the apple (double)
     */
    public apple(String xType, double xWeight, double xPrice) {
        // We use the mutators, which return true on success and false on failure (and set defaults).
        // We capture the results to print the required error messages in the tester class.
        
        // Attempt to set values using the mutators.
        boolean typeSet = setType(xType);
        boolean weightSet = setWeight(xWeight);
        boolean priceSet = setPrice(xPrice);
        
        // Output the specific error messages if validation failed, as required by the sample output
        if (!typeSet) {
            System.out.println("Invalid value for type!");
        }
        if (!weightSet) {
            System.out.println("Invalid value for weight!");
        }
        if (!priceSet) {
            System.out.println("Invalid value for price!");
        }
    }
    
    // ------------------------------------------------
    // 2. Accessors (Getters)
    // ------------------------------------------------

    public String getType() {
        return this.type;
    }

    public double getWeight() {
        return this.weight;
    }

    public double getPrice() {
        return this.price;
    }

    // ------------------------------------------------
    // 3. Mutators (Setters) - MUST CHECK FOR VALID VALUES
    // ------------------------------------------------

    /**
     * Sets the apple type. If invalid, sets type to null and returns false.
     * @param xType The new type.
     * @return true if the type was valid and set, false otherwise.
     */
    public boolean setType(String xType) {
        boolean isValid = false;
        // Check if the input type matches one of the valid types (case-insensitive for robustness)
        for (String validType : VALID_TYPES) {
            if (validType.equalsIgnoreCase(xType)) {
                isValid = true;
                break;
            }
        }

        if (isValid) {
            this.type = xType;
            return true;
        } else {
            // Set to a value that reflects the invalid state as per sample output
            this.type = null; 
            return false;
        }
    }

    /**
     * Sets the apple weight. If invalid, sets weight to 0.0 and returns false.
     * Weight must be between 0.0 kg and 2.0 kg.
     * @param xWeight The new weight.
     * @return true if the weight was valid and set, false otherwise.
     */
    public boolean setWeight(double xWeight) {
        // Weight must be > 0.0 and <= 2.0
        if (xWeight > MIN_WEIGHT_KG && xWeight <= MAX_WEIGHT_KG) {
            this.weight = xWeight;
            return true;
        } else {
            // Set to 0.0 kg as per sample output
            this.weight = 0.0;
            return false;
        }
    }

    /**
     * Sets the apple price. If invalid (i.e., negative), sets price to 0.0 and returns false.
     * Price must be non-negative.
     * @param xPrice The new price.
     * @return true if the price was valid and set, false otherwise.
     */
    public boolean setPrice(double xPrice) {
        // Price must be non-negative
        if (xPrice >= MIN_PRICE) {
            this.price = xPrice;
            return true;
        } else {
            // Set to $0.0 as per sample output
            this.price = 0.0;
            return false;
        }
    }

    // ------------------------------------------------
    // 4. Method
    // ------------------------------------------------

    /**
     * Displays the values of the instance variables to the console.
     */
    public void writeOutput() {
        // Handle null type case gracefully
        String displayType = (this.type == null) ? "null" : this.type; 
        
        System.out.println("Type: " + displayType);
        System.out.printf("Weight: %.1f kg\n", this.weight); // Use 1 decimal place for consistency with sample
        System.out.printf("Price: $%.2f\n", this.price);     // Use 2 decimal places for currency
    }
}

