package day6;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int reverse = 0;

        while (number != 0) {
            int remainder = number % 10;   // Step a
            reverse = reverse * 10 + remainder;  // Step b
            number = number / 10;          // Step c
        }

        System.out.println("Reversed Number: " + reverse);
    }
}
