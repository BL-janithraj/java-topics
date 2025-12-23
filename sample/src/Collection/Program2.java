package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class Program2 {
    public static void main(String[] args) {
        Collection <String> c1 = new ArrayList<String>();
        c1.add("data1");
        c1.add("data2");
        c1.add("data3");

        for(Object o1 : c1) {
            System.out.println(o1);
        }


    }
}
