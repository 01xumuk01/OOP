package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class Heading extends Element {

    private final List<Element> parts;
    private final int level;

    public Heading(List<? extends Element> parts, int level) {

        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Уровень заголовка должен быть от 1 до 6");
        }

        this.parts = List.copyOf(parts);
        this.level = level;
    }

    @Override
    public String toMarkdown() {
        String body = parts.stream()
                .map(Element::toMarkdown)
                .collect(Collectors.joining());

        return "#".repeat(level) + " " + body;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Heading other)) {
            return false;
        }

        return Objects.equals(level, other.level) && parts.equals(other.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(level, parts);
    }

}
