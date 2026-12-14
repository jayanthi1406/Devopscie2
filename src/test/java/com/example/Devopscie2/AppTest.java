package com.example.Devopscie2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(15.0, 10 + 5);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5.0, 10 - 5);
    }

    @Test
    public void testMultiplication() {
        assertEquals(50.0, 10 * 5);
    }

    @Test
    public void testDivision() {
        assertEquals(2.0, 10.0 / 5);
    }
}