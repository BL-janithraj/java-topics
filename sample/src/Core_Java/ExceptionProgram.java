package Core_Java;

public class ExceptionProgram {
    public static void main(String[] args) {
        try {
            int n1 = 10;
            int n2 = 0;
            int n3 = 0;
            System.out.println(n1/n2);
        }  catch(Exception e1) {
            int n1 = 10;
            int n2 = 5;
            System.out.println(n1/n2);
        }  finally {
            System.out.println("over the programs");
        }


    }
}
