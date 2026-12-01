
package dsa.arrayshashing;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContainsDuplicateTest {

    private final ContainsDuplicate solution = new ContainsDuplicate();

    @Test
    void shouldReturnTrueWhenDuplicateExists() {
        int[] nums = {1, 2, 3, 1};

        assertTrue(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnFalseWhenAllElementsAreDistinct() {
        int[] nums = {1, 2, 3, 4};

        assertFalse(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnTrueWhenMultipleDuplicatesExist() {
        int[] nums = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};

        assertTrue(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnFalseWhenArrayContainsOneElement() {
        int[] nums = {5};

        assertFalse(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnTrueWhenAllElementsAreIdentical() {
        int[] nums = {7, 7, 7, 7};

        assertTrue(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnTrueWhenNegativeNumbersContainDuplicates() {
        int[] nums = {-1, -2, -3, -1};

        assertTrue(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnFalseWhenIntegerBoundariesAreDistinct() {
        int[] nums = {
            Integer.MIN_VALUE,
            Integer.MAX_VALUE,
            0,
            -1,
            1
        };

        assertFalse(solution.containsDuplicate(nums));
    }

    @Test
    void shouldReturnTrueWhenDuplicateIsAtTheEnd() {
        int[] nums = {1, 2, 3, 4, 5, 5};

        assertTrue(solution.containsDuplicate(nums));
    }
}
