package day8;

import java.util.Scanner;

public class SimpleLineCompare {
    static double getLength(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // compareTo-like method
    static int compareLengths(double len1, double len2) {
        if (len1 == len2)
            return 0;
        else if (len1 > len2)
            return 1;
        else
            return -1;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Line Comparison Computation Program");

        // Line 1
        System.out.println("Enter x1 y1 x2 y2 for Line 1:");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        // Line 2
        System.out.println("Enter x3 y3 x4 y4 for Line 2:");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();

        double len1 = getLength(x1, y1, x2, y2);
        double len2 = getLength(x3, y3, x4, y4);

        int result = compareLengths(len1, len2);

        if (result == 0)
            System.out.println("Both lines are equal.");
        else if (result > 0)
            System.out.println("Line 1 is greater.");
        else
            System.out.println("Line 1 is smaller.");

    }
}
