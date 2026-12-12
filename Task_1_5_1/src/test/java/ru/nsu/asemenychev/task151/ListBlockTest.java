package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class ListBlockTest {

    @Test
    void testUnorderedList() {
        ListBlock list = new ListBlock.Builder()
                .ordered(false)
                .addItem(new Text("First"))
                .addItem(new Text.Bold("Second"))
                .build();
        assertEquals("- First\n- **Second**", list.serialize());
    }

    @Test
    void testOrderedList() {
        ListBlock list = new ListBlock.Builder()
                .ordered(true)
                .addItem(new Text("First"))
                .addItem(new Text("Second"))
                .build();
        assertEquals("1. First\n2. Second", list.serialize());
    }

    @Test
    void testEmptyList() {
        assertEquals("", new ListBlock.Builder().build().serialize());
    }

    @Test
    void testEquals() {
        ListBlock l1 = new ListBlock.Builder().ordered(true).addItem(new Text("A")).build();
        assertEquals(l1, l1);
        assertEquals(l1, new ListBlock.Builder().ordered(true).addItem(new Text("A")).build());

        assertNotEquals(l1, null);
        assertNotEquals(l1, new Text("A"));
        assertNotEquals(l1, new ListBlock.Builder().ordered(false).addItem(new Text("A")).build());
        assertNotEquals(l1, new ListBlock.Builder().ordered(true).addItem(new Text("B")).build());
    }

    @Test
    void testHashCode() {
        ListBlock l1 = new ListBlock.Builder().ordered(true).addItem(new Text("A")).build();
        ListBlock l2 = new ListBlock.Builder().ordered(true).addItem(new Text("A")).build();
        assertEquals(l1.hashCode(), l2.hashCode());
    }
}
