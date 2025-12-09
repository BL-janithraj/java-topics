package day5;

import java.util.Scanner;

public class HarmonicValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the Harmonic Value N (N must be > 0): ");
        int N = scanner.nextInt();

        // Validate input
        if (N <= 0) {
            System.out.println("Invalid Input! N must be a positive integer.");
            return;
        }

        double harmonicValue = 0.0;

        // Compute harmonic series: 1/1 + 1/2 + ... + 1/N
        for (int i = 1; i <= N; i++) {
            harmonicValue += 1.0 / i;
        }

        System.out.println("The " + N + "th Harmonic Value is: " + harmonicValue);
    }
}
