package org.example;

import org.testng.annotations.Test;
import org.testng.Assert;

public class MathTestNG {
    MathOperations math = new MathOperations();

    @Test
    public void testFactorial() {
        // В TestNG ПЕРВЫМ идет реальное значение, ВТОРЫМ - ожидаемое
        Assert.assertEquals(math.factorial(5), 120);
    }

    @Test
    public void testTriangleArea() {
        Assert.assertEquals(math.triangleArea(5, 4), 10.0);
    }

    @Test
    public void testArithmetic() {
        Assert.assertEquals(math.add(7, 3), 10);
        Assert.assertEquals(math.subtract(7, 3), 4);
        Assert.assertEquals(math.multiply(7, 3), 21);
        Assert.assertEquals(math.divide(6, 3), 2.0);
    }

    @Test
    public void testCompare() {
        Assert.assertEquals(math.compare(10, 5), "a > b");
        Assert.assertEquals(math.compare(5, 10), "a < b");
        Assert.assertEquals(math.compare(5, 5), "a == b");
    }
}