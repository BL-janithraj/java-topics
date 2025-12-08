package day2;

import java.util.Scanner;

public class Distance {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Taking input values
        System.out.print("Enter x value: ");
        int x = scanner.nextInt();

        System.out.print("Enter y value: ");
        int y = scanner.nextInt();

        // Calculate distance using formula: distance = sqrt(x*x + y*y)
        double distance = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));

        // Display result
        System.out.println("day2.Distance from (" + x + ", " + y + ") to (0, 0) is: " + distance);

        scanner.close();
    }
}
