
 abstract  class Father1 {

  abstract   void chlid1(int num1, int num2);
     abstract   void chlid2(int num1, int num);

        }

        class Father2 extends Father1 {
    void chlid1(int num1, int num2) {
        System.out.println("this is a Father 2 class");
        System.out.println("tha value is = "+ (num1+num2));
    }

    void chlid2(int num1, int num2) {
        System.out.println("this is a chlid 2 class");
        System.out.println("tha value is = "+ (num1+num2));
    }

        }



public class AbstractionProgram {
    public static void main(String[] args) {
        Father1 f1 = new Father2();
        f1.chlid1(4,5);
        f1.chlid2(8,9);
    }
}
