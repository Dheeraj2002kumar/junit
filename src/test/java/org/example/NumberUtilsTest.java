package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("NumberUtils Unit Tests")
class NumberUtilsTest {

    private final NumberUtils utils = new NumberUtils();

    @Test
    @DisplayName("Test 1: Check even numbers (4 and 0)")
    void testIsEvenTrue() {
        assertTrue(utils.isEven(4), "FAILED: 4 should be identified as even");
        assertTrue(utils.isEven(0), "FAILED: 0 should be identified as even");
    }

    @Test
    @DisplayName("Test 2: Check odd numbers (7 and -3)")
    void testIsEvenFalse() {
        assertFalse(utils.isEven(7), "FAILED: 7 should not be identified as even");
        assertFalse(utils.isEven(-3), "FAILED: -3 should not be identified as even");
    }

    @Test
    @DisplayName("Test 3: Check valid prime numbers (2, 7, 13)")
    void testIsPrimeTrue() {
        assertTrue(utils.isPrime(2), "FAILED: 2 is the smallest prime number");
        assertTrue(utils.isPrime(7), "FAILED: 7 should be prime");
        assertTrue(utils.isPrime(13), "FAILED: 13 should be prime");
    }

    @Test
    @DisplayName("Test 4: Check non-prime numbers (1, 0, -5, 9)")
    void testIsPrimeFalse() {
        assertFalse(utils.isPrime(1), "FAILED: 1 is not a prime number");
        assertFalse(utils.isPrime(0), "FAILED: 0 is not a prime number");
        assertFalse(utils.isPrime(-5), "FAILED: Negative numbers cannot be prime");
        assertFalse(utils.isPrime(9), "FAILED: 9 is divisible by 3, not prime");
    }
}
 