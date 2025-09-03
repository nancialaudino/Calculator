package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
        assertEquals(-1, calc.add(-2, 1));
        assertEquals(0, calc.add(0, 0));
    }

    @Test
    void testSous() {
        assertEquals(1, calc.sous(3, 2));
        assertEquals(-5, calc.sous(-3, 2));
        assertEquals(0, calc.sous(5, 5));
    }

    @Test
    void testMulti() {
        assertEquals(6, calc.multi(2, 3));
        assertEquals(0, calc.multi(0, 10));
        assertEquals(-6, calc.multi(-2, 3));
    }

    @Test
    void testDivi() {
        assertEquals(2, calc.divi(6, 3));
        assertEquals(-3, calc.divi(-9, 3));
        assertEquals(0, calc.divi(0, 5));
    }

    @Test
    void testDiviByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divi(10, 0));
    }
}
