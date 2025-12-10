package ObjectOritentedPrograms;

public class Marker {
    static int a = 10;
    int b = 60;
    static int x =10;
    int y = 9 ;
    static void add() {
        System.out.println("its a static method");
    }

    void sub() {
        System.out.println("its a non static method");
    }

}


class MainClass {
    public static void main(String[] args) {
        System.out.println(Marker.a);
        Marker.add();
        System.out.println(new Marker().b);
        new Marker().sub();

        Marker.x = 200;
        System.out.println(Marker.x);

    Marker m = new Marker();
    m.y = 67;
    m.y = 79;
        System.out.println(m.y);
//        Marker.x = 200;
//        System.out.println(Marker.x);

    }
}
