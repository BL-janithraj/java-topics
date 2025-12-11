package ObjectOritentedPrograms;

public class Blocks {
    static int a;
    int b;
    static {
        System.out.println("static blocks");
        a = 20;
        System.out.println(a);
    }

    {
        System.out.println("non-static blocks");
        b = 20;
        System.out.println(b);
    }

    public static void main(String[] args) {
   System.out.println("this is main method");
   Blocks b1 = new Blocks();

    }
}
