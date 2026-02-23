package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    private final FizzBuzz fizzBuzz = new FizzBuzz();

    @Test
    @DisplayName("Should return Fizz when divisible by 3")
    public void shouldReturnFizz_whenDivisibleBy3() {
        String expected = "Fizz";
        String actual = fizzBuzz.fizzBuzz(3);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Should return Buzz when divisible by 5")
    public void shouldReturnBuzz_whenDivisibleBy5() {
        String expected = "Buzz";
        String actual = fizzBuzz.fizzBuzz(5);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Should return FizzBuzz when divisible by 3 and 5")
    public void shouldReturnFizzBuzz_whenDivisibleBy3And5() {
        String expected = "FizzBuzz";
        String actual = fizzBuzz.fizzBuzz(15);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Should return input when NOT divisible by 3 or 5")
    public void shouldReturnInput_whenNotDivisibleBy3Or5() {
        String expected = "2";
        String actual = fizzBuzz.fizzBuzz(2);

        assertEquals(expected, actual);
    }

}
