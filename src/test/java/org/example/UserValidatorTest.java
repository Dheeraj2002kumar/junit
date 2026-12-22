package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserValidator Exception Tests")
class UserValidatorTest {

    private final UserValidator validator = new UserValidator();

    @Test
    @DisplayName("Test 1: Underage user throws IllegalArgumentException with exact message")
    void testUnderageThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> validator.validateAge(15),
                "FAILED: Age 15 should throw IllegalArgumentException"
        );
        assertEquals("User must be at least 18 years old", exception.getMessage());
    }

    @Test
    @DisplayName("Test 2: Negative age throws IllegalArgumentException")
    void testNegativeAgeThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> validator.validateAge(-5),
                "FAILED: Negative age should throw IllegalArgumentException"
        );
    }

    @Test
    @DisplayName("Test 3: Valid age passes without throwing any exception")
    void testValidAgeDoesNotThrow() {
        assertDoesNotThrow(
                () -> validator.validateAge(25),
                "FAILED: Valid age 25 should not throw an exception"
        );
    }

    @Test
    @DisplayName("Test 4: Null password throws NullPointerException")
    void testNullPasswordThrowsException() {
        assertThrows(
                NullPointerException.class,
                () -> validator.validatePassword(null),
                "FAILED: Null password should throw NullPointerException"
        );
    }

    @Test
    @DisplayName("Test 5: Short password throws IllegalArgumentException")
    void testShortPasswordThrowsException() {
        assertThrows(
                IllegalArgumentException.class,
                () -> validator.validatePassword("pass123"),
                "FAILED: Password under 8 characters should throw IllegalArgumentException"
        );
    }
}
