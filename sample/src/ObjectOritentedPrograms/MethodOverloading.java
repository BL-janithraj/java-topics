package ObjectOritentedPrograms;

class Ab {
    void add() {
        System.out.println(" this is  a A class Value");
    }
}

class Bc extends Ab {
    void add() {
        System.out.println("this is a b class value");
    }
}
public class MethodOverloading {
    public static void main(String[] args) {
        Bc bc = new Bc();
        bc.add();
    }
}
