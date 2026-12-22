package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReverseStringTest {

    private final ReverseString reverser = new ReverseString();

    @Test
    @DisplayName("Test 1: Reverse a normal word ('hello' -> 'olleh')")
    void reverseNormalWord() {
        assertEquals("olleh", reverser.reverseString("hello"), "FAILED: Normal word 'hello' did not reverse to 'olleh'");
    }

    @Test
    @DisplayName("Test 2: Reverse an even-length string ('abcd' -> 'dcba')")
    void reverseEvenLengthString() {
        assertEquals("dcba", reverser.reverseString("abcd"),
                "FAILED: Even-length string 'abcd' did not reverse to 'dcba'");
    }

    @Test
    @DisplayName("Test 3: Reverse a single character ('a' -> 'a')")
    void reverseSingleCharacter() {
        assertEquals("a", reverser.reverseString("a"),
                "FAILED: Single character 'a' should remain 'a'");
    }

    @Test
    @DisplayName("Test 4: Reverse an empty string ('' -> '')")
    void reverseEmptyString() {
        assertEquals("", reverser.reverseString(""),
                "FAILED: Empty string should return an empty string");
    }

    @Test
    @DisplayName("Test 5: Reverse a palindrome ('madam' -> 'madam')")
    void reversePalindrome() {
        assertEquals("madam", reverser.reverseString("madam"),
                "FAILED: Palindrome 'madam' did not match after reversal");
    }

    @Test
    @DisplayName("Test 6: Handle null input safely (null -> null)")
    void reverseNullInput() {
        assertNull(reverser.reverseString(null),
                "FAILED: Null input should return null without throwing an exception");
    }
}
