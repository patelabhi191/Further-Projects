package com.example;

/**
 * Dummy business logic class — stands in for "the app under test".
 * In a real company project this would be your actual product code;
 * here it just gives the pipeline something real to build and unit test.
 */
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }
}
