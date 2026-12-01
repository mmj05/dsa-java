
package dsa.arrayshashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidAnagramTest {

    private final ValidAnagram solution = new ValidAnagram();

    @Test
    void shouldReturnTrueWhenStringsAreAnagrams() {
        assertTrue(solution.isAnagram("anagram", "nagaram"));
    }

    @Test
    void shouldReturnFalseWhenStringsAreNotAnagrams() {
        assertFalse(solution.isAnagram("rat", "car"));
    }

    @Test
    void shouldReturnFalseWhenStringsHaveDifferentLengths() {
        assertFalse(solution.isAnagram("ab", "a"));
    }

    @Test
    void shouldReturnTrueWhenBothStringsAreEmpty() {
        assertTrue(solution.isAnagram("", ""));
    }

    @Test
    void shouldReturnTrueWhenBothStringsContainOneCharacter() {
        assertTrue(solution.isAnagram("a", "a"));
    }

    @Test
    void shouldReturnFalseWhenCharactersHaveDifferentFrequencies() {
        assertFalse(solution.isAnagram("aab", "abb"));
    }

    @Test
    void shouldReturnTrueWhenCharactersAreRepeated() {
        assertTrue(solution.isAnagram("aabbcc", "ccbbaa"));
    }

    @Test
    void shouldReturnFalseWhenStringsContainDifferentCharacters() {
        assertFalse(solution.isAnagram("abc", "abd"));
    }
}
