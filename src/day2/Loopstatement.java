package day2;

import java.util.Scanner;

 class Loopstatement {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        // using while loop
        System.out.println("while loop.....");
        System.out.println("Enter the natural number");

        // 1. Write a Program for the sum of n natural numbers eg. Input N=5 output 1+2+3+4+5
        int n = scr.nextInt();
        int sum = 0;
   int i = 1;
        while ( i<=n) {
            sum = sum + i;
            System.out.print(i);

            if(i<n) {
                System.out.print("+");
            }
       i++;
        }
      //  System.out.println(" = " + sum);

     // 2. Write a Program to reverse the integer number eg. Input n=231 reverse is 132.
        System.out.println();
        System.out.println("Enter the reverse value : ");
        int num = scr.nextInt();
        int reverse = 0;
        while(num>0) {
            int rem = num%10;
             reverse = reverse*10 + rem;
            num=num/10;
        }
        System.out.println(reverse);

        // forloop statement

        System.out.println("forloop statement");
        System.out.println("Enter the reverse 2nd method value : ");
        int num1 = scr.nextInt();
        int sum1 = 0;

        for (int j=1; j<=num1; j++) {
            sum1 = sum1 + j;
            System.out.print(sum1);
            if (j < num1) {
                System.out.print("+");
            }
        }
     //   System.out.println(" = " + sum1);

        System.out.println();
        System.out.println("Enter the reverse value2 : ");
        int num2 = scr.nextInt();
        int reverse3 = 0;
      //  while(num2>0) {
        for( ;num2>0; num2=num2/10) {

            int rem = num2 % 10;
            reverse3 = reverse3 * 10 + rem;
        }
       // }
        System.out.println(reverse3);


        // 3. Write a Program to find Palindrome Number
        //eg. Input n=121 then after reverse output is same 121 then it is a palindrome.
        //eg. Input n=321 then after reverse output is not same it's 123 then it is not a palindrome number.
  System.out.println("enter the palindorme number");
        int num4 = scr.nextInt();  int temp = num4;
        int reverse4 = 0;
        //  while(num2>0) {
        for( ;num4>0; num4=num4/10) {
            int rem = num4 % 10;
            reverse4 = reverse4 * 10 + rem;
        }
        // }
        if(temp==reverse4) {
            System.out.println("its a palindrome number");
        } else {
            System.out.println("its not a palindeome number");
        }
    }


}
