package ObjectOritentedPrograms;

public class ConstructorPrograms {
    int no;
    String name;
    double price;
    ConstructorPrograms(int arg1, String arg2, double arg3){
        no = arg1;
        name = arg2;
        price = arg3;
    }
    public static void main(String[] args) {
        ConstructorPrograms p1 = new ConstructorPrograms(5, "abc", 45.5);
        System.out.println(p1.no);
        System.out.println(p1.name);
        System.out.println(p1.price);
        ConstructorPrograms p2 = new ConstructorPrograms(8, "cde", 50.5);
        System.out.println(p2.no);
        System.out.println(p2.name);
        System.out.println(p2.price);

    }
}
