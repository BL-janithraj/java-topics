public class SwitchCase {

         static void demo(int a) {
             switch (a) {
                 case 1:
                     System.out.println(a + " a");
                     break;

                 case 2 : System.out.println(a + " a" );
                 break;

                 default:  System.out.println(a);
             }

         }

    public static void main(String[] args) {

        demo(2);

    }
}
