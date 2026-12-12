package ru.nsu.oop.markdown.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import ru.nsu.oop.markdown.Element;
import ru.nsu.oop.markdown.text.Text;

/** Таблица Markdown. Первая строка содержит заголовки столбцов. */
public final class Table extends Element {

    /** Выравнивание по левому краю. */
    public static final Alignment ALIGN_LEFT = Alignment.LEFT;

    /** Выравнивание по центру. */
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;

    /** Выравнивание по правому краю. */
    public static final Alignment ALIGN_RIGHT = Alignment.RIGHT;

    private final List<List<Element>> rows;
    private final List<Alignment> alignments;

    private Table(List<List<Element>> rows, List<Alignment> alignments) {
        this.rows = List.copyOf(rows);
        this.alignments = List.copyOf(alignments);
    }

    @Override
    public String toMarkdown() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < rows.size(); i++) {
            sb.append("|");

            for (Element element : rows.get(i)) {
                sb.append(" ");
                sb.append(element.toMarkdown().replace("|", "\\|"));
                sb.append(" |");
            }

            if (i == 0) {
                sb.append("\n|");

                for (Alignment element : alignments) {
                    sb.append(" ");
                    sb.append(element.toMarkdown());
                    sb.append(" |");
                }
            }

            if (i != rows.size() - 1) {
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

        if (!(o instanceof Table other)) {
            return false;
        }

        return Objects.equals(alignments, other.alignments) && Objects.equals(rows, other.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alignments, rows);
    }

    /** Пошагово собирает таблицу из строк одинаковой длины. */
    public static final class Builder {

        private final List<List<Element>> rows;
        private final List<Alignment> alignments;
        private int rowLimit;

        /** Создаёт пустой конструктор таблицы без заданного лимита строк. */
        public Builder() {
            this.rows = new ArrayList<>();
            this.alignments = new ArrayList<>();
            this.rowLimit = Integer.MAX_VALUE;
        }

        /**
         * Добавляет строку. Первая строка становится заголовком.
         *
         * @param cells ячейки; значения, не являющиеся элементами, преобразуются в текст
         * @return этот же объект для продолжения сборки
         * @throws IllegalArgumentException если строка пуста, число ячеек
         *     не совпадает с заголовком или достигнут лимит строк
         */
        public Builder addRow(Object... cells) {

            if (cells.length == 0) {
                throw new IllegalArgumentException("Пустая строка таблицы");
            }

            if (!rows.isEmpty()) {
                if (rows.get(0).size() != cells.length) {
                    throw new IllegalArgumentException("Неверное число ячеек");
                }
            }

            if ((rows.size() - 1) >= rowLimit) {
                throw new IllegalArgumentException("Достигнут лимит строк");
            }

            List<Element> parts = new ArrayList<>();

            for (Object cell : cells) {
                if (cell instanceof Element element) {
                    parts.add(element);
                } else {
                    parts.add(new Text(cell.toString()));
                }
            }

            rows.add(List.copyOf(parts));

            return this;
        }

        /**
         * Заменяет настройки выравнивания столбцов.
         *
         * @param alignments выравнивания слева направо; по умолчанию все по левому краю
         * @return этот же объект для продолжения сборки
         */
        public Builder withAlignments(Alignment... alignments) {

            this.alignments.clear();

            Collections.addAll(this.alignments, alignments);

            return this;
        }

        /**
         * Устанавливает лимит строк данных без учёта заголовка.
         *
         * @param limit максимальное число строк данных
         * @return этот же объект для продолжения сборки
         * @throws IllegalArgumentException если лимит меньше единицы
         *     или уже добавлено больше строк данных
         */
        public Builder withRowLimit(int limit) {

            if (limit < 1) {
                throw new IllegalArgumentException("Неправильный лимит");
            }

            if (this.rows.size() - 1 > limit) {
                throw new IllegalArgumentException("Лимит сразу будет превышен");
            }

            this.rowLimit = limit;

            return this;
        }

        /**
         * Собирает таблицу из добавленных строк.
         *
         * @return таблица, независимая от последующих изменений конструктора
         * @throws IllegalStateException если заголовок отсутствует или число
         *     выравниваний не совпадает с числом столбцов
         */
        public Table build() {

            if (rows.isEmpty()) {
                throw new IllegalStateException("Нет строк в таблице");
            }

            if (alignments.isEmpty()) {
                alignments.addAll(Collections.nCopies(rows.get(0).size(), Alignment.LEFT));
            }

            if (rows.get(0).size() != alignments.size()) {
                throw new IllegalStateException("Неверное число выравниваний");
            }

            return new Table(this.rows, this.alignments);
        }
    }

    /** Выравнивание содержимого столбца. */
    public enum Alignment {
        /** По левому краю. */
        LEFT(":---"),
        /** По центру. */
        CENTER(":---:"),
        /** По правому краю. */
        RIGHT("---:");

        private final String markdown;

        Alignment(String markdown) {
            this.markdown = markdown;
        }

        /**
         * Возвращает маркер для строки под заголовком.
         *
         * @return маркер выравнивания столбца
         */
        public String toMarkdown() {
            return markdown;
        }
    }
}
