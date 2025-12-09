package day5;

import java.util.Scanner;

public class FlipCoinPercentage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of times to flip the coin (positive integer): ");
        int flips = scanner.nextInt();

        if (flips <= 0) {
            System.out.println("Invalid input! Please enter a positive integer.");
            return;
        }

        int headsCount = 0;
        int tailsCount = 0;

        for (int i = 0; i < flips; i++) {
            // Generate random value between 0.0 and 1.0
            double result = Math.random();

            if (result < 0.5) {
                tailsCount++;
            } else {
                headsCount++;
            }
        }

        double headsPercentage = ((double) headsCount / flips) * 100;
        double tailsPercentage = ((double) tailsCount / flips) * 100;

        System.out.println("Total Flips: " + flips);
        System.out.println("Heads: " + headsCount + " → " + headsPercentage + "%");
        System.out.println("Tails: " + tailsCount + " → " + tailsPercentage + "%");

    }
}
