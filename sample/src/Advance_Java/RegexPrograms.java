package Advance_Java;

public class RegexPrograms {
    public static void main(String[] args) {
        String str = "a";
        String s1 = "abc";
        String s2 = "";
        System.out.println(s1.compareTo(s2));
        boolean bn = str.matches("a{2,3}");
        System.out.println(bn);

    }
}
