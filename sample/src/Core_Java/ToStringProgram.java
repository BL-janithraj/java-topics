package Core_Java;

public class ToStringProgram {
    public static void main(String[] args) {
        Object o1 = new Object();
        Object o2 = new Object();
        System.out.println(o1.hashCode()+" , "+o2.hashCode());
        String s1 = o1.toString();
        String s2 = o2.toString();
        System.out.println(s1);
        System.out.println(s2);

        System.out.println(o1.equals((o1)));
    }
}
