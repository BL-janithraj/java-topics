package day6;

import java.util.Scanner;

public class SquareRoot {
    public static double sqrt(double c) {
        if (c < 0) {
            throw new IllegalArgumentException("Input must be nonnegative.");
        }
        if (c == 0) return 0;  // sqrt(0) = 0

        double t = c;           // initial guess
        double epsilon = 1e-15;

        // Newton's method iteration
        while (Math.abs(t - c / t) > epsilon * t) {
            t = (t + c / t) / 2.0;
        }

        return t;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a nonnegative number: ");
        double c = sc.nextDouble();

        double result = sqrt(c);
        System.out.printf("Square root of %.15f is %.15f\n", c, result);
    }
}
