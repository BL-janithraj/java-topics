package ObjectOritentedPrograms;

public class RealmePhone {
    String phoneName = "reamle";
    static double price = 30000.00;
     void ram () {
         System.out.println("I'm a realme");

     }

     static void procceser() {
         System.out.println("it is a snapdrogran procceser");
     }

    public static void main(String[] args) {
        System.out.println(new RealmePhone().phoneName);
        System.out.println(price);
        new RealmePhone().ram();
        new RealmePhone().procceser();
    }


}
