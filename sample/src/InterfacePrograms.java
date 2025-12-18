interface Head {
    int x = 40;  // default final & static
    void add();
    void sub();
}

class Tail implements Head {
 public void add () {
System.out.println("this is sub class with add method");
    }

   public void sub (){
     System.out.println("this is sub class with sub method");
    }
}

public class InterfacePrograms {
    public static void main(String[] args) {
        System.out.println(Head.x);
        Head h1 = new Tail ();
        h1.add();
        h1.sub();
    }

}
