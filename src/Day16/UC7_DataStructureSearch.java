package Day16;
import java.util.*;

public class UC7_DataStructureSearch {

    public static void main(String[] args) {
        int n = 1_000_000;
        int target = n - 1;

        int[] arr = new int[n];
        HashSet<Integer> hashSet = new HashSet<>();
        TreeSet<Integer> treeSet = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            arr[i] = i;
            hashSet.add(i);
            treeSet.add(i);
        }

        long start = System.nanoTime();
        for (int x : arr) if (x == target) break;
        System.out.println("Array Search Time: " + (System.nanoTime() - start));

        start = System.nanoTime();
        hashSet.contains(target);
        System.out.println("HashSet Search Time: " + (System.nanoTime() - start));

        start = System.nanoTime();
        treeSet.contains(target);
        System.out.println("TreeSet Search Time: " + (System.nanoTime() - start));
    }
}

