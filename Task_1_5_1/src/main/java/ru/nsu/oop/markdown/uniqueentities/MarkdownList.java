package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

/** Нумерованный или маркированный список. */
public final class MarkdownList extends Element {

    private final List<Element> items;
    private final boolean ordered;

    /**
     * Создаёт список с отступами для продолжения многострочных пунктов.
     *
     * @param items пункты в порядке вывода
     * @param ordered {@code true} для нумерации, {@code false} для маркеров
     */
    public MarkdownList(List<? extends Element> items, boolean ordered) {
        this.items = List.copyOf(items);
        this.ordered = ordered;
    }

    @Override
    public String toMarkdown() {
        StringJoiner sb = new StringJoiner("\n");

        for (int i = 1; i <= items.size(); i++) {

            String prefix = ordered ? i + ". " : "- ";

            sb.add(prefix + items.get(i - 1).toMarkdown()
                    .replace("\n", "\n" + " ".repeat(prefix.length())));

        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof MarkdownList other)) {
            return false;
        }

        return ordered == other.ordered && items.equals(other.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(items, ordered);
    }

}
