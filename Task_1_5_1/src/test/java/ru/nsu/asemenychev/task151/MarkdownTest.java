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

        assertEquals("", new Text(null).serialize());
        assertEquals("****", new Text.Bold(null).serialize());

        assertEquals(new Text.Bold("A"), new Text.Bold("A"));
        assertEquals(new Text.Bold("A").hashCode(), new Text.Bold("A").hashCode());
        assertNotEquals(new Text.Bold("A"), new Text.Italic("A"));
        assertNotEquals(new Text.Bold("A"), new Text.Bold("B"));
        assertNotEquals(new Text.Bold("A"), null);
        assertNotEquals(new Text.Bold("A"), "A");
    }

    @Test
    void testHeaderAndLink() {
        Header header = new Header(2, new Text("Title"));
        assertEquals("## Title", header.serialize());

        Link link = new Link("Google", "https://google.com");
        assertEquals("[Google](https://google.com)", link.serialize());

        assertThrows(IllegalArgumentException.class, () -> new Header(0, new Text("Bad")));
        assertThrows(IllegalArgumentException.class, () -> new Header(7, new Text("Bad")));

        assertEquals(new Header(1, new Text("A")), new Header(1, new Text("A")));
        assertNotEquals(new Header(1, new Text("A")), new Header(2, new Text("A")));

        assertEquals(new Link("A", "B"), new Link("A", "B"));
        assertNotEquals(new Link("A", "B"), new Link("A", "C"));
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

        assertEquals("", new ListBlock.Builder().build().serialize());

        assertEquals(new Quote(new Text("A")), new Quote(new Text("A")));
        assertNotEquals(new Quote(new Text("A")), new Quote(new Text("B")));

        assertEquals(
                new ListBlock.Builder().ordered(true).addItem(new Text("A")).build(),
                new ListBlock.Builder().ordered(true).addItem(new Text("A")).build()
        );
        assertNotEquals(
                new ListBlock.Builder().ordered(true).addItem(new Text("A")).build(),
                new ListBlock.Builder().ordered(false).addItem(new Text("A")).build()
        );
    }

    @Test
    void testComplexCombinations() {
        // Заголовок с жирным текстом
        Element complexHeader = new Header(3, new Text.Bold("Важно!"));
        assertEquals("### **Важно!**", complexHeader.serialize());

        // Ссылка внутри цитаты
        Element complexQuote = new Quote(new Link("Click", "url"));
        assertEquals("> [Click](url)", complexQuote.serialize());
    }
}