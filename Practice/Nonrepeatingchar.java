import java.util.*;

public class Nonrepeatingchar {
    public static String firstNonRepeatingChar(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        for (char c : s.toCharArray()) {
            if (freq.get(c) == 1) return String.valueOf(c);
        }
        return "None";
    }

    public static void main(String[] args) {
        System.out.println(firstNonRepeatingChar("programming")); 
        System.out.println(firstNonRepeatingChar("aabbcc"));      
    }
}