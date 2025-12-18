package Core_Java;

import java.lang.reflect.Array;
import java.util.Arrays;

public class StringProgram {
    public static void main(String[] args) {
        String s1 = new String();
        String s2 = new String("abc");
        char[] ch = {'a', 'b', 'c', 'd', 'e'};
        String s3 = new String(ch);
        String s4 = "janithraj";
        String s5 = "janithraj";
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
        System.out.println(s3.hashCode());
        System.out.println(s4.equals((s5)));
        System.out.println("***********************");
        String sam1 = "java";
        String sam2 = "java";
        System.out.println(sam1);
        System.out.println(sam2);
        String sam3 = new String("java");
        String sam4 = new String("java");
        System.out.println(sam3);
        System.out.println(sam4);
        System.out.println(sam1 == sam2);
        System.out.println(sam3.equals((sam4)));
        String name = "java developer";
        // length
        System.out.println(name.length());
        // toLowerCase
        System.out.println(name.toLowerCase());
        // toUpperCase
        System.out.println(name.toUpperCase());
        // startsWith
        System.out.println(name.startsWith("java"));
        //  endsWith
        System.out.println(name.endsWith("loper"));
        // indexof
        System.out.println(name.indexOf("a"));
        // trim
        System.out.println(name.trim());
        // contains
        System.out.println(name.contains("ja"));
        // split
        System.out.println(name.split(" "));
        // replace
        System.out.println(name.replace("a", "*"));
        // substring
        System.out.println(name.substring(2,5));
        // equals
        System.out.println(sam1.equals(sam2));
        String []ss = name.split("");

        String text = "apple banana orange";
        String[] fruits = text.split(" ");
        System.out.println(Arrays.toString(fruits));

        for (String fruit : fruits) {
            System.out.println(fruit);
        }
        // check the given string is palindrome or not
        String name1 = "madam";
        String name2 = "";
        String name3 = name1.toLowerCase().trim();

        for(int i = name3.length()-1; i>=0; i--) {
            name2 = name2 + name3.charAt(i);
        }

        System.out.println(name2);
        if (name3.equals(name2)) {
            System.out.println("its a palindrome");
        } else {
            System.out.println("its not a palindrome");
        }


    }
}
