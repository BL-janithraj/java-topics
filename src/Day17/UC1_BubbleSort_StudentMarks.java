package Day17;
import java.util.Arrays;

public class UC1_BubbleSort_StudentMarks {

    static void bubbleSort(int[] marks) {
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks.length - i - 1; j++) {
                if (marks[j] > marks[j + 1]) {
                    int temp = marks[j];
                    marks[j] = marks[j + 1];
                    marks[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] marks = {78, 45, 89, 62, 55};
        bubbleSort(marks);
        System.out.println("Sorted Marks: " + Arrays.toString(marks));
    }
}

