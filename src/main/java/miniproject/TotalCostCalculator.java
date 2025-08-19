package miniproject;

import java.util.Scanner;

public class TotalCostCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input costs of items using float datatype
        System.out.print("Enter cost of pencil: ");
        float pencil = scanner.nextFloat();

        System.out.print("Enter cost of pen: ");
        float pen = scanner.nextFloat();

        System.out.print("Enter cost of eraser: ");
        float eraser = scanner.nextFloat();

        // Calculate total cost
        float total = pencil + pen + eraser;

        // Display total bill
        System.out.println("Total cost (without GST): " + total);
    }
}
