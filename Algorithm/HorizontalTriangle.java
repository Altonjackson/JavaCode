/*
 * Alton Jackson
 * * This program draws a horizontal triangle pattern using asterisks,
 * based on the height provided by the user.
 */

import java.util.Scanner;

public class HorizontalTriangle {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int height;

        System.out.print("Enter the height of the triangle: ");
        height = scanner.nextInt();

        for (int i = 1; i <= height; i++) {
            
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
         // The outer loop controls the number of rows. 
        // We start from 'height - 1' to avoid duplicating the longest row.
        // 'i' represents the current number of asterisks and counts down to 1.
        for (int i = height - 1; i >= 1; i--) {
            
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
        scanner.close();

        System.out.println("End of program!");
    }
}
