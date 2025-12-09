package day5;

import java.util.Scanner;

public class PrimeFactors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number to find its prime factors: ");
        int N = scanner.nextInt();

        if (N <= 1) {
            System.out.println("No prime factors for numbers less than or equal to 1");
            return;
        }

        System.out.println("Prime factors of " + N + " are:");

        // Step 1: Extract all factors of 2
        while (N % 2 == 0) {
            System.out.print(2 + " ");
            N /= 2;
        }

        // Step 2: Try odd factors using i * i <= N
        for (int i = 3; i * i <= N; i += 2) {
            while (N % i == 0) {
                System.out.print(i + " ");
                N /= i;
            }
        }

        // Step 3: If remaining N > 2, it is a prime number
        if (N > 2) {
            System.out.print(N);
        }
    }
}
