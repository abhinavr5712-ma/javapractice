import java.util.*;

public class Freq {
    public static int[] elementFrequencyAnalysis(int[] A) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : A) freq.merge(x, 1, Integer::sum);
        int repeated = 0, nonRepeated = 0;
        for (int count : freq.values()) {
            if (count > 1) repeated++;
            else nonRepeated++;
        }
        return new int[]{repeated, nonRepeated};
    }

    public static void main(String[] args) {
        int[] result = elementFrequencyAnalysis(new int[]{4, 4, 2, 1, 1, 6, 3});
        System.out.println("repeated=" + result[0] + " nonRepeated=" + result[1]);
    }
}