package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.List;
import java.util.Objects;
import java.util.StringJoiner;

public final class Quote extends Element {

    private final List<Element> parts;

    public Quote(final List<? extends Element> parts) {
        this.parts = List.copyOf(parts);
    }

    @Override
    public String toMarkdown() {
        StringJoiner sb = new StringJoiner("\n");

        for (Element part : parts) {
            part.toMarkdown().lines()
                    .forEach(line -> sb.add("> " + line));
        }

        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Quote other)) {
            return false;
        }

        return parts.equals(other.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parts);
    }
}
