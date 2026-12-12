package ru.nsu.oop.markdown.uniqueentities;

import ru.nsu.oop.markdown.Element;

import java.util.Objects;

public final class CodeBlock extends Element {

    private final String code;
    private final String language;

    public CodeBlock(String code, String language) {
        this.code = code;
        this.language = language;
    }

    @Override
    public String toMarkdown() {
        return "```" + language + "\n" + code + "\n```";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof CodeBlock other)) {
            return false;
        }

        return code.equals(other.code) && language.equals(other.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, language);
    }
}
