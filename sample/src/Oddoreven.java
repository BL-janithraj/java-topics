public class Oddoreven {
    static void check(int a, int b) {
        for(int i = a; i<=b; i++) {
            if(i%2==1) {
                System.out.println("oddNumber = "+ i);
            } else if(i%2==0) {
                System.out.println("evenNumber = "+ i);
            }
        }
    }

    public static void main(String[] args) {
        check(1,10);
    }
}
