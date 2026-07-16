package com.example;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeMethod
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAdd() {
        Assert.assertEquals(calculator.add(2, 3), 5);
    }

    @Test
    public void testSubtract() {
        Assert.assertEquals(calculator.subtract(2, 3), -1);
    }

    @Test
    public void testMultiply() {
        Assert.assertEquals(calculator.multiply(2, 3), 6);
    }

    @Test
    public void testDivide() {
        Assert.assertEquals(calculator.divide(5, 2), 2.5, 0.0001);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZeroThrows() {
        calculator.divide(5, 0);
    }
}