package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

class A {
    int id;
    String name;
    A(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class Program1 {
    public static void main(String[] args) {
        Collection c1 = new ArrayList();
        Collection c2 = new LinkedList();
        c1.add("xyz");
        c1.add("xyz");
        c2.add("abc");
        A a1 = new A(123, "janithraj");
        c1.add(a1);
        c1.remove("abc");
        System.out.println(c1);
        System.out.println(c1.size());
        System.out.println(c1.contains("xyz"));
        System.out.println(c1.isEmpty());
//        c1.clear();
        Iterator i1 = c1.iterator();
        while(i1.hasNext()) {
            Object o1 = i1.next();
            System.out.println(o1);
        }



//        for(Object o1 : c1) {
//            System.out.println(o1 + "list");
//        }
      //  System.out.println(c1);




    }
}
