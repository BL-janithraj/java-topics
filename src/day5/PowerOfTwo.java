package day5;

import java.util.Scanner;

public class PowerOfTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the power value N (0 to 30): ");
        int N = scanner.nextInt();

        // Validate range
        if (N < 0 || N >= 31) {
            System.out.println("Invalid Input! N must be between 0 and 30 (inclusive).");
            return;
        }

        System.out.println("Powers of 2 up to 2^" + N + ":");

        int power = 1; // 2^0 = 1

        for (int i = 0; i <= N; i++) {
            System.out.println("2^" + i + " = " + power);
            power = power * 2; // compute next power
        }
    }
}
