package day5;
import java.util.Scanner;

public class ThreeSumZero {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Input size of array
        System.out.print("Enter number of integers (N): ");
        int N = scanner.nextInt();

        int[] array = new int[N];

        // Read N integers
        System.out.println("Enter " + N + " integers:");
        for (int i = 0; i < N; i++) {
            array[i] = scanner.nextInt();
        }

        int count = 0;
        System.out.println("Distinct triplets that sum to 0:");

        // Find all distinct triplets
        for (int i = 0; i < N - 2; i++) {
            for (int j = i + 1; j < N - 1; j++) {
                for (int k = j + 1; k < N; k++) {
                    if (array[i] + array[j] + array[k] == 0) {
                        System.out.println(array[i] + ", " + array[j] + ", " + array[k]);
                        count++;
                    }
                }
            }
        }

        System.out.println("Total number of distinct triplets: " + count);
    }

}
