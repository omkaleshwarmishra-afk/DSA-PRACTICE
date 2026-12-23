package String;


import java.util.*;

public class PermutationInString {

    public static boolean checkInclusion(String s1, String s2) {

        int n = s1.length();
        int m = s2.length();

        if (n > m) {
            return false;
        }

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        // Store frequency of s1
        for (int i = 0; i < n; i++) {
            freq1[s1.charAt(i) - 'a']++;
            freq2[s2.charAt(i) - 'a']++;
        }

        // Check first window
        if (Arrays.equals(freq1, freq2)) {
            return true;
        }

        // Sliding Window
        for (int i = n; i < m; i++) {

            // Add new character
            freq2[s2.charAt(i) - 'a']++;

            // Remove old character
            freq2[s2.charAt(i - n) - 'a']--;

            if (Arrays.equals(freq1, freq2)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        String s1 = "ab";
        String s2 = "eidbaooo";

        boolean ans = checkInclusion(s1, s2);

        System.out.println("Permutation Present: " + ans);
    }
}
