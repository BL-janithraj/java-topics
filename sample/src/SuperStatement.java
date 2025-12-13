class A1 {
    A1(int arg1) {
        System.out.println ("this is A class int ");
    }
}

class B2 extends A1 {
    B2(double arg1) {
        super(10 );
        System.out.println("this is a  double B2");
    }
}

class C1 extends B2 {
    C1() {
        super(99.00);
        System.out.println("this is a  int C");
    }
}


public class SuperStatement {
    public static void main(String[] args) {
      //  B2 b1 = new B2(1.00);
        C1 c1 = new C1();
    }
}
