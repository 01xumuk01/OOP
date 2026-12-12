package ru.nsu.oop.markdown.table;

import ru.nsu.oop.markdown.Element;
import ru.nsu.oop.markdown.text.Text;

import java.util.*;

public final class Table extends Element {

    public static final Alignment ALIGN_LEFT = Alignment.LEFT;
    public static final Alignment ALIGN_CENTER = Alignment.CENTER;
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

    public final static class Builder {

        private final List<List<Element>> rows;
        private final List<Alignment> alignments;
        private int rowLimit;

        public Builder() {
            this.rows = new ArrayList<>();
            this.alignments = new ArrayList<>();
            this.rowLimit = Integer.MAX_VALUE;
        }

        public Builder addRow(Object... cells) {

            if (cells.length == 0) {
                throw new IllegalArgumentException("Пустая строка таблицы");
            }

            if (!rows.isEmpty()) {
                if (rows.getLast().size() != cells.length) {
                    throw new IllegalArgumentException("Несоответствие количества столбцов в строке");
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

        public Builder withAlignments(Alignment... alignments) {

            this.alignments.clear();

            Collections.addAll(this.alignments, alignments);

            return this;
        }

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

        public Table build() {

            if (rows.isEmpty()) {
                throw new IllegalStateException("Нет строк в таблице");
            }

            if (alignments.isEmpty()) {
                alignments.addAll(Collections.nCopies(rows.getFirst().size(), Alignment.LEFT));
            }

            if (rows.getFirst().size() != alignments.size()) {
                throw new IllegalStateException("Несоответствие количества столбцов и настроек выравнивания");
            }

            return new Table(this.rows, this.alignments);
        }
    }

    public enum Alignment {
        LEFT(":---"),
        CENTER(":---:"),
        RIGHT("---:");

        private final String markdown;

        Alignment(String markdown) {
            this.markdown = markdown;
        }

        public String toMarkdown() {
            return markdown;
        }
    }
}
