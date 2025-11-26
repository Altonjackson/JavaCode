// Alton Jackson
    
public class Car extends Vehicle {
    // Attributes unique to Car
    private double gasMileage; // Nonnegative gallons (decimal)
    private int numberOfPassengers; // Nonnegative whole number

    // Default Values unique to Car
    private static final double DEFAULT_MILEAGE = 0.0;
    private static final int DEFAULT_PASSENGERS = 0;

    /**
     * Default Constructor. Sets car-specific attributes to default values
     * and calls the Vehicle's default constructor.
     */
    public Car() {
        super();
        this.gasMileage = DEFAULT_MILEAGE;
        this.numberOfPassengers = DEFAULT_PASSENGERS;
    }

    /**
     * Parameterized Constructor.
     * @param manufacturerName The name of the vehicle manufacturer.
     * @param numberOfCylinders The number of cylinders (must be > 0).
     * @param ownersName The name of the vehicle owner.
     * @param gasMileage The car's gas mileage (must be >= 0).
     * @param numberOfPassengers The number of passengers (must be >= 0).
     */
    public Car(String manufacturerName, int numberOfCylinders, String ownersName,
               double gasMileage, int numberOfPassengers) {
               
        // Call the superclass parameterized constructor (which handles validation for Vehicle attributes)
        super(manufacturerName, numberOfCylinders, ownersName); 
        
        // Use mutators to apply validation checks for Car attributes
        setGasMileage(gasMileage);
        setNumberOfPassengers(numberOfPassengers);
    }

    // Accessors (Getters)
    
    public double getGasMileage() {
        return gasMileage;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    // Mutators (Setters) with Validation
    
    public void setGasMileage(double gasMileage) {
        // Must be a nonnegative number
        if (gasMileage >= 0) {
            this.gasMileage = gasMileage;
        } else {
            System.err.println("Error: Gas mileage must be non-negative. Setting to default.");
            this.gasMileage = DEFAULT_MILEAGE;
        }
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        // Must be a nonnegative number
        if (numberOfPassengers >= 0) {
            this.numberOfPassengers = numberOfPassengers;
        } else {
            System.err.println("Error: Number of passengers must be non-negative. Setting to default.");
            this.numberOfPassengers = DEFAULT_PASSENGERS;
        }
    }

    /**
     * Overrides the Vehicle's equals method.
     * Returns true if all properties of the Vehicle and Car are equal.
     * @param other The object to compare against.
     * @return true if the objects are considered equal, false otherwise.
     */
    @Override
    public boolean equals(Object other) {
        // First, check the superclass's equality (handles self, null, and class mismatch checks)
        if (!super.equals(other)) {
            return false;
        }
        
        // Ensure the class is exactly Car (and not a Vehicle object)
        if (this.getClass() != other.getClass()) {
            return false;
        }
        
        // Cast the object to a Car
        Car otherCar = (Car) other;
        
        // Compare Car-specific attributes
        return Double.compare(this.gasMileage, otherCar.gasMileage) == 0 &&
               this.numberOfPassengers == otherCar.numberOfPassengers;
    }
    
    /**
     * Overrides the Vehicle's toString method.
     * Returns the Vehicle's toString along with the gas mileage and number of passengers.
     * @return A formatted String representation of the Car object.
     */
    @Override
    public String toString() {
        // Start with the superclass's details
        String result = super.toString();
        
        // Append Car-specific details
        result += String.format("\nGas Mileage: %.1f gallons", gasMileage) +
                  "\nNumber of Passengers: " + numberOfPassengers;
                  
        return result;
    }
}

