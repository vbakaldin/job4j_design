package ru.job4j.kiss.fool;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FoolTest {

    @Test
    void whenCheckNumberThenExpectedResult() {
        int[] numbers = {1, 2, 3, 5, 15};
        String[] expected = {"1", "2", "Fizz", "Buzz", "FizzBuzz"};
        for (int i = 0; i < numbers.length; i++) {
            assertThat(Fool.checkNumber(numbers[i])).isEqualTo(expected[i]);
        }
    }
}