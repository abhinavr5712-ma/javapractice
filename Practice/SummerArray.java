public class SummerArray {
    public static int minSwapsSummerArray(int N, int[] A) {
        long invEvenFirst = 0;
        long invOddFirst = 0;
        int oddSeen = 0, evenSeen = 0;
        for (int x : A) {
            boolean isOdd = (x % 2 != 0);
            if (isOdd) {
                invOddFirst += evenSeen;
                oddSeen++;
            } else {
                invEvenFirst += oddSeen;
                evenSeen++;
            }
        }
        return (int) Math.min(invEvenFirst, invOddFirst);
    }

    public static void main(String[] args) {
        System.out.println(minSwapsSummerArray(2, new int[]{1, 2}));             // 0
        System.out.println(minSwapsSummerArray(3, new int[]{1, 2, 3}));         // 1
        System.out.println(minSwapsSummerArray(6, new int[]{1, 2, 3, 4, 5, 6})); // 3
    }
}