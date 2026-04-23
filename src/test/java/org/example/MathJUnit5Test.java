package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class MathJUnit5Test {
        MathOperations math = new MathOperations();

        @Test
        void testFactorial() {
            assertEquals(120, math.factorial(5));
        }

        @Test
        void testTriangleArea() {
            assertEquals(10.0, math.triangleArea(5, 4));
        }

        @Test
        void testArithmetic() {
            assertEquals(10, math.add(7, 3));
            assertEquals(4, math.subtract(7, 3));
            assertEquals(21, math.multiply(7, 3));
            assertEquals(2.0, math.divide(6, 3));
        }

        @Test
        void testCompare() {
            assertEquals("a > b", math.compare(10, 5));
            assertEquals("a < b", math.compare(5, 10));
            assertEquals("a == b", math.compare(5, 5));
        }
}
