package ru.nsu.asemenychev.task151;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void testSimpleText() {
        assertEquals("Hello", new Text("Hello").serialize());
    }

    @Test
    void testNullText() {
        assertEquals("", new Text((String) null).serialize());
    }

    @Test
    void testBold() {
        assertEquals("**Bold**", new Text.Bold("Bold").serialize());
    }

    @Test
    void testBoldNullIsEmpty() {
        assertEquals("", new Text.Bold((String) null).serialize());
    }

    @Test
    void testItalic() {
        assertEquals("*Italic*", new Text.Italic("Italic").serialize());
    }

    @Test
    void testStrikethrough() {
        assertEquals("~~Strike~~", new Text.Strikethrough("Strike").serialize());
    }

    @Test
    void testCode() {
        assertEquals("`Code`", new Text.Code("Code").serialize());
    }

    @Test
    void testNestedFormatting() {
        Element boldItalic = new Text.Bold(new Text.Italic("Both"));
        assertEquals("***Both***", boldItalic.serialize());

        Element boldCode = new Text.Bold(new Text.Code("int x"));
        assertEquals("**`int x`**", boldCode.serialize());
    }

    @Test
    void testTextEquals() {
        assertEquals(new Text("A"), new Text("A"));
        assertEquals(new Text.Bold("A"), new Text.Bold("A"));

        assertNotEquals(new Text.Bold("A"), new Text.Italic("A"));
        assertNotEquals(new Text.Bold("A"), new Text.Bold("B"));
        assertNotEquals(new Text.Bold("A"), null);
        assertNotEquals(new Text.Bold("A"), "A");
    }

    @Test
    void testTextHashCode() {
        assertEquals(new Text("A").hashCode(), new Text("A").hashCode());
        assertEquals(new Text.Bold("A").hashCode(), new Text.Bold("A").hashCode());
        assertNotEquals(new Text.Bold("A").hashCode(), new Text.Bold("B").hashCode());
    }

    @Test
    void testStrikethroughWithNestedElement() {
        Element nestedStrike = new Text.Strikethrough(new Text.Italic("text"));
        assertEquals("~~*text*~~", nestedStrike.serialize());
    }

    @Test
    void testCodeWithNestedElement() {
        Element nestedCode = new Text.Code(new Text.Bold("text"));
        assertEquals("`**text**`", nestedCode.serialize());
    }

    @Test
    void testItalicWithNestedElement() {
        Element nestedItalic = new Text.Italic(new Text.Code("text"));
        assertEquals("*`text`*", nestedItalic.serialize());
    }
}
