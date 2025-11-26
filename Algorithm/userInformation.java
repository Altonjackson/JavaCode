import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class userInformation {

    public static void main(String[] args) {
        // Create a Scanner object to read user input from the console
        Scanner scanner = new Scanner(System.in);

        // Variables to store user input
        String firstName;
        String lastName;
        int age;
        String phone;
        String major;
        String year;
        String todaysDate;
        String hobby;
        String dreamDestination;
        String favoriteMovie;

        System.out.println("Hello! Welcome to the User Information program.");

        // 1. Accept and store user input for all fields
        System.out.print("Enter your First Name: ");
        firstName = scanner.nextLine();

        System.out.print("Enter your Last Name: ");
        lastName = scanner.nextLine();

        System.out.print("Enter your Age (in years, e.g., 18): ");
        age = scanner.nextInt();
        scanner.nextLine(); // Consume the newline

        System.out.print("Enter your 10-digit Phone Number (without dashes/parentheses, e.g., 8031234567): ");
        phone = scanner.nextLine();
        
        System.out.print("Enter your Major: ");
        major = scanner.nextLine();

        System.out.print("Enter your Year (Freshman, Sophomore, Junior, or Senior): ");
        year = scanner.nextLine();

        System.out.print("Enter today's Date (mm/dd/yyyy, e.g., 09/03/2025): ");
        todaysDate = scanner.nextLine();

        // Additional questions
        System.out.print("What is one of your favorite hobbies? ");
        hobby = scanner.nextLine();
        
        System.out.print("What is your dream travel destination? ");
        dreamDestination = scanner.nextLine();

        System.out.print("What is your favorite movie? ");
        favoriteMovie = scanner.nextLine();

        // 2. Compute the birth year
        // We'll assume the current year is 2025 for this calculation, based on the example date.
        int currentYear = 2025;
        int birthYear = currentYear - age;

        // 3. Convert the date to European format (dd.mm.yyyy)
        // We use a DateTimeFormatter for robust conversion
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(todaysDate, inputFormatter);
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String europeanDate = date.format(outputFormatter);

        // 4. Modify the phone number format to (xxx)xxx-xxxx
        String formattedPhone = "(" + phone.substring(0, 3) + ")" + phone.substring(3, 6) + "-" + phone.substring(6, 10);

        // 5. Display an interesting intro about the user on the console
        System.out.println("\n--- Interesting User Profile ---");
        System.out.println("Hello, " + firstName + " " + lastName + "!");
        System.out.println("You are a " + year + " student majoring in " + major + ".");
        System.out.println("Based on your age, you were likely born in " + birthYear + ".");
        System.out.println("You can be reached at " + formattedPhone + ".");
        System.out.println("When not studying, your interests include " + hobby + " and watching movies like " + favoriteMovie + ".");
        System.out.println("You dream of traveling to " + dreamDestination + " and recorded this information on " + europeanDate + ".");

        
        scanner.close();
    }
}
