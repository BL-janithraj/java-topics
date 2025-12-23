package Day17;

import java.util.Arrays;

public class UC7_CountingSort_StudentAges {

    static void countingSort(int[] ages) {
        int min = 10, max = 18;
        int[] count = new int[max - min + 1];

        for (int age : ages)
            count[age - min]++;

        int index = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0)
                ages[index++] = i + min;
        }
    }

    public static void main(String[] args) {
        int[] ages = {12, 15, 11, 14, 18, 10, 13};
        countingSort(ages);
        System.out.println("Sorted Ages: " + Arrays.toString(ages));
    }
}

