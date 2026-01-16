package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Addition of two positive numbers")
    void testAddPositiveNumbers() {
        int result = calculator.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    @DisplayName("Subtraction of two positive numbers")
    void testSubtractPositiveNumbers() {
        int result = calculator.subtract(10, 4);
        assertEquals(6, result);
    }

    @Test
    @DisplayName("Multiplication of two positive numbers")
    void testMultiplyPositiveNumbers() {
        int result = calculator.multiply(6, 7);
        assertEquals(42, result);
    }

    @Test
    @DisplayName("Division of two positive numbers")
    void testDividePositiveNumbers() {
        int result = calculator.divide(20, 4);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Division by zero should throw ArithmeticException")
    void testDivideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
    }
}
