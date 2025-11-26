// Alton Jackson

import java.util.Scanner;
import java.util.Random;

public class RockPaperScissorsGame {

    private static final int MAX_ROUNDS = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain;
        do {
            
            int playerScore = 0;
            int computerScore = 0;
            int roundCount = 1;

            System.out.println("--- Welcome to Rock, Paper, Scissors! ---");
            System.out.println("The first player to win " + MAX_ROUNDS + " rounds (or the highest score after 3 rounds) is the champion!");

            while (roundCount <= MAX_ROUNDS) {
                System.out.println("\n===== ROUND " + roundCount + " =====");
                System.out.println("Current Score: Player: " + playerScore + " | Computer: " + computerScore);

                System.out.print("Enter your choice (rock, paper, or scissors): ");
                String playerMove = scanner.nextLine().trim().toLowerCase();

                int computerInt = random.nextInt(3) + 1;
                String computerMove = getComputerMove(computerInt);

                System.out.println("Computer chose: " + computerMove);

                if (!playerMove.equals("rock") && !playerMove.equals("paper") && !playerMove.equals("scissors")) {
                    computerScore++;
                    System.out.println("Invalid choice! The computer automatically scores 1 point.");
                } else {
                    if (playerMove.equals(computerMove)) {
                        System.out.println("It's a draw! No points awarded.");
                    } else if (
                        (playerMove.equals("rock") && computerMove.equals("scissors")) ||
                        (playerMove.equals("paper") && computerMove.equals("rock")) ||
                        (playerMove.equals("scissors") && computerMove.equals("paper"))
                    ) {
                        playerScore++;
                        System.out.println("You win this round! (+1 point)");
                    } else {
                        computerScore++;
                        System.out.println("Computer wins this round! (+1 point)");
                    }
                }

                roundCount++; 
            }
            declareOverallWinner(playerScore, computerScore);
            System.out.print("\nDo you want to play another game? (Type 'Yes' or 'No'): ");
            String replayChoice = scanner.nextLine().trim().toLowerCase();
            playAgain = replayChoice.equals("yes");

        } while (playAgain); 

        System.out.println("\nThank you for playing! Goodbye.");
        scanner.close(); 
    }

    public static String getComputerMove(int choice) {
        String move;
        if (choice == 1) {
            move = "rock";
        } else if (choice == 2) {
            move = "paper";
        } else {
            move = "scissors";
        }
        return move;
    }

    public static void declareOverallWinner(int finalPlayerScore, int finalComputerScore) {
        System.out.println("\n--- FINAL RESULTS ---");
        System.out.println("Player Final Score: " + finalPlayerScore);
        System.out.println("Computer Final Score: " + finalComputerScore);

        if (finalPlayerScore > finalComputerScore) {
            System.out.println("Congratulations! You are the Overall Winner!");
        } else if (finalComputerScore > finalPlayerScore) {
            System.out.println("The Computer is the Overall Winner! Better luck next time.");
        } else {
            System.out.println("It's an overall tie! A well-matched game.");
        }
    }
}
