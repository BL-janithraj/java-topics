package day2;

import java.util.Scanner;

public class ArithmeticOperationsMaxMin {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int a = scr.nextInt();
        int b = scr.nextInt();
        int c = scr.nextInt();

        int q1 = a+b*c;
        int q2 = c+a/b;
        int q3 = a%b+c;
        int q4 = a*b+c;
        int max = q1;
     if (q2>max) {
         max = q2;
     }
     if (q3>max) {
         max = q3;
     }
        if (q4>max) {
            max = q4;
        }

        int min = q1;
        if (q2 < min) min = q2;
        if (q3 < min) min = q3;
        if (q4 < min) min = q4;

        System.out.println("\nMaximum Value = " + max);
        System.out.println("Minimum Value = " + min);
    }
}
