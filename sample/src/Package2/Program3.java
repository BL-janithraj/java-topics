package Package2;
import Package1.*;

public class Program3 extends Program2 {
    void test() {
        System.out.println(Program1.y);
        test1();
    }

    public static void main(String[] args) {
        Program3 pn = new Program3();
        pn.test();
    }
}


