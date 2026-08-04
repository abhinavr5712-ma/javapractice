public class Diamondpattern {
    public static String diamondPattern(int N) {
        StringBuilder sb = new StringBuilder();
        for (int stars = 1; stars <= N; stars += 2) {
            appendDiamondRow(sb, N, stars);
        }
        for (int stars = N - 2; stars >= 1; stars -= 2) {
            appendDiamondRow(sb, N, stars);
        }
        return sb.toString();
    }

    private static void appendDiamondRow(StringBuilder sb, int N, int stars) {
        int spaces = (N - stars) / 2;
        for (int i = 0; i < spaces; i++) sb.append(' ');
        for (int i = 0; i < stars; i++) sb.append('*');
        sb.append('\n');
    }

    public static void main(String[] args) {
        System.out.print(diamondPattern(5));
        System.out.println("---");
        System.out.print(diamondPattern(3));
    }
}