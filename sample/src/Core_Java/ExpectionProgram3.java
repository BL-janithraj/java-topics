package Core_Java;

public class ExpectionProgram3
{
    public static void main(String[] args) {

        m1();
    }

    public static  void m1() {
        System.out.println("this is m1 method");
        m2();
    }

    public static void m2 () {
        System.out.println("this is m2 method");
        try{
            System.out.println(10/0);
        } catch (Exception e) {
            System.out.println(10/5);
        }

    }
}
