package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void testSerialize() {
        Link link = new Link("Google", "https://google.com");
        assertEquals("[Google](https://google.com)", link.serialize());
    }

    @Test
    void testEquals() {
        Link l1 = new Link("A", "B");
        assertEquals(l1, l1);
        assertEquals(l1, new Link("A", "B"));

        assertNotEquals(l1, null);
        assertNotEquals(l1, new Text("A"));
        assertNotEquals(l1, new Link("C", "B"));
        assertNotEquals(l1, new Link("A", "C"));
    }

    @Test
    void testHashCode() {
        assertEquals(new Link("A", "B").hashCode(), new Link("A", "B").hashCode());
    }
}
