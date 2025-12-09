package day5;

import java.util.Scanner;

public class DimensionalArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input number of rows and columns
        System.out.print("Enter number of rows (M): ");
        int M = scanner.nextInt();

        System.out.print("Enter number of columns (N): ");
        int N = scanner.nextInt();

        int[][] array = new int[M][N];

        // Read M x N elements
        System.out.println("Enter " + (M * N) + " elements for the 2D array:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                array[i][j] = scanner.nextInt();
            }
        }

        // Print the 2D array
        System.out.println("The 2D Array is:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
