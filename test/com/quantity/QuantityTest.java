package com.quantity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuantityTest {

    @Test
    void shouldReturnTrueForSameFeet() {
        Quantity q1 = new Quantity(1, "feet");
        Quantity q2 = new Quantity(1, "feet");

        assertEquals(q1, q2);
    }
    @Test
    void shouldReturnFalseForDifferentValues() {
        Quantity q1 = new Quantity(1, "feet");
        Quantity q2 = new Quantity(2, "feet");

        assertNotEquals(q1, q2);
    }
}