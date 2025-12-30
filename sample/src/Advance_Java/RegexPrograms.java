package Advance_Java;

interface A {
    void add ();
}

public class RegexPrograms {
    public static void main(String[] args) {
       A a1 = () -> { System.out.println("hello"); };


       a1.add();
        String str = "a";
        String s1 = "abc";
        String s2 = "";
        System.out.println(s1.compareTo(s2));
        boolean bn = str.matches("a{2,3}");
        System.out.println(bn);
    }
}
