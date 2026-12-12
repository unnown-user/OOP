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
     * @param url адрес ссылки
     */
    public Link(String text, String url) {
        this.text = text;
        this.url = url;
    }

    @Override
    public String serialize() {
        return "[" + text + "](" + url + ")";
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
