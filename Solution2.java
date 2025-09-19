import java.util.*;

class Solution2 {
    public static String lengthOfLongestSubstring(String str) {
        String longest = "";

        for (int i = 0; i < str.length(); i++) {
            String current = "";

            for (int j = i; j < str.length(); j++) {
                char ch = str.charAt(j);

                if (current.indexOf(ch) == -1) {
                    current += ch;
                } else {
                    break;
                }
            }

            if (current.length() > longest.length()) {
                longest = current;
            }
        }

        return longest;
    }

    public static void main(String args[]) {
        String str = "abcabcbb";
        String result = lengthOfLongestSubstring(str);
        System.out.println("Longest substring without repeating characters: " + result);
    }
}
