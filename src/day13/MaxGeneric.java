package day13;

import java.util.Arrays;

public class MaxGeneric {

    public static <T extends Comparable<T>> T testMaximum(T... values) {
        T max = printMax(values);
        return max;
    }

    public static <T extends Comparable<T>> T printMax(T... values) {
        Arrays.sort(values);
        T max = values[values.length - 1];
        System.out.println("Maximum Value: " + max);
        return max;
    }
}

