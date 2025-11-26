//Alton Jackson

public class Vehicle {

    // Attributes
    private String manufacturerName;
    private int numberOfCylinders;
    private String ownersName;

    // Default Values
    private static final String DEFAULT_MANUFACTURER = "Unknown";
    private static final int DEFAULT_CYLINDERS = 4;
    private static final String DEFAULT_OWNER = "No Owner";

    /**
     * Default Constructor. Sets all attributes to default values.
     */
    public Vehicle() {
        this(DEFAULT_MANUFACTURER, DEFAULT_CYLINDERS, DEFAULT_OWNER);
    }

    /**
     * Parameterized Constructor.
     * @param manufacturerName The name of the vehicle manufacturer.
     * @param numberOfCylinders The number of cylinders (must be > 0).
     * @param ownersName The name of the vehicle owner.
     */
    public Vehicle(String manufacturerName, int numberOfCylinders, String ownersName) {
        // Set default values initially
        this.manufacturerName = DEFAULT_MANUFACTURER;
        this.numberOfCylinders = DEFAULT_CYLINDERS;
        this.ownersName = DEFAULT_OWNER;
        
        // Use mutators to apply validation checks
        setManufacturerName(manufacturerName);
        setNumberOfCylinders(numberOfCylinders);
        setOwnersName(ownersName);
    }

    // Accessors (Getters)
    
    public String getManufacturerName() {
        return manufacturerName;
    }

    public int getNumberOfCylinders() {
        return numberOfCylinders;
    }

    public String getOwnersName() {
        return ownersName;
    }

    // Mutators (Setters) with Validation
    
    public void setManufacturerName(String manufacturerName) {
        if (manufacturerName != null && !manufacturerName.trim().isEmpty()) {
            this.manufacturerName = manufacturerName;
        } else {
            System.err.println("Error: Manufacturer name cannot be empty. Setting to default.");
            this.manufacturerName = DEFAULT_MANUFACTURER;
        }
    }

    public void setNumberOfCylinders(int numberOfCylinders) {
        // Must be greater than 0
        if (numberOfCylinders > 0) {
            this.numberOfCylinders = numberOfCylinders;
        } else {
            System.err.println("Error: Number of cylinders must be positive. Setting to default.");
            this.numberOfCylinders = DEFAULT_CYLINDERS;
        }
    }

    public void setOwnersName(String ownersName) {
        if (ownersName != null && !ownersName.trim().isEmpty()) {
            this.ownersName = ownersName;
        } else {
            System.err.println("Error: Owner's name cannot be empty. Setting to default.");
            this.ownersName = DEFAULT_OWNER;
        }
    }

    /**
     * Overrides the Object class's equals method.
     * Returns true if the names (manufacturer and owner) and the number of cylinders are equal.
     * @param other The object to compare against.
     * @return true if the objects are considered equal based on key attributes, false otherwise.
     */
    @Override
    public boolean equals(Object other) {
        // Check for self-comparison
        if (this == other) {
            return true;
        }
        // Check for null or different class type
        if (other == null || this.getClass() != other.getClass()) {
            return false;
        }
        
        // Cast the object to a Vehicle
        Vehicle otherVehicle = (Vehicle) other;
        
        // Compare key attributes
        return this.manufacturerName.equals(otherVehicle.manufacturerName) &&
               this.numberOfCylinders == otherVehicle.numberOfCylinders &&
               this.ownersName.equals(otherVehicle.ownersName);
    }
    
    /**
     * Overrides the Object class's toString method.
     * Returns a String containing the Manufacturer’s name, number of cylinders, and the owner's name.
     * @return A formatted String representation of the Vehicle object.
     */
    @Override
    public String toString() {
        return "Manufacturer's Name: " + manufacturerName +
               "\nNumber Of Cylinders: " + numberOfCylinders +
               "\nOwner's Name: " + ownersName;
    }
}

