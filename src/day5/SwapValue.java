package day5;

import java.util.Scanner;

public class SwapValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int temp = a;
        a = b;
        b = temp;

        // without using temp value

//        a = a + b;
//        b = a - b;
//        a = a - b;

        System.out.println("value of a is = " + a);
        System.out.println("value of b is = " + b);
    }
}
