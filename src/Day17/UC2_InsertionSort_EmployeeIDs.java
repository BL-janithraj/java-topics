package Day17;

import java.util.Arrays;

public class UC2_InsertionSort_EmployeeIDs {

    static void insertionSort(int[] empIds) {
        for (int i = 1; i < empIds.length; i++) {
            int key = empIds[i];
            int j = i - 1;

            while (j >= 0 && empIds[j] > key) {
                empIds[j + 1] = empIds[j];
                j--;
            }
            empIds[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] empIds = {105, 101, 109, 103, 102};
        insertionSort(empIds);
        System.out.println("Sorted Employee IDs: " + Arrays.toString(empIds));
    }
}

