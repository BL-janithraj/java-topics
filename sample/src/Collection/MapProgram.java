package Collection;

import java.util.*;
import java.lang.*;

public class MapProgram {
    public static void main(String[] args) {
        Map m1 = new HashMap();
        m1.put(1, "a");
        m1.put(2, "b");
        m1.put(3, "c");
        m1.put(4, "d");
        m1.put(2, "e");
//        System.out.println(m1);
//        for(Object o1 : m1.values()) {
//            System.out.println(o1);
//        }

        HashMap<Integer, String> m2  = new HashMap<Integer, String>();
        m2.put(1, "k");
        m2.put(2, "y");
        m2.put(3, "z");
        m2.put(4, "t");
        m2.remove(2, "k");
        m2.put(2, "k");
        System.out.println(m2);

        for( Object o1: m2.values()) {
         System.out.println(o1);
        }

        LinkedHashMap l1 = new LinkedHashMap();
        l1.put(1, 1);
        l1.put(2, 2);
        l1.put(3, 3);
        l1.put(4, 4);
        l1.put(5, 4);

        System.out.println(l1);

        for( Object o1 : l1.values()) {
            System.out.println(o1);
        }




    }
}
