package Collection;

import java.util.Collection;
import java.util.HashSet;

public class WrapperClassProgram {
    public static void main(String[] args) {
        Collection <Integer> c1 = new HashSet <>();
        c1.add(1);
        c1.add(2);
        c1.add(3);
        c1.add(4);
        for(int a : c1) {
            System.out.println(a);
        }

        int num1 = Integer.parseInt("123");
        System.out.println(num1);
        double num2 = Double.parseDouble("123");
        System.out.println(num2);

    }
}
