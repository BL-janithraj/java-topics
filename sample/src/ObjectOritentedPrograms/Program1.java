package ObjectOritentedPrograms;




class A {
    static int a = 10;
    int b = 52;
    static void add() {
        System.out.println("this is a static method = " + a);
        A p1 = new A();
        System.out.println("this is a non static method = " + p1.b);
    }
    void add(int n) {
        System.out.println("this is a static method = " + a);
        System.out.println("this is a non static method = " + b);
    }
}

public class Program1 {

    public static void main(String[] args) {
        System.out.println("***************************class2");
        System.out.println(A.a);
        A.add();
        A p = new A();
        p.add(8);

    }

}




