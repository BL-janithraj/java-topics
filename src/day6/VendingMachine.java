package day6;

import java.util.Scanner;

public class VendingMachine {
    static int[] notes = {1000, 500, 100, 50, 10, 5, 2, 1};
    public static void calculateChange(int amount) {
        if (amount == 0) {
            return; // base case
        }

        for (int i = 0; i < notes.length; i++) {
            if (amount >= notes[i]) {
                int count = amount / notes[i];       // number of notes of this denomination
                System.out.println(notes[i] + " Rs : " + count + " note(s)");
                amount = amount - count * notes[i];  // remaining amount
                calculateChange(amount);             // recursive call for remaining amount
                break;                               // exit loop after using largest note
            }
        }
    }

    // Method to count total minimum notes
    public static int countNotes(int amount) {
        int total = 0;
        for (int i = 0; i < notes.length; i++) {
            if (amount >= notes[i]) {
                int count = amount / notes[i];
                total += count;
                amount = amount - count * notes[i];
            }
        }
        return total;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the change amount (Rs): ");
        int amount = sc.nextInt();

        System.out.println("\nNotes to be returned:");
        calculateChange(amount);

        int totalNotes = countNotes(amount);
        System.out.println("\nTotal minimum number of notes needed: " + totalNotes);
    }
}
