package Core_Java;


class C {
    int c = 9;
}
public class ShallowCloneProgram implements Cloneable {

    C c1 = new C();
    int j = 40;
    public static void main(String[] args) throws CloneNotSupportedException {


        ShallowCloneProgram sh1 = new ShallowCloneProgram();
        ShallowCloneProgram sh2 = (ShallowCloneProgram) sh1.clone();
        System.out.println(sh1.c1.c  + "original  class values" + sh1.j);
        sh2.c1.c = 50;
        sh2.j = 60;
        System.out.println(sh2.c1.c  + "clone class values" + sh2.j);


    }
}
