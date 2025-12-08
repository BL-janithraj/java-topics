public class Recursion {
    // recursion method ....

    static void print(int n) {
        if(n<=5) {
            System.out.println(n);
            n++;
            print(n);

        }
    }
    public static void main(String[] args) {
        print(1);
    }
}
