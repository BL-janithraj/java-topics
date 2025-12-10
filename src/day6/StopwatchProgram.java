package day6;

import java.util.Scanner;

public class StopwatchProgram {
    public static long start() {
        return System.currentTimeMillis(); // returns start time in milliseconds
    }

    // Method to stop the stopwatch and calculate elapsed time
    public static long stop(long startTime) {
        long endTime = System.currentTimeMillis(); // end time in milliseconds
        return endTime - startTime; // elapsed time in milliseconds
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Press Enter to start the stopwatch...");
        sc.nextLine(); // wait for user to press Enter
        long startTime = start();
        System.out.println("Stopwatch started!");

        System.out.println("Press Enter to stop the stopwatch...");
        sc.nextLine(); // wait for user to press Enter
        long elapsed = stop(startTime);

        System.out.println("Stopwatch stopped!");
        System.out.println("Elapsed time: " + elapsed + " milliseconds");
        System.out.printf("Elapsed time: %.3f seconds\n", elapsed / 1000.0);
    }
    }

