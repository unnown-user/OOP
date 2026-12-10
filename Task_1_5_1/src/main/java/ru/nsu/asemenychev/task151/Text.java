package ru.nsu.asemenychev.task151;

import java.util.Objects;

/**
 * Простой текст и его форматирование.
 */
public class Text extends Element {
    protected final String text;

    /**
     * Создает простой текст.
     *
     * @param text содержимое
     */
    public Text(String text) {
        this.text = text != null ? text : "";
    }

    @Override
    public String serialize() {
        return text;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text1 = (Text) o;
        return Objects.equals(text, text1.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text);
    }

    /** Жирный текст. */
    public static class Bold extends Text {
        public Bold(String text) {
            super(text);
        }

        @Override public String serialize() {
            return "**" + text + "**";
        }
    }

    /** Курсив. */
    public static class Italic extends Text {
        public Italic(String text) {
            super(text);
        }

        @Override public String serialize() {
            return "*" + text + "*";
        }
    }

    /** Зачеркнутый текст. */
    public static class Strikethrough extends Text {
        public Strikethrough(String text) {
            super(text);
        }

        @Override public String serialize() {
            return "~~" + text + "~~";
        }
    }

    /** Однострочный код. */
    public static class Code extends Text {
        public Code(String text) {
            super(text);
        }

        @Override public String serialize() {
            return "`" + text + "`";
        }
    }
}