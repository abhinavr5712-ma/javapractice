package day17;
import java.util.Arrays;
public class InsertionSortDemo {
    public static void insertionSortDescending(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] < key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
    public static void main(String[] args) {
        int[] numbers = {15, 3, 9, 21, 6, 12, 1};
        System.out.println("Before Insertion Sort: " + Arrays.toString(numbers));
        insertionSortDescending(numbers);
        System.out.println("After Insertion Sort:  " + Arrays.toString(numbers));
    }
}
