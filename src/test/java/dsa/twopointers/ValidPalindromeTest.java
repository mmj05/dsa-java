package dsa.twopointers;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidPalindromeTest {

    @Test
    void palindrome() {
        assertTrue(ValidPalindrome.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    void notPalindrome() {
        assertFalse(ValidPalindrome.isPalindrome("race a car"));
    }

    @Test
    void emptyAndPunctuation() {
        assertTrue(ValidPalindrome.isPalindrome(""));
        assertTrue(ValidPalindrome.isPalindrome(" .,"));
    }
}
