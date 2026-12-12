package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class QuoteTest {

    @Test
    void testSerialize() {
        Quote quote = new Quote(new Text("Hello\nWorld"));
        assertEquals("> Hello\n> World", quote.serialize());
    }

    @Test
    void testNestedContent() {
        Quote quote = new Quote(new Link("Click", "url"));
        assertEquals("> [Click](url)", quote.serialize());
    }

    @Test
    void testEquals() {
        Quote q1 = new Quote(new Text("A"));
        assertEquals(q1, q1);
        assertEquals(q1, new Quote(new Text("A")));

        assertNotEquals(q1, null);
        assertNotEquals(q1, new Text("A"));
        assertNotEquals(q1, new Quote(new Text("B")));
    }

    @Test
    void testHashCode() {
        assertEquals(new Quote(new Text("A")).hashCode(), new Quote(new Text("A")).hashCode());
    }
}
