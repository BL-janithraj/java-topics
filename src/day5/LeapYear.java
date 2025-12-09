package day5;
import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a 4-digit year: ");
        int year = scanner.nextInt();

        // Check if year is a 4-digit number
        if (year < 1000 || year > 9999) {
            System.out.println("Invalid Input! Please enter a 4-digit year.");
            return;
        }

        // Leap year logic:
        // 1. Year divisible by 4 → possible leap year
        // 2. If divisible by 100 → must also be divisible by 400 to be leap year
        boolean isLeap = false;

        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    isLeap = true;
                }
            } else {
                isLeap = true;
            }
        }

        if (isLeap) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is NOT a Leap Year.");
        }

    }
}
