package Collection;

import java.util.HashSet;
import java.util.Set;

class Demo {
    int id;
    String name;
    Demo(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return id +"-"+ name;
    }


    @Override
    public int hashCode() {
        return id + name.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        Demo d1 = (Demo) obj;
        return id == d1.id && name.equals(d1.name);
    }
}
public class MainSetProgram {
    public static void main(String[] args) {
        Demo d1 = new Demo(1, "janithraj1");
        Demo d2 = new Demo(2, "janithraj2");
        Demo d3 = new Demo(3, "janithraj2");

        Set s1 = new HashSet();
        s1.add(d1);
        s1.add(d2);
        s1.add(d3);


        for(Object o1 : s1) {
            System.out.println(o1);
        }
    }
}
