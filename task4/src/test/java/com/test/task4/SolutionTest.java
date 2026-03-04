package com.test.task4;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    Solution solution = new Solution();

    @Test
    void shouldCalculateKnownAngles() {
        assertEquals(0, solution.calculateAngle(12, 0));
        assertEquals(90, solution.calculateAngle(3, 0));
        assertEquals(180, solution.calculateAngle(6, 0));
        assertEquals(75, solution.calculateAngle(3, 30));
    }

}