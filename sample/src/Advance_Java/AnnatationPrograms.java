package Advance_Java;

class Sample1 {
void add () {
    System.out.println("this is A class methods");
}

@Deprecated
void sub() {
    System.out.println("this is sub method");
}
}

public class AnnatationPrograms extends Sample1 {
    @Override
    void add() {
        System.out.println("this is B class methods");
    }



    public static void main(String[] args) {
        Sample1 sample = new Sample1();
        sample.add();
        sample.sub();
    }

}
