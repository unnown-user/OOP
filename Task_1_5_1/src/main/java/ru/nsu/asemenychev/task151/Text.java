package ru.nsu.asemenychev.task151;

import java.util.Objects;

/**
 * Простой текст и его форматирование.
 */
public class Text extends Element {
    protected final Element content;

    /**
     * Создает простой текст.
     *
     * @param text содержимое
     */
    public Text(String text) {
        this.content = new TextImpl(text != null ? text : "");
    }

    /**
     * Создает текст на основе другого элемента (для вложенности).
     *
     * @param content содержимое
     */
    protected Text(Element content) {
        this.content = content;
    }

    @Override
    public String serialize() {
        return content.serialize();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Text text = (Text) o;
        return Objects.equals(content.serialize(), text.content.serialize());
    }

    @Override
    public int hashCode() {
        return Objects.hash(content.serialize());
    }

    /**
     * Внутренний класс для хранения чистой строки (чтобы не было рекурсии).
     */
    private static class TextImpl extends Element {
        private final String text;

        TextImpl(String text) {
            this.text = text;
        }

        @Override
        public String serialize() {
            return text;
        }
    }

    /**
     * Жирный текст.
     */
    public static class Bold extends Text {
        public Bold(String text) {
            super(text);
        }

        public Bold(Element content) {
            super(content);
        }

        @Override
        public String serialize() {
            String s = content.serialize();
            return s.isEmpty() ? "" : "**" + s + "**";
        }
    }

    /**
     * Курсив.
     */
    public static class Italic extends Text {
        public Italic(String text) {
            super(text);
        }

        public Italic(Element content) {
            super(content);
        }

        @Override
        public String serialize() {
            String s = content.serialize();
            return s.isEmpty() ? "" : "*" + s + "*";
        }
    }

    /**
     * Зачеркнутый текст.
     */
    public static class Strikethrough extends Text {
        public Strikethrough(String text) {
            super(text);
        }

        public Strikethrough(Element content) {
            super(content);
        }

        @Override
        public String serialize() {
            String s = content.serialize();
            return s.isEmpty() ? "" : "~~" + s + "~~";
        }
    }

    /**
     * Однострочный код.
     */
    public static class Code extends Text {
        public Code(String text) {
            super(text);
        }

        public Code(Element content) {
            super(content);
        }

        @Override
        public String serialize() {
            String s = content.serialize();
            return s.isEmpty() ? "" : "`" + s + "`";
        }
    }
}
