package ru.nsu.asemenychev.task151;

import java.util.Objects;

/**
 * Ссылка.
 */
public class Link extends Element {
    private final String text;
    private final String url;

    /**
     * Создает ссылку.
     *
     * @param text отображаемый текст
     * @param url  адрес ссылки
     */
    public Link(String text, String url) {
        this.text = text;
        this.url = url;
    }

    @Override
    public String serialize() {
        return "[" + escapeText(text) + "](" + formatUrl(url) + ")";
    }

    /**
     * Экранирует символы, ломающие разметку ссылки в тексте.
     *
     * @param s исходный текст
     * @return экранированный текст
     */
    private static String escapeText(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\")
                .replace("[", "\\[")
                .replace("]", "\\]");
    }

    /**
     * Оборачивает URL в угловые скобки, если он содержит символы,
     * недопустимые в "голом" виде (пробелы, скобки).
     *
     * @param url исходный URL
     * @return безопасное представление URL
     */
    private static String formatUrl(String url) {
        if (url == null) {
            return "";
        }
        if (url.contains(" ") || url.contains("(") || url.contains(")")) {
            return "<" + url.replace(">", "%3E") + ">";
        }
        return url;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Link link = (Link) o;
        return Objects.equals(text, link.text) && Objects.equals(url, link.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(text, url);
    }
}