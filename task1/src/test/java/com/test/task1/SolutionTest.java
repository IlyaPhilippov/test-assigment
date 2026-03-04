package com.test.task1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void shouldGenerateArrayOfGivenSize() {
        double[] array = solution.generateArray(5);
        assertEquals(5, array.length);
    }

    @Test
    void shouldFindMaxMinAndAverage() {
        double[] array = {0.1, 0.5, 0.3, 0.9, 0.2};

        assertEquals(0.9, solution.findMax(array));
        assertEquals(0.1, solution.findMin(array));
        assertEquals(0.4, solution.findAverage(array), 0.0001);
    }

    @Test
    void shouldThrowExceptionForInvalidInput() {
        assertThrows(IllegalArgumentException.class,
                () -> solution.generateArray(0));
        assertThrows(IllegalArgumentException.class,
                () -> solution.findMax(new double[]{}));
    }
}