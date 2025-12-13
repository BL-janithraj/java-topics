class A {
    int a =10;

}
class B extends A{
    int b = 30;
}

class C extends B{
    int c = 40;
}
public class InheritanceProgram {
    public static void main(String[] args) {
        C c1 = new C();
        System.out.println(c1.a);
        System.out.println(c1.b);
        System.out.println(c1.c);
    }
}
