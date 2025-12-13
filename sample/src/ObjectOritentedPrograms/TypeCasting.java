package ObjectOritentedPrograms;

public class TypeCasting {
    public static void main(String[] args) {
        byte b =25;
        int x = b;
        int y = (int)b;
        double z = b;
        System.out.println(b);
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
        char ch = 'a';
        int d = (int)ch;
        System.out.println(ch);
        System.out.println(d);

        for (int i = 'A'; i <= 'Z'; i++) {
            System.out.println((char) i);
        }

    }
}
