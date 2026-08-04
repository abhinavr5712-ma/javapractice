public class FibonacciCheck {
    public static String isFibonacci(long N) {
        long a = 5 * N * N + 4;
        long b = 5 * N * N - 4;
        return (isPerfectSquare(a) || isPerfectSquare(b)) ? "YES" : "NO";
    }

    private static boolean isPerfectSquare(long x) {
        if (x < 0) return false;
        long s = (long) Math.sqrt((double) x);
        for (long cand = Math.max(0, s - 2); cand <= s + 2; cand++) {
            if (cand * cand == x) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isFibonacci(8));  
        System.out.println(isFibonacci(10)); 
        System.out.println(isFibonacci(13)); 
    }
}