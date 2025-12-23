package Day17;

import java.util.Arrays;

public class UC5_SelectionSort_ExamScores {

    static void selectionSort(int[] scores) {
        for (int i = 0; i < scores.length; i++) {
            int minIndex = i;

            for (int j = i + 1; j < scores.length; j++) {
                if (scores[j] < scores[minIndex])
                    minIndex = j;
            }

            int temp = scores[i];
            scores[i] = scores[minIndex];
            scores[minIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] scores = {88, 72, 95, 60, 79};
        selectionSort(scores);
        System.out.println("Sorted Exam Scores: " + Arrays.toString(scores));
    }
}

