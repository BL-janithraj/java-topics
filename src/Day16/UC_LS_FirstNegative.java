package Day16;
public class UC_LS_FirstNegative {

    static int firstNegativeIndex(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0)
                return i;   // early return
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 3, -2, 7};
        System.out.println(firstNegativeIndex(arr));
    }
}

