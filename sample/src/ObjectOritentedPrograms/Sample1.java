package ObjectOritentedPrograms;


class C {
    int a = 50;
    static int b = 80;
    void demo() {
        System.out.println("this is a non static method");
    }

    static void emo() {
        System.out.println("this is a static method");
    }
}
public class Sample1 {
    public static void main(String[] args) {
        System.out.println(C.b);
        C c1 = new C();
        System.out.println(c1.a);
        c1.demo();
        C.emo();
    }
}
