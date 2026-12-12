package ru.nsu.oop.markdown.text;

import ru.nsu.oop.markdown.Element;

import java.util.Objects;

/** Обычный текст без дополнительного форматирования. */
public class Text extends Element {

    private final String text;

    /**
     * Создаёт текстовый фрагмент.
     *
     * @param text исходный текст без маркеров форматирования
     */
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

        return o instanceof Text other && Objects.equals(text, other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.text);
    }

    /** Полужирный текст. */
    public static class Bold extends Element {

        private final String text;

        /**
         * Создаёт текстовый фрагмент.
         *
         * @param text исходный текст без маркеров форматирования
         */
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

            return o instanceof Bold other && Objects.equals(text, other.text);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    /** Текст, выделенный курсивом. */
    public static class Italic extends Element {

        private final String text;

        /**
         * Создаёт текстовый фрагмент.
         *
         * @param text исходный текст без маркеров форматирования
         */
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

            return o instanceof Italic other && Objects.equals(text, other.text);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    /** Зачёркнутый текст. */
    public static class Strikethrough extends Element {

        private final String text;

        /**
         * Создаёт текстовый фрагмент.
         *
         * @param text исходный текст без маркеров форматирования
         */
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

            return o instanceof Strikethrough other && Objects.equals(text, other.text);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

    /** Однострочный фрагмент кода. */
    public static class InlineCode extends Element {

        private final String text;

        /**
         * Создаёт текстовый фрагмент.
         *
         * @param text исходный текст без маркеров форматирования
         */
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

            return o instanceof InlineCode other && Objects.equals(text, other.text);
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.text);
        }
    }

}
