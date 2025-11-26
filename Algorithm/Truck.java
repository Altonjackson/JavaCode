//Alton Jackson
    
public class Truck extends Vehicle {
    // Attributes unique to Truck
    private double loadCapacity; // Nonnegative tons (decimal)
    private double towingCapacity; // Nonnegative tons (decimal)

    // Default Values unique to Truck
    private static final double DEFAULT_CAPACITY = 0.0;

    /**
     * Default Constructor. Sets truck-specific attributes to default values
     * and calls the Vehicle's default constructor.
     */
    public Truck() {
        super();
        this.loadCapacity = DEFAULT_CAPACITY;
        this.towingCapacity = DEFAULT_CAPACITY;
    }

    /**
     * Parameterized Constructor.
     * @param manufacturerName The name of the vehicle manufacturer.
     * @param numberOfCylinders The number of cylinders (must be > 0).
     * @param ownersName The name of the vehicle owner.
     * @param loadCapacity The truck's load capacity (must be >= 0).
     * @param towingCapacity The truck's towing capacity (must be >= 0).
     */
    public Truck(String manufacturerName, int numberOfCylinders, String ownersName,
                 double loadCapacity, double towingCapacity) {
        
        // Call the superclass parameterized constructor (which handles validation for Vehicle attributes)
        super(manufacturerName, numberOfCylinders, ownersName); 
        
        // Use mutators to apply validation checks for Truck attributes
        setLoadCapacity(loadCapacity);
        setTowingCapacity(towingCapacity);
    }

    // Accessors (Getters)
    
    public double getLoadCapacity() {
        return loadCapacity;
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    // Mutators (Setters) with Validation
    
    public void setLoadCapacity(double loadCapacity) {
        // Must be a nonnegative number
        if (loadCapacity >= 0) {
            this.loadCapacity = loadCapacity;
        } else {
            System.err.println("Error: Load capacity must be non-negative. Setting to default.");
            this.loadCapacity = DEFAULT_CAPACITY;
        }
    }

    public void setTowingCapacity(double towingCapacity) {
        // Must be a nonnegative number
        if (towingCapacity >= 0) {
            this.towingCapacity = towingCapacity;
        } else {
            System.err.println("Error: Towing capacity must be non-negative. Setting to default.");
            this.towingCapacity = DEFAULT_CAPACITY;
        }
    }

    /**
     * Overrides the Vehicle's equals method.
     * Returns true if all properties of the Vehicle and Truck are equal.
     * @param other The object to compare against.
     * @return true if the objects are considered equal, false otherwise.
     */
    @Override
    public boolean equals(Object other) {
        // First, check the superclass's equality (handles self, null, and class mismatch checks)
        if (!super.equals(other)) {
            return false;
        }
        
        // Ensure the class is exactly Truck (and not a Vehicle object)
        if (this.getClass() != other.getClass()) {
            return false;
        }
        
        // Cast the object to a Truck
        Truck otherTruck = (Truck) other;
        
        // Compare Truck-specific attributes
        return Double.compare(this.loadCapacity, otherTruck.loadCapacity) == 0 &&
               Double.compare(this.towingCapacity, otherTruck.towingCapacity) == 0;
    }
    
    /**
     * Overrides the Vehicle's toString method.
     * Returns the Vehicle's toString along with the load and towing capacity.
     * @return A formatted String representation of the Truck object.
     */
    @Override
    public String toString() {
        // Start with the superclass's details
        String result = super.toString();
        
        // Append Truck-specific details
        result += "\nLoad Capacity: " + loadCapacity +
                  "\nTowing Capacity: " + towingCapacity;
                  
        return result;
    }
}

