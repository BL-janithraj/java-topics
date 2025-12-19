package Core_Java;

public class ExceptionProgram1 {
    public static void main(String[] args) {

        try {
            int n = 10/0;
            System.out.println(n);
        } catch(RuntimeException r) {
            System.out.println("im in RE");
        } catch (Exception e) {
            System.out.println("im in Exception e");
        }
    }
}
