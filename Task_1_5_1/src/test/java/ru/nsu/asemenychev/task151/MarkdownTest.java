package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class MarkdownTest {

    @Test
    void testTextFormatting() {
        assertEquals("**Bold**", new Text.Bold("Bold").serialize());
        assertEquals("*Italic*", new Text.Italic("Italic").serialize());
        assertEquals("~~Strike~~", new Text.Strikethrough("Strike").serialize());
        assertEquals("`Code`", new Text.Code("Code").serialize());

        assertEquals(new Text.Bold("A"), new Text.Bold("A"));
        assertNotEquals(new Text.Bold("A"), new Text.Italic("A"));
    }

    @Test
    void testHeaderAndLink() {
        Header header = new Header(2, new Text("Title"));
        assertEquals("## Title", header.serialize());

        Link link = new Link("Google", "https://google.com");
        assertEquals("[Google](https://google.com)", link.serialize());

        assertThrows(IllegalArgumentException.class, () -> new Header(0, new Text("Bad")));
    }

    @Test
    void testQuoteAndList() {
        Quote quote = new Quote(new Text("Hello\nWorld"));
        assertEquals("> Hello\n> World", quote.serialize());

        ListBlock list = new ListBlock.Builder()
                .ordered(true)
                .addItem(new Text("First"))
                .addItem(new Text.Bold("Second"))
                .build();
        assertEquals("1. First\n2. **Second**", list.serialize());

        assertEquals(
                new ListBlock.Builder().addItem(new Text("A")).build(),
                new ListBlock.Builder().addItem(new Text("A")).build()
        );
    }
}