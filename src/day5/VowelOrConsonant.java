package day5;

import java.util.Scanner;

public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char a = sc.next().charAt(0);
         char ch = Character.toLowerCase(a);
        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            System.out.println("its a vowel charater");

        } else {
            System.out.println("not a vowel charater");
        }


    }
}
