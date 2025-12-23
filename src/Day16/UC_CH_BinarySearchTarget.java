package Day16;

import java.util.Arrays;

public class UC_CH_BinarySearchTarget {

    static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 9};
        Arrays.sort(arr);
        System.out.println(binarySearch(arr, 5));
    }
}
