package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAddPositiveNumbers() {
        int result = calculator.add(3, 5);
        assertEquals(8, result);
    }

    @Test
    void testSubtractPositiveNumbers() {
        int result = calculator.subtract(10, 4);
        assertEquals(6, result);
    }

    @Test
    void testMultiplyPositiveNumbers() {
        int result = calculator.multiply(6, 7);
        assertEquals(42, result);
    }

    @Test
    void testDividePositiveNumbers() {
        int result = calculator.divide(20, 4);
        assertEquals(5, result);
    }

    @Test
    void testDivideByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
    }
}
