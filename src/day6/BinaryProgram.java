package day6;

import java.util.Scanner;

public class BinaryProgram {
    public static String toBinary(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Only non-negative numbers allowed.");
        }

        String binary = "";
        int num = n;

        // Decompose number into powers of 2
        if (num == 0) {
            binary = "0";
        } else {
            while (num > 0) {
                int remainder = num % 2;
                binary = remainder + binary; // prepend remainder
                num = num / 2;
            }
        }

        // Pad with leading zeros to make it 32 bits (4 bytes)
        while (binary.length() < 32) {
            binary = "0" + binary;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative decimal number: ");
        int number = sc.nextInt();

        String binaryString = toBinary(number);
        System.out.println("Binary representation (32 bits): " + binaryString);
    }
}
