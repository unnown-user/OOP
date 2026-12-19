package ru.nsu.asemenychev.task151;

import java.util.Objects;

/**
 * Цитата.
 */
public class Quote extends Element {
    private final Element content;

    /**
     * Создает цитату.
     *
     * @param content содержимое цитаты
     */
    public Quote(Element content) {
        this.content = content;
    }

    @Override
    public String serialize() {
        return "> " + content.serialize().replace("\n", "\n> ");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Quote quote = (Quote) o;
        return Objects.equals(content, quote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content);
    }
}
