import java.util.*;

public class Main {
    static boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;

        boolean[] used = new boolean[b.length()];

        for (int i = 0; i < a.length(); i++) {
            boolean found = false;
            for (int j = 0; j < b.length(); j++) {
                if (a.charAt(i) == b.charAt(j) && used[j] == false) {
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (found == false) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent"));
        System.out.println(isAnagram("hello", "world"));
        System.out.println(isAnagram("aab", "abb"));
    }
}