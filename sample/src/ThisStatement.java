public class ThisStatement {
    ThisStatement() {
        this(1);
        System.out.println ("This is This statement 1");
    }

    ThisStatement(int arg1) {
        this(23.00, 5);
        System.out.println ("This is This statement 2");
    }

    ThisStatement(double arg1, int arg2) {
        System.out.println ("This is This statement 3");
    }

    public static void main(String[] args) {
        ThisStatement t1 = new ThisStatement();
    }
}
