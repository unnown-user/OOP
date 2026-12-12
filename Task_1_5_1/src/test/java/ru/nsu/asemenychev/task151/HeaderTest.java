package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeaderTest {

    @Test
    void testSerialize() {
        Header header = new Header(2, new Text("Title"));
        assertEquals("## Title", header.serialize());
    }

    @Test
    void testNestedContent() {
        Header header = new Header(3, new Text.Bold("Важно!"));
        assertEquals("### **Важно!**", header.serialize());
    }

    @Test
    void testLevelValidation() {
        assertThrows(IllegalArgumentException.class, () -> new Header(0, new Text("Bad")));
        assertThrows(IllegalArgumentException.class, () -> new Header(7, new Text("Bad")));
    }

    @Test
    void testEquals() {
        Header h1 = new Header(1, new Text("A"));
        assertEquals(h1, h1);
        assertEquals(h1, new Header(1, new Text("A")));

        assertNotEquals(h1, null);
        assertNotEquals(h1, new Text("A"));
        assertNotEquals(h1, new Header(2, new Text("A")));
        assertNotEquals(h1, new Header(1, new Text("B")));
    }

    @Test
    void testHashCode() {
        assertEquals(new Header(1, new Text("A")).hashCode(),
                new Header(1, new Text("A")).hashCode());
    }
}
