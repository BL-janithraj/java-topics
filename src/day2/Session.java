package day2;

import java.util.Scanner;
class Session {
public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    System.out.print("Enter month (m): ");
    int m = sc.nextInt();

    System.out.print("Enter day (d): ");
    int d = sc.nextInt();

    boolean isSpring = (m == 3 && d >= 20 && d <= 31)
            || (m == 4 && d >= 1 && d <= 30)
            || (m == 5 && d >= 1 && d <= 31)
            || (m == 6 && d >= 1 && d <= 20);

    System.out.println(isSpring);
}
    }


