package com.harness;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private final App app = new App();

    @Test
    void testAdd() {
        assertEquals(5, app.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(3, app.subtract(5, 2));
    }

    @Test
    void testMultiply() {
        assertEquals(12, app.multiply(4, 3));
    }
}
