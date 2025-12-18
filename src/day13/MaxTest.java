package day13;

public class MaxTest<T extends Comparable<T>> {

    private final T a;
    private final T b;
    private final T c;

    public MaxTest(T a, T b, T c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public T testMaximum() {
        return MaxGeneric.testMaximum(a, b, c);
    }
}
