import java.util.*;

public class PairwithSum {
    public static int countPairsWithSum(int[] A, int K) {
        Map<Integer, Integer> freq = new HashMap<>();
        int count = 0;
        for (int x : A) {
            int complement = K - x;
            count += freq.getOrDefault(complement, 0);
            freq.merge(x, 1, Integer::sum);
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println(countPairsWithSum(new int[]{1, 5, 3, 4, 2}, 9));
        System.out.println(countPairsWithSum(new int[]{4, 4, 4, 4}, 8));   
    }
}