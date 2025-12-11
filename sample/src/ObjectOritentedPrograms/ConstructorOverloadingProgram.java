package ObjectOritentedPrograms;

public class ConstructorOverloadingProgram {
    int num;
    String name;
    long phoneNo;
    ConstructorOverloadingProgram()  {
        System.out.println("this is a no arg constructor");
    }

    ConstructorOverloadingProgram(int num, String name)  {
        System.out.println("this is a 2 arg constructor");
        this.num = num;
        this.name = name;

    }

    ConstructorOverloadingProgram(int num, String name, long phoneNo) {
        System.out.println("this is a 3 arg constructor");
        this.num = num;
        this.name = name;
        this.phoneNo = phoneNo;
    }

    public static void main(String[] args) {
        ConstructorOverloadingProgram c1 = new ConstructorOverloadingProgram();
        ConstructorOverloadingProgram c2 = new ConstructorOverloadingProgram(40, "abcd");
        System.out.println(c2.num);
        System.out.println(c2.name);
        ConstructorOverloadingProgram c3 = new ConstructorOverloadingProgram(50, "abcde", 987676543);
        System.out.println(c3.num);
        System.out.println(c3.name);
        System.out.println(c3.phoneNo);
    }
}
