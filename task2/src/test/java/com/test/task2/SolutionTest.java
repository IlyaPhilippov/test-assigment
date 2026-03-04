package com.test.task2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SolutionTest {

    private final Solution solution = new Solution();

    @Test
    void shouldFindDuplicateInHello() {
        assertEquals('l', solution.findDuplicate("Hello"));
    }

    @Test
    void shouldReturnNullWhenNoDuplicates() {
        assertNull(solution.findDuplicate("World"));
    }
}