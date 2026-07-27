import java.util.Arrays;

public class Selectionsort{
    public static void selectionSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIdx]) { 
                    maxIdx = j;
                }
            }
            int temp = arr[maxIdx];
            arr[maxIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] numbers = {15, 3, 9, 21, 6, 12, 1};
        System.out.println("Before Selection Sort: " + Arrays.toString(numbers));
        selectionSortDescending(numbers);
        System.out.println("After Selection Sort:  " + Arrays.toString(numbers));
    }
}
