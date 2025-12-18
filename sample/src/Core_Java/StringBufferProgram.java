package Core_Java;

import java.util.Scanner;

public class StringBufferProgram {
    public static void main(String[] args) {
        StringBuffer s1 = new StringBuffer("abcd");
        StringBuffer s2 = new StringBuffer("abcdef");
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s1.equals((s2)));
        System.out.println(s1.insert(3, "dfg"));
      //  System.out.println(s2.reverse());
        System.out.println(s2.delete(1,2));
        System.out.println(s2.append(("h")));

        // checking the given value is palindrome or not
        Scanner sc1 = new Scanner(System.in);
              String data1 = sc1.next();
        StringBuffer set1 = new StringBuffer(data1);
        set1.reverse();
        String data2 = set1.toString();
        if(data1.equals(data2)) {
            System.out.println("its a palindrome");
        } else {
            System.out.println("its not a palindrome");
        }
    }
}
