package day2;

import java.util.Scanner;

class Practice {
    public static void main(String[] args) {
        // 1. Read a single Digit Number and write in word
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();

                if (n == 1) {
                    System.out.println("One");
                } else if (n == 2) {
                    System.out.println("Two");
                } else if(n==3) {
                    System.out.println("Three");
           } else if(n==4) {
        System.out.println("four");
    } else if(n==5) {
        System.out.println("five");
        }
                else if(n==6) {
                    System.out.println("six");
                }
                else if(n==7) {
                    System.out.println("seven");
                }
                else if(n==8) {
                    System.out.println("eight");
                }
                else if (n==9) {
                    System.out.println("nine");
                }
                else {
                    System.out.println("invalid value");
                }

                // 2. Read a Number 1,10,100,1000 and display unit, ten hundred

        int num = sc.nextInt();
                System.out.println("enter the possible numbers");
                if (num == 1) {
                    System.out.println("Unit");
                } else if (num == 10) {
                    System.out.println("ten");
                }  else if  (num == 100) {
                    System.out.println("hundred");
                } else if (num == 1000) {
                    System.out.println("thousand");
                }


    }
}
