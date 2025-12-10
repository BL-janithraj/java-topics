package day6;

import java.util.Scanner;

public class PrimeNumber {
    static void isPrime(int num) {
        boolean isFlag = true;
        if (num<=1) {
            isFlag = false;
        } else {
            for (int i = 2; i<= num/2; i++) {
                if(num%i == 0) {
                    isFlag = false;
                    break;

                }
            }
        }
        if(isFlag) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        isPrime(n);
    }
}
