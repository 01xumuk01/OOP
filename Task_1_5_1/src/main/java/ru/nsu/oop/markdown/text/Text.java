package ru.nsu.oop.markdown.text;

import ru.nsu.oop.markdown.Element;

import java.util.Objects;

public class Text extends Element {

    private final String text;

    public Text(String text) {
        this.text = text;
    }

    @Override
    public String toMarkdown() {
        return this.text;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Text)) {
            return false;
        }

        return false;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.text);
    }

    public static class Bold extends Element {

        private final String text;

        public Bold(String text) {
            this.text = text;
        }

        @Override
        public String toMarkdown() {
            return "**" + this.text + "**";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }

            if (!(o instanceof Bold)) {
                return false;
            }

            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    public static class Italic extends Element {

        private final String text;

        public Italic(String text) {
            this.text = text;
        }

        @Override
        public String toMarkdown() {
            return "*" + this.text + "*";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }

            if (!(o instanceof Italic)) {
                return false;
            }

            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    public static class Strikethrough extends Element {

        private final String text;

        public Strikethrough(String text) {
            this.text = text;
        }

        @Override
        public String toMarkdown() {
            return "~~" + this.text + "~~";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }

            if (!(o instanceof Strikethrough)) {
                return false;
            }

            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    public static class InlineCode extends Element {

        private final String text;

        public InlineCode(String text) {
            this.text = text;
        }

        @Override
        public String toMarkdown() {
            return "`" + this.text + "`";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }

            if (!(o instanceof InlineCode)) {
                return false;
            }

            return false;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

}
