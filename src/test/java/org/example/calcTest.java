package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class calcTest {

    @Test
    void divide() {
        Calc cal = new Calc();
        int actual = cal.divide(50, 5);
        int expectedResult = 10;
        assertEquals(expectedResult, actual);
    }
}
