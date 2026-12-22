package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Shapes Area Unit Tests")
class ShapesTest {

    private final Shapes shapes = new Shapes();

    @Test
    @DisplayName("Test 1: Square area with positive side length (5.0 -> 25.0)")
    void computeSquareAreaPositive() {
        assertEquals(25.0, shapes.computeSquareArea(5.0), 0.001,
                "FAILED: Square area for length 5.0 should be 25.0");
    }

    @Test
    @DisplayName("Test 2: Square area with decimal side length (2.5 -> 6.25)")
    void computeSquareAreaDecimal() {
        assertEquals(6.25, shapes.computeSquareArea(2.5), 0.001,
                "FAILED: Square area for length 2.5 should be 6.25");
    }

    @Test
    @DisplayName("Test 3: Square area with zero length (0.0 -> 0.0)")
    void computeSquareAreaZero() {
        assertEquals(0.0, shapes.computeSquareArea(0.0), 0.001,
                "FAILED: Square area for length 0.0 should be 0.0");
    }

    @Test
    @DisplayName("Test 4: Circle area with positive radius (5.0 -> 78.5)")
    void computeCircleAreaPositive() {
        assertEquals(78.5, shapes.computeCircleArea(5.0), 0.001,
                "FAILED: Circle area for radius 5.0 should be 78.5");
    }

    @Test
    @DisplayName("Test 5: Circle area with radius 1.0 (1.0 -> 3.14)")
    void computeCircleAreaUnitRadius() {
        assertEquals(3.14, shapes.computeCircleArea(1.0), 0.001,
                "FAILED: Circle area for radius 1.0 should be 3.14");
    }

    @Test
    @DisplayName("Test 6: Circle area with zero radius (0.0 -> 0.0)")
    void computeCircleAreaZero() {
        assertEquals(0.0, shapes.computeCircleArea(0.0), 0.001,
                "FAILED: Circle area for radius 0.0 should be 0.0");
    }
}
