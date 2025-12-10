package day6;

import java.util.Scanner;

public class FibonacciSeries {
    static void fib (int n) {
        int a = 0; int b = 1, c = 0;
        if(n==0) {
            System.out.print(0);
        } else {
            System.out.print(0);
            System.out.print(1);
            n = n-2;
            while (n>0) {
                c = a+b;
                System.out.print(c);
                a=b;
                b=c;
                n--;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        fib(n);
    }
}
