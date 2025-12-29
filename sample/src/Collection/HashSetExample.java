package Collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class HashSetExample {
    public static void main(String[] args) {
        HashSet h1 = new HashSet();
        h1.add("a");
        h1.add("b");
        h1.add("c");
        h1.add(545);
        for (Object o1 : h1) {
           // System.out.println(o1);
        }

        LinkedHashSet l1 = new LinkedHashSet();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.add(4);
        l1.add(5);

        for (Object o1 : l1) {
            System.out.println(o1);
        }


        System.out.println("***********************");
        TreeSet tt = new TreeSet();
        tt.add(10);
        tt.add(20);
        tt.add(55);
        tt.add(20);
        for (Object o1 : tt) {
            System.out.println(o1);
        }



    }
}
