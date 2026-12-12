package ru.nsu.asemenychev.task151;

import java.util.Objects;

/**
 * Заголовок.
 */
public class Header extends Element {
    private final int level;
    private final Element content;

    /**
     * Создает заголовок.
     *
     * @param level уровень заголовка (от 1 до 6)
     * @param content содержимое заголовка
     */
    public Header(int level, Element content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }
        this.level = level;
        this.content = content;
    }

    @Override
    public String serialize() {
        return "#".repeat(level) + " " + content.serialize();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Header header = (Header) o;
        return level == header.level && Objects.equals(content, header.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, content);
    }
}
