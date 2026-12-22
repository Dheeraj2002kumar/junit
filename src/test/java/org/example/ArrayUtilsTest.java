package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ArrayUtils Unit Tests")
class ArrayUtilsTest {

    private final ArrayUtils arrayUtils = new ArrayUtils();

    @Test
    @DisplayName("Test 1: Sort an unsorted array")
    void testSortArray() {
        int[] input = {5, 2, 9, 1, 3};
        int[] expected = {1, 2, 3, 5, 9};
        assertArrayEquals(expected, arrayUtils.sortArray(input),
                "FAILED: Array was not sorted in ascending order");
    }

    @Test
    @DisplayName("Test 2: Find maximum value in array with negative numbers")
    void testFindMax() {
        int[] input = {-10, -3, -25, -1};
        assertEquals(-1, arrayUtils.findMax(input),
                "FAILED: Maximum value among negatives should be -1");
    }

    @Test
    @DisplayName("Test 3: Empty array throws IllegalArgumentException in findMax")
    void testFindMaxEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> arrayUtils.findMax(new int[]{}),
                "FAILED: Empty array should throw IllegalArgumentException");
    }
}
