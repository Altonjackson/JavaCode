// Alton Jackson 

public class CargoShip extends Ship {
    
    // Instance Variables
    private double tonnageDWT; // DWT: dead weight tonnage
    private double maximumSpeed; // in mph

    /**
     * Constructor for the CargoShip class.
     * @param name The name of the ship.
     * @param launchDate The ship's launch date (mm/dd/yyyy).
     * @param tonnageDWT The ship's dead weight tonnage (DWT).
     * @param maximumSpeed The ship's maximum speed (in mph).
     */
    public CargoShip(String name, String launchDate, double tonnageDWT, double maximumSpeed) {
        // Calls the constructor of the parent Ship class
        super(name, launchDate); 
        this.tonnageDWT = tonnageDWT;
        this.maximumSpeed = maximumSpeed;
    }

    // --- Accessor (Getter) Methods ---

    /**
     * Retrieves the dead weight tonnage (DWT).
     * @return The ship's tonnage.
     */
    public double getTonnageDWT() {
        return tonnageDWT;
    }

    /**
     * Retrieves the maximum speed of the ship.
     * @return The maximum speed in mph.
     */
    public double getMaximumSpeed() {
        return maximumSpeed;
    }

    // --- Mutator (Setter) Methods ---

    /**
     * Sets the dead weight tonnage (DWT).
     * @param tonnageDWT The new tonnage.
     */
    public void setTonnageDWT(double tonnageDWT) {
        this.tonnageDWT = tonnageDWT;
    }

    /**
     * Sets the maximum speed of the ship.
     * @param maximumSpeed The new maximum speed in mph.
     */
    public void setMaximumSpeed(double maximumSpeed) {
        this.maximumSpeed = maximumSpeed;
    }

    // --- Utility Methods ---

    /**
     * Overrides the toString method inherited from the Ship class.
     * **Required Output:** Displays the ship's name, tonnage, and maximum speed.
     * @return A string representation of the CargoShip object.
     */
    @Override
    public String toString() {
        // Accessing the name via the public getter inherited from the Ship class
        return "Name: " + getName() + 
               "\nTonnage: " + tonnageDWT + " DWT" + 
               "\nMaximum Speed: " + maximumSpeed + " mph";
    }
}