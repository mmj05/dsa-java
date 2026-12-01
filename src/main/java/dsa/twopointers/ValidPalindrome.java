package dsa.twopointers;

/**
 * 125. Valid Palindrome  (Easy)
 * Link: https://leetcode.com/problems/valid-palindrome/
 * Pattern: two pointers
 *
 * Approach:
 *   Walk inward from both ends, skipping non-alphanumerics, comparing
 *   lowercase characters.
 *
 * Time:  O(n)
 * Space: O(1)
 */
public class ValidPalindrome {

    public static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
