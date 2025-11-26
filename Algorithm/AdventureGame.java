 // Alton Jackson
import java.util.Scanner;

/**
 * A football-themed "Choose Your Own Adventure" game.
 * The player makes quarterback decisions on the final drive.
 */
public class AdventureGame {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to 'The Final Play'!");
        System.out.println("The championship is on the line. There are 10 seconds left, and you're the quarterback.");
        System.out.println("You're on the opponent's 20-yard line, facing a 4th and 5.");
        System.out.println("You can either go for the win or play it safe.");
        System.out.println();
        System.out.println("What's your plan for the final play?");
        System.out.println("1. Throw a pass to your star wide receiver.");
        System.out.println("2. Run the ball yourself.");
        System.out.println("3. Hand the ball off to the running back.");
        System.out.println();
        System.out.print("Enter your choice (1, 2, or 3): ");

        int choice1 = 0;
        
        while (true) {
            try {
                choice1 = input.nextInt();
                if (choice1 >= 1 && choice1 <= 3) {
                    break;
                } else {
                    System.out.print("Invalid choice. Please enter 1, 2, or 3: ");
                }
            } catch (Exception e) {
                System.out.print("Invalid input. Please enter a number: ");
                input.nextLine(); 
            }
        }
        input.nextLine(); 

        if (choice1 == 1) {
            System.out.println();
            System.out.println("You drop back, scanning the field for your star receiver.");
            System.out.println("Do you throw a short pass or a deep pass?");
            System.out.println("1. Short pass (5 yards).");
            System.out.println("2. Deep pass (20 yards).");
            System.out.print("What do you do? (Enter 1 or 2): ");
            int choice2a = input.nextInt();

            if (choice2a == 1) {
                System.out.println("The short pass is perfect! The receiver catches it and runs for a touchdown!");
                System.out.println("Final Score: You win!");
                System.out.println("Ending: The Winning Pass.");
            } else if (choice2a == 2) {
                boolean isWRcovered = (Math.random() < 0.5); 
                System.out.println("You launch a deep pass into the end zone.");
                System.out.println("Your receiver is running... Is he covered? (covered/open): ");
                input.nextLine(); 
                String wrStatus = input.nextLine(); 

                if (wrStatus.equalsIgnoreCase("open") && !isWRcovered) {
                    
                    System.out.println("He's wide open! The ball lands perfectly in his hands for the touchdown!");
                    System.out.println("Final Score: You win!");
                    System.out.println("Ending: The Hail Mary Hero.");
                } else {
                    
                    System.out.println("He's covered! The defender tips the ball, and it's intercepted.");
                    System.out.println("Final Score: You lose.");
                    System.out.println("Ending: The Interception.");
                }
            }
        } else if (choice1 == 2) {
            
            System.out.println();
            System.out.println("You decide to run it yourself. You see a defender approaching.");
            System.out.println("Do you juke to the left or to the right?");
            System.out.println("1. Juke left.");
            System.out.println("2. Juke right.");
            System.out.print("Which way do you go? (Enter 1 or 2): ");
            int choice2b = input.nextInt();

            if (choice2b == 1) {
            
                System.out.println("You juke left, but the defender is too fast and tackles you just shy of the goal line.");
                System.out.println("Time expires. Final Score: You lose.");
                System.out.println("Ending: The Close Call.");
            } else if (choice2b == 2) {
                
                System.out.println("You juke right, and the defender misses! The end zone is in sight.");
                System.out.println("Do you have enough stamina to break through? (yes/no): ");
                input.nextLine(); 
                String stamina = input.nextLine(); 

                if (stamina.equalsIgnoreCase("yes")) {
                    
                    System.out.println("You push through the remaining defenders and score a touchdown! What a play!");
                    System.out.println("Final Score: You win!");
                    System.out.println("Ending: The Unstoppable Quarterback.");
                } else {
                    
                    System.out.println("Your legs give out just before the end zone, and you're tackled.");
                    System.out.println("Time expires. Final Score: You lose.");
                    System.out.println("Ending: The Gassed Quarterback.");
                }
            }

        } else if (choice1 == 3) {
            
            System.out.println();
            System.out.println("You decide to hand the ball off to your running back. How far from the goal is he?");
            System.out.print("Enter his distance from the goal line in yards: ");
            int yardsToGoal = input.nextInt(); 

           
            if (yardsToGoal < 5) {
                
                System.out.println("He's so close! He pushes through the line and scores a touchdown!");
                System.out.println("Final Score: You win!");
                System.out.println("Ending: The Power Run.");
            } else {
                
                System.out.println("The running back is a bit further out. You both need to be perfectly in sync.");
                System.out.println("Are you and your running back on the same page? (Enter true or false): ");
                boolean inSync = input.nextBoolean();

                
                boolean defenseDistracted = (Math.random() > 0.5); 

                if (inSync && defenseDistracted) {
                 
                    System.out.println("You both pull off a perfect fake handoff! The defense is fooled, and you run it in yourself!");
                    System.out.println("Final Score: You win!");
                    System.out.println("Ending: The Perfect Deception.");
                } else {
                    
                    System.out.println("The defense is not fooled, and your running back fumbles the ball on the handoff.");
                    System.out.println("The game is over. Final Score: You lose.");
                    System.out.println("Ending: The Fumble.");
                }
            }
        }

        System.out.println();
        System.out.println("Thanks for playing 'The Final Play'!");
        input.close();
    }
}

