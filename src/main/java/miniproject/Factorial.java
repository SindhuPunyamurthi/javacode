package miniproject;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get number from the user
        System.out.print("Enter a number (0 to 5): ");
        int number = scanner.nextInt();

        int factorial;

        // Calculate factorial using conditional statements
        if (number == 0 || number == 1) {
            factorial = 1;
        } else if (number == 2) {
            factorial = 2;
        } else if (number == 3) {
            factorial = 6;
        } else if (number == 4) {
            factorial = 24;
        } else if (number == 5) {
            factorial = 120;
        } else {
            System.out.println("This program supports numbers from 0 to 5 only.");
            return; // Exit the program
        }

        // Output the result
        System.out.println("Factorial of " + number + " is: " + factorial);
    }
}

