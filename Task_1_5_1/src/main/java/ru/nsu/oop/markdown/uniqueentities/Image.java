package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.Objects;

public final class Image extends Element {

    private final String alt;
    private final String url;

    public Image(String alt, String url) {
        this.alt = alt;
        this.url = url;
    }

    @Override
    public String toMarkdown() {
        return "![" + alt + "](" + url + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Image other)) {
            return false;
        }

        return Objects.equals(alt, other.alt) && Objects.equals(url, other.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alt, url);
    }
}
