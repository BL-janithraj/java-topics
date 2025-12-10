package day6;

import java.util.Scanner;

public class CouponGentrate {

    public static int collectCoupons(int n) {
        int[] coupons = new int[n];   // 0 = not collected, 1 = collected
        int collected = 0;
        int count = 0;

        while (collected < n) {
            int r = (int)(Math.random() * n);  // generate random number
            count++;

            if (coupons[r] == 0) {  // first time collecting this coupon
                coupons[r] = 1;
                collected++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int total = collectCoupons(n);

        System.out.println("Total random numbers generated = " + total);
    }
}
