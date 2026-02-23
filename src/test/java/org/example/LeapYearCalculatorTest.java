package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LeapYearCalculatorTest {

    private final LeapYearCalculator calculator = new LeapYearCalculator();

    @Test
    @DisplayName("Should return true when divisible by 4")
    public void shouldReturnTrue_whenDivisibleBy4() {
        assertTrue(calculator.calculate(2020));
    }

    @Test
    @DisplayName("Should return false when NOT divisible by 4")
    public void shouldReturnFalse_whenNotDivisibleBy4() {
        assertFalse(calculator.calculate(2021));
    }

    @Test
    @DisplayName("Should return false when divisible by 100 and NOT divisible by 400")
    public void shouldReturnFalse_whenDivisibleBy100AndNotDivisibleBy400() {
        assertFalse(calculator.calculate(2100));
    }

    @Test
    @DisplayName("Should return true when divisible by 400")
    public void shouldReturnTrue_whenDivisibleBy400() {
        assertTrue(calculator.calculate(2000));
    }

}
