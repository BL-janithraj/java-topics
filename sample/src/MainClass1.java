interface Calculator {
    double pi = 3.14;
    void add(double a, double b);
    void sub(double a, double b);
}

class Subclass implements  Calculator {
    public void add(double a, double b) {
        System.out.println(a+b);
    }

    public void sub(double a, double b) {
        System.out.println(a-b);
    }
}


public class MainClass1 {
    public static void main(String[] args) {
        Calculator c1 = new Subclass();
        c1.add(25.9, 45.66);
        c1.sub(66.9, 55.6);
    }
}
