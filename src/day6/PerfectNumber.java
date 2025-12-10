package day6;

import java.util.Scanner;

public class PerfectNumber {
    static void perfectNumber(int num) {
        int sum = 0;
        for (int i = 1; i<=num/2; i++) {
            if (num % i == 0) {
                sum = sum + i;
            }
        }

        if (sum == num) {
            System.out.println("its a perfect number ");

        } else {
            System.out.println("its not a perfect number ");
        }

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        perfectNumber(n);
    }
}
