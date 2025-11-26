// Alton Jackson

public class Ship {
    
    // Instance Variables
    private String name;
    private String launchDate; // Stored as String in format: mm/dd/yyyy
    
    // Constant for handling invalid launch dates
    private static final String DEFAULT_LAUNCH_DATE = "01/01/1990"; 

    /**
     * Constructor for the Ship class.
     * @param name The name of the ship.
     * @param launchDate The ship's launch date (mm/dd/yyyy).
     */
    public Ship(String name, String launchDate) {
        this.name = name;
        // Calls the mutator method to validate the date during construction
        setLaunchDate(launchDate); 
    }

    // --- Accessor (Getter) Methods ---

    /**
     * Retrieves the name of the ship.
     * @return The ship's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Retrieves the launch date of the ship.
     * @return The ship's launch date (mm/dd/yyyy).
     */
    public String getLaunchDate() {
        return launchDate;
    }

    // --- Mutator (Setter) Methods ---

    /**
     * Sets the name of the ship.
     * @param name The new name for the ship.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the launch date of the ship.
     * **Validation Requirement:** Only accepts dates with a year between 1990 and 2019 (inclusive).
     * If the year is invalid, it defaults to 01/01/1990 and prints an error message.
     * @param launchDate The new launch date (mm/dd/yyyy).
     */
    public void setLaunchDate(String launchDate) {
        // Checking for a valid string length and typical format to prevent out-of-bounds error
        if (launchDate != null && launchDate.length() >= 10) {
            
            // Extract the last four characters as the year string
            String yearString = launchDate.substring(6, 10);
            
            try {
                int year = Integer.parseInt(yearString);
                
                // Check if the year falls within the required range (1990-2019)
                if (year >= 1990 && year <= 2019) {
                    this.launchDate = launchDate;
                    return; // Validation passed, exit method
                }
            } catch (NumberFormatException e) {
                // If substring is not a number, it will fall through to default.
            }
        }
        
        // This block executes if the date is invalid (wrong format or outside 1990-2019 range)
        if (this.name != null) { 
             System.out.println("Error: Launch date prior to 1990 or after 2019. Resetting " + this.name + "'s launch date to the default " + DEFAULT_LAUNCH_DATE);
        }
        this.launchDate = DEFAULT_LAUNCH_DATE;
    }

    // --- Utility Methods ---

    /**
     * Overrides the Object class's toString method.
     * **Required Output:** Displays the ship's name and its launch date.
     * @return A string representation of the Ship object.
     */
    @Override
    public String toString() {
        return "Name: " + name + "\nLaunch Date: " + launchDate;
    }
}