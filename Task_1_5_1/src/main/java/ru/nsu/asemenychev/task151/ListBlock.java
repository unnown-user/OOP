package ru.nsu.asemenychev.task151;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Список.
 */
public class ListBlock extends Element {
    private final boolean ordered;
    private final List<Element> items;

    private ListBlock(boolean ordered, List<Element> items) {
        this.ordered = ordered;
        this.items = items;
    }

    @Override
    public String serialize() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < items.size(); i++) {
            sb.append(ordered ? (i + 1) + ". " : "- ");
            sb.append(items.get(i).serialize());
            if (i < items.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ListBlock listBlock = (ListBlock) o;
        return ordered == listBlock.ordered && Objects.equals(items, listBlock.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ordered, items);
    }

    /**
     * Билдер для списка.
     */
    public static class Builder {
        private boolean ordered = false;
        private final List<Element> items = new ArrayList<>();

        /**
         * Устанавливает тип списка (маркированный или нумерованный).
         *
         * @param ordered {@code true} для нумерованного списка
         * @return текущий билдер
         */
        public Builder ordered(boolean ordered) {
            this.ordered = ordered;
            return this;
        }

        /**
         * Добавляет элемент в список.
         *
         * @param item элемент списка
         * @return текущий билдер
         */
        public Builder addItem(Element item) {
            items.add(item);
            return this;
        }

        /**
         * Создает готовый объект списка.
         *
         * @return готовый список
         */
        public ListBlock build() {
            return new ListBlock(ordered, items);
        }
    }
}
