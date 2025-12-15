
class Animal {
    int x = 20;
     int y = 30;
    void eat () {
        System.out.println("Animal class");
    }
}

class Dogs extends Animal {
    int x = 40;
    int y = 50;
    void eat () {
        System.out.println(" dogs class");
    }
}

class Cat extends Dogs {
    int x = 4;
    int y = 5;
    void eat () {
        System.out.println(" cat class");
    }
}

public class ReferenceCastingProgram {
    public static void main(String[] args) {

   Dogs c1 = new Dogs();

   Animal a1 = (Animal)c1;
   System.out.println(a1.x);
   System.out.println(a1.y);
   a1.eat();
if (a1 instanceof Cat) {
    System.out.println("Welcome to cat instance");
    c1 = (Cat) a1;
    System.out.println(c1.x);
    System.out.println(c1.y);
    c1.eat();
}
if (a1 instanceof Dogs){
    System.out.println("Welcome to Dog instance");
    Dogs d1 = (Dogs) a1;
    System.out.println(d1.x);
    System.out.println(d1.y);
    d1.eat();
}




}
}