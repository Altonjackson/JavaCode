// Alton Jackson

public class CruiseShip extends Ship {
    
    // Instance Variables
    private int passengerCapacity;
    private int numberOfCrewMembers;

    /**
     * Constructor for the CruiseShip class.
     * @param name The name of the ship.
     * @param launchDate The ship's launch date (mm/dd/yyyy).
     * @param passengerCapacity The maximum number of passengers.
     * @param numberOfCrewMembers The total number of crew members.
     */
    public CruiseShip(String name, String launchDate, int passengerCapacity, int numberOfCrewMembers) {
        // Calls the constructor of the parent Ship class
        super(name, launchDate); 
        this.passengerCapacity = passengerCapacity;
        this.numberOfCrewMembers = numberOfCrewMembers;
    }

    // --- Accessor (Getter) Methods ---

    /**
     * Retrieves the passenger capacity.
     * @return The maximum number of passengers.
     */
    public int getPassengerCapacity() {
        return passengerCapacity;
    }

    /**
     * Retrieves the number of crew members.
     * @return The number of crew members.
     */
    public int getNumberOfCrewMembers() {
        return numberOfCrewMembers;
    }

    // --- Mutator (Setter) Methods ---

    /**
     * Sets the passenger capacity.
     * @param passengerCapacity The new maximum number of passengers.
     */
    public void setPassengerCapacity(int passengerCapacity) {
        this.passengerCapacity = passengerCapacity;
    }

    /**
     * Sets the number of crew members.
     * @param numberOfCrewMembers The new number of crew members.
     */
    public void setNumberOfCrewMembers(int numberOfCrewMembers) {
        this.numberOfCrewMembers = numberOfCrewMembers;
    }

    // --- Utility Methods ---

    /**
     * Overrides the toString method inherited from the Ship class.
     * **Required Output:** Displays the ship's name, passenger capacity, and crew count.
     * @return A string representation of the CruiseShip object.
     */
    @Override
    public String toString() {
        // Accessing the name via the public getter inherited from the Ship class
        return "Name: " + getName() + 
               "\nPassenger Capacity: " + passengerCapacity + 
               "\nCrew: " + numberOfCrewMembers;
    }
}