package ru.nsu.asemenychev.task151;

/**
 * Базовый класс для всех элементов Markdown.
 */
public abstract class Element {

    /**
     * Сериализует элемент в строку формата Markdown.
     *
     * @return строка Markdown
     */
    public abstract String serialize();

    @Override
    public String toString() {
        return serialize();
    }
}
