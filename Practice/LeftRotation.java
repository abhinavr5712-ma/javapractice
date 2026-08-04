import java.util.*;

public class LeftRotation {
    public static int[] leftRotate(int[] A, int K) {
        int N = A.length;
        K = K % N;
        int[] result = new int[N];
        for (int i = 0; i < N; i++) {
            result[i] = A[(i + K) % N];
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(leftRotate(new int[]{1, 2, 3, 4, 5}, 2))); 
        System.out.println(Arrays.toString(leftRotate(new int[]{7, 8, 0}, 0)));   
    }
}