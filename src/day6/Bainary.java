package day6;

import java.util.Scanner;

public class Bainary {
    public static String toBinary(int n) {
        if (n < 0 || n > 255) {
            throw new IllegalArgumentException("Input must be in 0-255 for a byte.");
        }

        String binary = "";
        int num = n;
        if (num == 0) binary = "0";
        while (num > 0) {
            binary = (num % 2) + binary;
            num = num / 2;
        }

        // Pad to 8 bits
        while (binary.length() < 8) {
            binary = "0" + binary;
        }

        return binary;
    }

    public static int swapNibbles(int n) {
        int leftNibble = (n & 0xF0) >> 4;  // upper 4 bits
        int rightNibble = (n & 0x0F) << 4; // lower 4 bits shifted left
        return leftNibble | rightNibble;
    }

    // Check if a number is power of 2
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer (0-255): ");
        int number = sc.nextInt();

        // Convert to binary
        String binaryString = toBinary(number);
        System.out.println("Binary representation: " + binaryString);

        // Swap nibbles
        int swapped = swapNibbles(number);
        String swappedBinary = toBinary(swapped);
        System.out.println("After swapping nibbles: " + swappedBinary);
        System.out.println("Decimal of swapped binary: " + swapped);

        // Check if power of 2
        if (isPowerOfTwo(swapped)) {
            System.out.println(swapped + " is a power of 2.");
        } else {
            System.out.println(swapped + " is NOT a power of 2.");
        }
    }
}
