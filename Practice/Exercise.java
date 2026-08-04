import java.util.*;

public class Exercise {
    public static int minExercisesToGetTired(int E, int N, int[] A) {
        int[] doubled = new int[2 * N];
        for (int i = 0; i < N; i++) {
            doubled[2 * i] = A[i];
            doubled[2 * i + 1] = A[i];
        }
        Arrays.sort(doubled);
        for (int i = 0, j = doubled.length - 1; i < j; i++, j--) {
            int tmp = doubled[i]; doubled[i] = doubled[j]; doubled[j] = tmp;
        }
        long energy = E;
        int count = 0;
        for (int val : doubled) {
            if (energy <= 0) break;
            energy -= val;
            count++;
        }
        return energy <= 0 ? count : -1;
    }

    public static void main(String[] args) {
        System.out.println(minExercisesToGetTired(6, 2, new int[]{1, 2}));   // 4
        System.out.println(minExercisesToGetTired(10, 2, new int[]{1, 2})); // -1
        System.out.println(minExercisesToGetTired(2, 3, new int[]{1, 5, 2})); // 1
    }
}