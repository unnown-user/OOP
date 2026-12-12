package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ElementTest {
    @Test
    void testToStringDelegatesToSerialize() {
        Element text = new Text("Hello");
        assertEquals("Hello", text.toString());

        Element bold = new Text.Bold("Bold");
        assertEquals("**Bold**", bold.toString());
    }
}
