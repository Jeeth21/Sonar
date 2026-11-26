package com.calculator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    public void testAddition() {
        assertEquals(30, calc.add(20, 10));
    }

    @Test
    public void testSubtraction() {
        assertEquals(10, calc.subtract(20, 10));
    }
}