package ru.nsu.asemenychev.task151;

/**
 * Демонстрация работы генератора Markdown.
 */
public class Main {

    /**
     * Точка входа.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        Header header = new Header(1, new Text("Документ №2"));
        System.out.println(header.serialize());
        System.out.println();

        System.out.println(new Text("Это текст с ").serialize());
        System.out.println(new Text.Bold("жирным шрифтом").serialize());
        System.out.println(new Text(" и ").serialize());
        System.out.println(new Text.Italic("курсивом").serialize());
        System.out.println(new Text(".").serialize());
        System.out.println();

        ListBlock list = new ListBlock.Builder()
                .ordered(false)
                .addItem(new Text("Первый пункт"))
                .addItem(new Text.Bold("Второй пункт"))
                .addItem(new Link("Третий пункт - ссылка на репозиторий",
                        "https://github.com/unnown-user/OOP"))
                .build();
        System.out.println(list.serialize());
        System.out.println();

        Quote quote = new Quote(new Text("Цитата."));
        System.out.println(quote.serialize());
    }
}
