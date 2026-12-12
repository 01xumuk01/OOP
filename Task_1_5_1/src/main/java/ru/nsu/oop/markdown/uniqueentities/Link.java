package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class Link extends Element {

    private final List<Element> parts;
    private final String url;

    public Link(List<? extends Element> parts, String url) {
        this.parts = List.copyOf(parts);
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        String body = parts.stream()
                .map(Element::toMarkdown)
                .collect(Collectors.joining());

        return "[" + body + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Link other)) {
            return false;
        }

        return Objects.equals(url, other.url) && parts.equals(other.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(url, parts);
    }
}
