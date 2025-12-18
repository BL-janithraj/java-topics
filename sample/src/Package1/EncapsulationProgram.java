package Package1;
class Sample1 {
   public  void add() {

    }

     void demo() {

    }

}
class Sample2 extends Sample1 {
    public void add() {
        System.out.println("this is a sample 1 class");
    }

   public   void demo() {
        System.out.println("this is a sample 2 class");
    }
}



public class EncapsulationProgram {
    public static void main(String[] args) {
        Sample1 sam = new Sample2();
       sam.add();
       sam.demo();
    }
}
